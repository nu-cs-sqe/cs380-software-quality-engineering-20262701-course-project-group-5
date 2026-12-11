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
            finalizeResourcePayouts(entry.getKey(), entry.getValue());
        }
    }

    public void abortProduction() {
        for (Map<Color, ResourceStack> playerPayouts : payoutQueue.values()) {
            playerPayouts.clear();
        }
    }

    private void finalizeResourcePayouts(Class<? extends ResourceStack> payoutType, Map<Color, ResourceStack> playerPayouts) {
        int bankStock = bank.getResourceCount(payoutType);
        if (bankStock == 0) {
            playerPayouts.clear();
            return;
        }

        int totalRequested = 0;
        Set<Color> recipients = new HashSet<>();
        for (var playerPayout : playerPayouts.entrySet()) {
            int requestedAmount = playerPayout.getValue().getSize();
            if (requestedAmount > 0) {
                totalRequested += requestedAmount;
                recipients.add(playerPayout.getKey());
            }
        }
        if (recipients.isEmpty()) {
            return;
        }

        if (totalRequested > bankStock) {
            if (recipients.size() != 1) {
                playerPayouts.clear();
                return;
            }

            Color recipient = recipients.iterator().next();
            ResourceStack requestedStack = playerPayouts.get(recipient);
            ResourceStack availableStack = requestedStack.subtract(requestedStack.getSize() - bankStock);
            playerPayouts.put(recipient, availableStack);
        }

        transferPayoutsOrReportFailure(payoutType, playerPayouts, recipients);
        playerPayouts.clear();
    }

    private void transferPayoutsOrReportFailure(
            Class<? extends ResourceStack> payoutType, Map<Color, ResourceStack> playerPayouts, Set<Color> payoutRecipients) {
        try {
            transferPayouts(playerPayouts, payoutRecipients);
        } catch (NotEnoughInventoryException e) {
            System.out.println("This should never happen, but the bank has run out of resources while paying out " + payoutType.getSimpleName());
        }
    }

    private void transferPayouts(Map<Color, ResourceStack> playerPayouts, Set<Color> payoutRecipients) throws NotEnoughInventoryException {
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
