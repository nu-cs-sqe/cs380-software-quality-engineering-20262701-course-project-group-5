package catan.game_table.ui.views;

import catan.game_table.domain.Color;
import catan.game_table.domain.piece.PieceType;
import catan.game_table.ui.util.GameBoardPrinter;

import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.*;
import java.util.function.Consumer;

public class PlacementView implements View {

    private static final String BUNDLE_NAME = "messages";

    private ResourceBundle messages;
    private Locale locale;

    private final GameBoardPrinter gameBoardPrinter;
    private final Scanner scanner;
    private Consumer<String> onPlaceCallback;

    public PlacementView(GameBoardPrinter gameBoardPrinter) {
        this.locale = Locale.forLanguageTag("en");
        this.messages = ResourceBundle.getBundle(BUNDLE_NAME, locale);
        this.gameBoardPrinter = gameBoardPrinter;
        this.scanner = new Scanner(System.in, StandardCharsets.UTF_8);
    }

    @Override
    public void show() {
        String locationID = awaitUserInput();
        onPlaceCallback.accept(locationID);
    }

    @Override
    public void hide() {

    }

    public void showValidSpots(PieceType pieceType, Set<String> validSpotIDs) {

        gameBoardPrinter.printBoard(validSpotIDs);

        String pieceTypeName = messages.getString(pieceType.toString());

        String introFormatString = messages.getString("canPlacePieceAt");
        printMessage(MessageFormat.format(introFormatString, pieceTypeName));

        StringBuilder outputBuilder = new StringBuilder();
        List<String> IDList = new ArrayList<>(validSpotIDs.stream().toList());

        if (!IDList.isEmpty()) {
            outputBuilder.append(IDList.getFirst());
        }

        if (IDList.size() > 1) {
            IDList.removeFirst();
            String formatString = messages.getString("listEntry");
            for (String ID : IDList) {
                String entry = MessageFormat.format(formatString, ID);
                outputBuilder.append(entry);
            }
        }

        String output = outputBuilder.toString();
        printMessage(output);

    }

    public void setPlaceCallback(Consumer<String> callback) {
        this.onPlaceCallback = callback;
    }

    public void showInvalidPlacementMessage() {
        printMessage(messages.getString("invalidPlacement"));
    }

    public void setLanguage(Locale locale) {
        this.locale = locale;
        this.messages = ResourceBundle.getBundle(BUNDLE_NAME, locale);
    }

    public void showLongestRoadMessage(Color playerColor) {
        String formatString = messages.getString("longestRoadAwarded");
        String output = MessageFormat.format(formatString, playerColor.toString());
        printMessage(output);
    }

    private void printMessage(String message) {
        System.out.println(message);
    }

    private String awaitUserInput() {
        return scanner.nextLine();
    }

}