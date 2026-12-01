package catan.game_table.domain.match_model;

import catan.game_table.domain.Color;
import catan.game_table.domain.Dice;
import catan.game_table.domain.Playable;
import catan.game_table.domain.bank.Buyable;
import catan.game_table.domain.bank.PurchaseHelper;
import catan.game_table.domain.board.*;
import catan.game_table.domain.exception.InvalidPlacementException;
import catan.game_table.domain.exception.InvalidTradeException;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.piece.*;
import catan.game_table.domain.resource.ResourceStack;
import catan.game_table.domain.trade.BankTradeHelper;
import catan.game_table.domain.trade.PlayerTradeHelper;
import catan.game_table.domain.trade.TradeOffer;
import catan.game_table.domain.trade.TradeTurnContext;

import java.util.ArrayList;
import java.util.List;

public class GameSession {

  private final PurchaseHelper purchaseHelper;
  private final PlayerTradeHelper playerTradeHelper;
  private final PlacementHelper placementHelper;
  private final BankTradeHelper bankTradeHelper;
  private final TradeTurnContext tradeTurnContext;

  public GameSession(PlacementHelper placementHelper,
                     PlayerTradeHelper playerTradeHelper,
                     PurchaseHelper purchaseHelper,
                     BankTradeHelper bankTradeHelper
  ) {
    this.purchaseHelper = purchaseHelper;
    this.playerTradeHelper = playerTradeHelper;
    this.placementHelper = placementHelper;
    this.bankTradeHelper = bankTradeHelper;
    this.tradeTurnContext = null;
  }

  public GameSession(PlacementHelper placementHelper,
                     PlayerTradeHelper playerTradeHelper,
                     PurchaseHelper purchaseHelper,
                     BankTradeHelper bankTradeHelper,
                     TradeTurnContext ctx
  ) {
    this.purchaseHelper = purchaseHelper;
    this.playerTradeHelper = playerTradeHelper;
    this.placementHelper = placementHelper;
    this.bankTradeHelper = bankTradeHelper;
    this.tradeTurnContext = ctx;
  }


  public void rollDice(Color player, Dice dice) {
    // this probably has a side effect on the board right?
    dice.roll();
  }


  public void play(Color player, Playable item) {
    item.onPlayEffect();
  }

  public void buy(Color player, Buyable item) throws NotEnoughInventoryException {
    boolean purchaseSuccess = this.purchaseHelper.buyDevelopment(item);
    if (!purchaseSuccess) {
      throw new NotEnoughInventoryException();
    }
  }

  private void checkForMalformedTrade(TradeOffer trade) {
    Color receiver = trade.getReceiver();
    if (receiver == Color.NONE) {
      throw new InvalidTradeException("Trade must go to someone");
    } else if (trade.getProposer() == receiver) {
      throw new InvalidTradeException("Cannot offer to same player as proposed");
    }
  }

  public void proposePlayerTrade(Color player, Color otherPlayer, TradeOffer trade) {

    this.checkForMalformedTrade(trade);

    if (otherPlayer == Color.NONE) {
      throw new InvalidTradeException("Trade must go to someone");
    } else if (player == otherPlayer) {
      throw new InvalidTradeException("Cannot offer to same player as proposed");
    }

    this.playerTradeHelper.proposeTrade(player, trade);

  }

  public void acceptPlayerTrade(Color player, Color otherPlayer, TradeOffer trade) {

    this.checkForMalformedTrade(trade);

    if (otherPlayer == Color.NONE) {
      throw new InvalidTradeException("Trade must go to someone");
    } else if (player == otherPlayer) {
      throw new InvalidTradeException("Cannot offer to same player as proposed");
    }

    this.playerTradeHelper.conductTrade(player, trade);
  }

  public void counterPlayerTrade(Color player, TradeOffer original, TradeOffer counter) {
    this.checkForMalformedTrade(counter);
    this.playerTradeHelper.counterTrade(player, original, counter);
  }

  public void refusePlayerTrade(Color player, TradeOffer trade) {
    this.checkForMalformedTrade(trade);
    this.playerTradeHelper.refuseTrade(player, trade);
  }

  public void finalizePlayerTrade(Color player, TradeOffer trade) {
    this.checkForMalformedTrade(trade);
    this.playerTradeHelper.refuseTrade(player, trade);
  }

  public List<Location> getValidPlacements(Color player, Piece piece) {
    List<Location> validLocations = new ArrayList<>();

    Class<? extends Piece> piece_class = piece.getClass();

    if (piece_class.equals(Harbor.class)) {
      throw new IllegalArgumentException("Cannot move a harbor");
    } else if (piece_class.equals(City.class) || piece_class.equals(Settlement.class)) {
      // stupid ass java does not let me return direcctly
      // because getvalidbuildingspots returns a list of vertices
      // and it is apparently not smart enough to know that vertex inherits from location
      validLocations.addAll(this.placementHelper.getValidBuildingSpots(player));
    } else if (piece_class.equals(Robber.class)) {
      validLocations.addAll(this.placementHelper.getValidRobberSpots());
    } else if (piece_class.equals(Road.class)) {
      validLocations.addAll(this.placementHelper.getValidRoadSpots(player));
    } else {
      throw new RuntimeException("Invalid piece type");
    }

    return validLocations;
  }

  private void checkPieceLocationType(Color player, Piece piece, Location location) {
    Class<? extends Location> locationType = location.getClass();
    Class<? extends Piece> pieceType = piece.getClass();

    boolean is_building = pieceType.equals(City.class) || pieceType.equals(Settlement.class);

    if (pieceType.equals(Robber.class) || pieceType.equals(Harbor.class)) {
      throw new InvalidPlacementException("Cannot build either robber or harbor");
    }

    //? should this logic be passed into the purchaseHelper itself?
    if (is_building && !locationType.equals(Vertex.class)) {
      throw new InvalidPlacementException("Settlements/Cities can only be build on points");
    }

    if (pieceType.equals(Road.class) && !locationType.equals(Edge.class)) {
      throw new InvalidPlacementException("Roads can only be build on edges");
    }
  }

  public void place(Color player, Piece piece, Location location) {
    this.checkPieceLocationType(player, piece, location);
    this.placementHelper.place(player, piece, location);
  }

  public void build(Color player, Piece piece, Location location) {
    this.checkPieceLocationType(player, piece, location);
    this.purchaseHelper.build(player, piece, location);
    this.place(player, piece, location);

  }

  public void tradeWithBank(Color player, ResourceStack give, ResourceStack receive) {
    this.bankTradeHelper.tradeWithBank(player, give, receive);
  }


}

