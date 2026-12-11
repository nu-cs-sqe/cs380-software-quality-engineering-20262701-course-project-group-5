package catan.game_table.domain.bank;

import catan.game_table.domain.Color;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.resource.ResourceInventory;
import catan.game_table.domain.resource.ResourceStack;
import catan.mvc_util.Observed;

import java.util.*;

public class BankResourceDistributor extends Observed {
    private final Bank bank;
    private final Map<Color, ResourceInventory> playerInventories;

    private final Map<Class<? extends ResourceStack>, Map<Color, ResourceStack>> payoutQueue;

    public BankResourceDistributor(Map<Color, ResourceInventory> playerInventories, Bank bank) {
        this.playerInventories = playerInventories;
        this.bank = bank;

        payoutQueue = new HashMap<Class<? extends ResourceStack>, Map<Color, ResourceStack>>();
    }

    public void produceResources(Color color, List<ResourceStack> products){
        for (ResourceStack producedStack : products){
            addToResourcesQueue(color, producedStack);
        }
    }

    public void finalizeProduction() {
        for (var entry : payoutQueue.entrySet()) {
            Class<? extends ResourceStack> currentPayoutType = entry.getKey();
            Map<Color, ResourceStack> playerPayouts = entry.getValue();
            int bankSupplyOfCurrentType = bank.getResourceCount(currentPayoutType);

            if (bankSupplyOfCurrentType == 0){
                playerPayouts.clear();
                continue;
            }

            int payoutSize = 0;
            Set<Color> payoutRecipients = new HashSet<Color>();
            for (var playerPayout : playerPayouts.entrySet()) {
                int currentPayoutSize = playerPayout.getValue().getSize();
                if (currentPayoutSize > 0){
                    payoutSize += currentPayoutSize;
                    payoutRecipients.add(playerPayout.getKey());
                }
            }
            if (payoutRecipients.isEmpty()){
                continue;
            }
            if (payoutSize > bankSupplyOfCurrentType){
                if(payoutRecipients.size() == 1){
                    Color recipientColor = payoutRecipients.iterator().next();
                    ResourceStack currentStack = playerPayouts.get(recipientColor);
                    ResourceStack stackWithCorrectedAmount = currentStack.subtract(currentStack.getSize() - bankSupplyOfCurrentType);
                    playerPayouts.put(recipientColor, stackWithCorrectedAmount);
                }
                else{
                    playerPayouts.clear();
                    continue;
                }
            }

            PayoutResourcesOfTypeWithGuaranteedBankHasEnoughInventory(currentPayoutType, playerPayouts, payoutRecipients);

            playerPayouts.clear();
        }
    }

    public void abortProduction() {
        for (Class<? extends ResourceStack> currentPayoutType : payoutQueue.keySet()){
            payoutQueue.get(currentPayoutType).clear();
        }
    }

    private void PayoutResourcesOfTypeWithGuaranteedBankHasEnoughInventory(
            Class<? extends ResourceStack> payoutType, Map<Color, ResourceStack> playerPayouts, Set<Color> payoutRecipients) {
        try{
            PayoutResourcesOfType(playerPayouts, payoutRecipients);
        }
        catch (NotEnoughInventoryException e) {
            System.out.println("This should never happen, but the bank has run out of resources while paying out " + payoutType.getSimpleName());
        }
    }

    private void PayoutResourcesOfType(Map<Color, ResourceStack> playerPayouts, Set<Color> payoutRecipients) throws NotEnoughInventoryException {
        for (Color playerColor : payoutRecipients) {
            ResourceStack payout = playerPayouts.get(playerColor);
            bank.removeResources(payout);
            playerInventories.get(playerColor).addResources(payout);
        }
    }

    private void addToResourcesQueue(Color playerColor, ResourceStack stack){
        if (!payoutQueue.containsKey(stack.getClass())){
            payoutQueue.put(stack.getClass(), new HashMap<>());
        }
        payoutQueue.get(stack.getClass()).merge(playerColor, stack, ResourceStack::add);
    }
}
