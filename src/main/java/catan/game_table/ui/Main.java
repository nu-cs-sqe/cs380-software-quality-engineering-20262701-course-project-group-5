package catan.game_table.ui;

import catan.game_table.ui.views.LobbyView;

public class Main  {
  public static void main(String[] args) {
    LobbyView lobbyView = new LobbyView();
    lobbyView.chooseLanguage();
    lobbyView.choosePlayerCount();
  }
}