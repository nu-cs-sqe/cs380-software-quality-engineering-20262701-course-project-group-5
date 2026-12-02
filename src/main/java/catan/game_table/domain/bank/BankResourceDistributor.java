package catan.game_table.domain.bank;

import catan.game_table.domain.Color;
import catan.game_table.domain.resource.ResourceInventory;
import catan.game_table.domain.resource.ResourceStack;
import catan.mvc_util.Observed;

import java.util.*;

public class BankResourceDistributor extends Observed {
    private final Bank bank;
    private final Map<Color, ResourceInventory> playerInventories;

    // Nested maps... Have I become a monster?
    private final Map<Class<? extends ResourceStack>, Map<Color, ResourceStack>> payoutQueue;

    public BankResourceDistributor(Map<Color, ResourceInventory> playerInventories, Bank bank) {
        this.playerInventories = playerInventories;
        this.bank = bank;

        payoutQueue = new HashMap<Class<? extends ResourceStack>, Map<Color, ResourceStack>>();
    }
    public void produceResources(Color color, List<ResourceStack> products){
        for (ResourceStack producedStack : products){
            Class<? extends ResourceStack> producedStackType = producedStack.getClass();
            if (! payoutQueue.containsKey(producedStackType)){
                payoutQueue.put(producedStackType, new HashMap<Color, ResourceStack>());
            }
            if (payoutQueue.get(producedStackType).containsKey(color)){
                ResourceStack combinedStack = payoutQueue.get(producedStackType).get(color).add(producedStack);
                ReplaceCurrentStackInPayoutsWith(color, combinedStack);
            }
            else{
                payoutQueue.get(producedStackType).put(color, producedStack);
            }
        }
    }

    public void finalizeProduction() {
        for (Class<? extends ResourceStack> currentPayoutType : payoutQueue.keySet()){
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
            if (payoutSize > bank.getResourceCount(currentPayoutType)){
                if(payoutRecipients.size() == 1){
                    Color recipientColor = payoutRecipients.iterator().next();
                    ResourceStack currentStack = payoutQueue.get(currentPayoutType).get(recipientColor);
                    ResourceStack stackWithCorrectedAmount = currentStack.subtract(currentStack.getSize() - bank.getResourceCount(currentPayoutType));
                    ReplaceCurrentStackInPayoutsWith(recipientColor, stackWithCorrectedAmount);
                }
                else{
                    continue;
                }
            }
            PayoutResourcesOfType(currentPayoutType, payoutRecipients);
        }
        // Clear the payout queue here
    }

    private void PayoutResourcesOfType(Class<? extends ResourceStack> payoutType, Set<Color> payoutRecipients){
        for (Color playerColor : payoutRecipients){
            playerInventories.get(playerColor).addResources(payoutQueue.get(payoutType).get(playerColor));
        }
    }

    private void ReplaceCurrentStackInPayoutsWith(Color playerColor, ResourceStack stack){
        payoutQueue.get(stack.getClass()).remove(playerColor);
        payoutQueue.get(stack.getClass()).put(playerColor, stack);
    }
}
