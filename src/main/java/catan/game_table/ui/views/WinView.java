package catan.game_table.ui.views;

import catan.game_table.domain.Color;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class WinView {

    private final ResourceBundle messages;
    private static final Locale ENGLISH = Locale.forLanguageTag("en");
    private static final String BUNDLE_NAME = "messages";

    public WinView() {
        this.messages = ResourceBundle.getBundle(BUNDLE_NAME, ENGLISH);
    }

    public void showWinner(Color player, String name, int victoryPointCards, int victoryPointsTally) {
        System.out.println(messages.getString("winTitle"));

        System.out.println(messages.getString("winnerColor") + ": " + player.toString());
        System.out.println(messages.getString("winnerName") + ": " + name);
        System.out.println(messages.getString("winnerTally") + ": " + Integer.toString(victoryPointsTally));
        System.out.println(messages.getString("winnerVPCards") + ": " + Integer.toString(victoryPointCards));

    }

}
