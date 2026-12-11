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
        for (Class<? extends ResourceStack> currentPayoutType : payoutQueue.keySet()){
            int bankSupplyOfCurrentType = bank.getResourceCount(currentPayoutType);

            if (bankSupplyOfCurrentType == 0){
                payoutQueue.get(currentPayoutType).clear();
                continue;
            }

            int payoutSize = 0;
            Set<Color> payoutRecipients = new HashSet<Color>();
            for (Color playerColor : payoutQueue.get(currentPayoutType).keySet()){
                int currentPayoutSize = payoutQueue.get(currentPayoutType).get(playerColor).getSize();
                if (currentPayoutSize > 0){
                    payoutSize += currentPayoutSize;
                    payoutRecipients.add(playerColor);
                }
            }
            if (payoutRecipients.isEmpty()){
                continue;
            }
            if (payoutSize > bankSupplyOfCurrentType){
                if(payoutRecipients.size() == 1){
                    Color recipientColor = payoutRecipients.iterator().next();
                    ResourceStack currentStack = payoutQueue.get(currentPayoutType).get(recipientColor);
                    ResourceStack stackWithCorrectedAmount = currentStack.subtract(currentStack.getSize() - bankSupplyOfCurrentType);
                    payoutQueue.get(currentPayoutType).put(recipientColor, stackWithCorrectedAmount);
                }
                else{
                    payoutQueue.get(currentPayoutType).clear();
                    continue;
                }
            }

            PayoutResourcesOfTypeWithGuaranteedBankHasEnoughInventory(currentPayoutType, payoutRecipients);

            payoutQueue.get(currentPayoutType).clear();
        }
    }

    public void abortProduction() {
        for (Class<? extends ResourceStack> currentPayoutType : payoutQueue.keySet()){
            payoutQueue.get(currentPayoutType).clear();
        }
    }

    private void PayoutResourcesOfTypeWithGuaranteedBankHasEnoughInventory(Class<? extends ResourceStack> payoutType, Set<Color> payoutRecipients) {
        try{
            PayoutResourcesOfType(payoutType, payoutRecipients);
        }
        catch (NotEnoughInventoryException e) {
            System.out.println("This should never happen, but the bank has run out of resources while paying out " + payoutType.getSimpleName());
        }
    }

    private void PayoutResourcesOfType(Class<? extends ResourceStack> payoutType, Set<Color> payoutRecipients) throws NotEnoughInventoryException {
        for (Color playerColor : payoutRecipients) {
            bank.removeResources(payoutQueue.get(payoutType).get(playerColor));
            playerInventories.get(playerColor).addResources(payoutQueue.get(payoutType).get(playerColor));
        }
    }

    private void addToResourcesQueue(Color playerColor, ResourceStack stack){
        if (!payoutQueue.containsKey(stack.getClass())){
            payoutQueue.put(stack.getClass(), new HashMap<>());
        }
        payoutQueue.get(stack.getClass()).merge(playerColor, stack, ResourceStack::add);
    }
}
