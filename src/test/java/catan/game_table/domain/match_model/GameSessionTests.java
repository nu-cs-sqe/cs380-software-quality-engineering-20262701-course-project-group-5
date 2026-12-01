package catan.game_table.domain.match_model;

import catan.game_table.domain.*;
import catan.game_table.domain.bank.Bank;
import catan.game_table.domain.bank.BankResourceDistributor;
import catan.game_table.domain.bank.Buyable;
import catan.game_table.domain.bank.PurchaseHelper;
import catan.game_table.domain.board.*;
import catan.game_table.domain.development.*;
import catan.game_table.domain.exception.InvalidPlacementException;
import catan.game_table.domain.exception.InvalidTradeException;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.piece.*;
import catan.game_table.domain.resource.*;
import catan.game_table.domain.trade.BankTradeHelper;
import catan.game_table.domain.trade.PlayerTradeHelper;
import catan.game_table.domain.trade.TradeOffer;
import catan.game_table.domain.trade.TradeTurnContext;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.FieldSource;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class GameSessionTests {

  private static final Bank mockedBank = EasyMock.createMock(Bank.class);
  private static final TradeTurnContext mockedTradeContext = EasyMock.createMock(TradeTurnContext.class);
  private static final Map<Color, ResourceInventory> mockedInventories = new HashMap<>();
  private static final GameBoard mockedBoard = EasyMock.createMock(GameBoard.class);
  private static final Color proposer = Color.RED;
  private static final Color receiver = Color.BLUE;

  @Test
  public void Roll_Dice_Doesnt_Crash() {
    Dice dice = EasyMock.createMock(Dice.class);

    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    EasyMock.expect(dice.roll()).andReturn(4);
    EasyMock.replay(dice);

    assertDoesNotThrow(() -> session.rollDice(Color.NONE, dice));

    EasyMock.verify(dice);
  }

  @Test
  public void Play_Item_Knight() {
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    Playable knight = EasyMock.createMock(Knight.class);

    // this is how you expect a void method
    knight.onPlayEffect();
    EasyMock.expectLastCall();
    EasyMock.replay(knight);

    session.play(Color.NONE, knight);

    EasyMock.verify(knight);
  }

  @Test
  public void Play_Item_Monopoly() {
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    Playable monopoly = EasyMock.createMock(Monopoly.class);

    monopoly.onPlayEffect();
    EasyMock.expectLastCall();
    EasyMock.replay(monopoly);

    session.play(Color.NONE, monopoly);

    EasyMock.verify(monopoly);
  }

  @Test
  public void Play_Item_RoadBuilder() {
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    Playable roadbuilder = EasyMock.createMock(RoadBuilder.class);

    roadbuilder.onPlayEffect();
    EasyMock.expectLastCall();
    EasyMock.replay(roadbuilder);

    session.play(Color.NONE, roadbuilder);

    EasyMock.verify(roadbuilder);
  }

  @Test
  public void Play_Item_VP() {
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    Playable vp = EasyMock.createMock(VictoryPoint.class);

    vp.onPlayEffect();
    EasyMock.expectLastCall();
    EasyMock.replay(vp);

    session.play(Color.NONE, vp);

    EasyMock.verify(vp);
  }

  @Test
  public void Play_Item_YOP() {
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    Playable yop = EasyMock.createMock(YearOfPlenty.class);

    yop.onPlayEffect();
    EasyMock.expectLastCall();
    EasyMock.replay(yop);

    session.play(Color.NONE, yop);

    EasyMock.verify(yop);
  }

  @Test
  public void Buy_Dev_Success() {

    PurchaseHelper purchaseHelper = EasyMock.createMock(PurchaseHelper.class);
    Buyable dev = EasyMock.createMock(Knight.class);

    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            purchaseHelper,
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    EasyMock.expect(purchaseHelper.buyDevelopment(dev)).andReturn(true);
    EasyMock.replay(purchaseHelper, dev);

    try {
      session.buy(Color.NONE, dev);
    } catch (NotEnoughInventoryException e) {
      throw new RuntimeException("Unexpected exception in test");
    }


    EasyMock.verify(purchaseHelper, dev);
  }

  @Test
  public void Buy_Dev_Failure() {

    PurchaseHelper purchaseHelper = EasyMock.createMock(PurchaseHelper.class);
    Buyable dev = EasyMock.createMock(Knight.class);

    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            purchaseHelper,
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    EasyMock.expect(purchaseHelper.buyDevelopment(dev)).andReturn(false);
    EasyMock.replay(purchaseHelper, dev);


    Exception expected = new NotEnoughInventoryException();
    Exception actual = assertThrows(expected.getClass(), () -> session.buy(Color.NONE, dev));
    assertEquals(expected.getClass(), actual.getClass());
  }

  @Test
  public void Build_City_At_Vertex_Valid() {
    PurchaseHelper purchaser = EasyMock.createMock(PurchaseHelper.class);
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            purchaser,
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    BankResourceDistributor dist = EasyMock.createMock(BankResourceDistributor.class);
    ScoreTracker tracker = EasyMock.createMock(ScoreTracker.class);

    // cannot mock edge because actually checking the concrete class
    Location vertex = new Vertex(new Point(0, 1));
    Piece city = new City(new PieceData(Color.BLUE, PieceType.CITY), dist, tracker);

    purchaser.build(Color.NONE, city, vertex);
    EasyMock.expectLastCall();


    EasyMock.replay(purchaser);
    assertDoesNotThrow(() -> session.build(Color.NONE, city, vertex));

    EasyMock.verify(purchaser);

  }

  @Test
  public void Build_Settlement_At_Vertex_But_With_Not_Enough_Stuff() {
    PurchaseHelper purchaser = EasyMock.createMock(PurchaseHelper.class);
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            purchaser,
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    BankResourceDistributor dist = EasyMock.createMock(BankResourceDistributor.class);
    ScoreTracker tracker = EasyMock.createMock(ScoreTracker.class);

    // cannot mock edge because actually checking the concrete class
    Location vertex = new Vertex(new Point(0, 1));
    Piece settlement = new Settlement(new PieceData(Color.BLUE, PieceType.CITY), dist, tracker);


    Exception ex = new NotEnoughInventoryException();
    purchaser.build(Color.BLUE, settlement, vertex);
    EasyMock.expectLastCall().andStubThrow(ex);
    EasyMock.replay(purchaser);

    assertThrows(ex.getClass(), () -> session.build(Color.BLUE, settlement, vertex));


  }

  @Test
  public void Build_Road_At_Edge_Valid() {
    PurchaseHelper purchaser = EasyMock.createMock(PurchaseHelper.class);
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            purchaser,
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    // cannot mock edge because actually checking the concrete class
    Location edge = new Edge(new Point(1, 0), new Point(0, 0));
    Piece road = new Road(EasyMock.createMock(PieceData.class));

    purchaser.build(Color.RED, road, edge);
    EasyMock.expectLastCall();

    EasyMock.replay(purchaser);
    assertDoesNotThrow(() -> session.build(Color.RED, road, edge));

    EasyMock.verify(purchaser);

  }

  // it is either creating this or having to copy paste even more tests
  static final List<Location> locations_invalid_for_buildings = List.of(
          new Edge(
                  new Point(0, 0),
                  new Point(1, 0)
          ),
          new HillsHex(1,
                  new HashSet<>(List.of(
                          new Vertex(new Point(0, 1)),
                          new Vertex(new Point(1, 1)),
                          new Vertex(new Point(2, 1)),
                          new Vertex(new Point(2, 2)),
                          new Vertex(new Point(1, 2)),
                          new Vertex(new Point(0, 2)))
                  ),
                  new HashSet<>(List.of(
                          new Edge(new Point(0, 1), new Point(1, 1)),
                          new Edge(new Point(1, 1), new Point(2, 1)),
                          new Edge(new Point(2, 1), new Point(2, 2)),
                          new Edge(new Point(2, 2), new Point(1, 2)),
                          new Edge(new Point(1, 2), new Point(0, 2)),
                          new Edge(new Point(0, 2), new Point(0, 1)))
                  ),
                  new ArrayList<>()
          )
  );

  @ParameterizedTest
  @FieldSource("locations_invalid_for_buildings")
  public void Build_Settlement_At_Hex_Invalid(Location location) {
    PurchaseHelper purchaser = EasyMock.createMock(PurchaseHelper.class);
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            purchaser,
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    BankResourceDistributor dist = EasyMock.createMock(BankResourceDistributor.class);
    ScoreTracker tracker = EasyMock.createMock(ScoreTracker.class);

    Piece settlement = new Settlement(new PieceData(Color.BLUE, PieceType.CITY), dist, tracker);

    purchaser.build(Color.NONE, settlement, location);
    EasyMock.expectLastCall();
    EasyMock.replay(purchaser);

    Exception expected = new InvalidPlacementException("Settlements/Cities can only be build on points");
    Exception actual = assertThrows(expected.getClass(), () -> session.build(Color.RED, settlement, location));

    assertEquals(expected.getMessage(), actual.getMessage());

  }

  @Test
  public void Build_Road_At_Hex_Invalid() {
    PurchaseHelper purchaser = EasyMock.createMock(PurchaseHelper.class);
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            purchaser,
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    Piece settlement = new Road(new PieceData(Color.RED, PieceType.CITY));

    Location location = EasyMock.createMock(Hex.class);
    purchaser.build(Color.RED, settlement, location);
    EasyMock.expectLastCall();
    EasyMock.replay(purchaser);

    Exception expected = new InvalidPlacementException("Roads can only be build on edges");
    Exception actual = assertThrows(expected.getClass(), () -> session.build(Color.RED, settlement, location));

    assertEquals(expected.getMessage(), actual.getMessage());

  }

  static final List<Piece> invalid_pieces = List.of(new Harbor(), new Robber());

  @ParameterizedTest
  @FieldSource("invalid_pieces")
  public void Build_Invalid_Pieces_Test(Piece piece) {
    PurchaseHelper purchaser = EasyMock.createMock(PurchaseHelper.class);
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            purchaser,
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    Location location = EasyMock.createMock(Hex.class);
    purchaser.build(Color.NONE, piece, location);
    EasyMock.expectLastCall();
    EasyMock.replay(purchaser);

    Exception expected = new InvalidPlacementException("Cannot build either robber or harbor");
    Exception actual = assertThrows(expected.getClass(), () -> session.build(Color.NONE, piece, location));

    assertEquals(expected.getMessage(), actual.getMessage());

  }

  @Test
  public void Propose_Player_Trade_Same_Player_Unsuccessful() {
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    Exception expected = new InvalidTradeException("Cannot offer to same player as proposed");

    List<ResourceStack> offered = new ArrayList<>();
    List<ResourceStack> requested = new ArrayList<>();

    Exception actual = assertThrows(expected.getClass(), () -> {
      session.proposePlayerTrade(proposer, proposer, new TradeOffer(proposer, proposer, requested, offered));
    });
    assertEquals(expected.getClass(), actual.getClass());
    assertEquals(expected.getMessage(), actual.getMessage());


  }

  @Test
  public void Propose_Player_Trade_To_No_One_Unsuccessful() {
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    List<ResourceStack> offered = new ArrayList<>();
    List<ResourceStack> requested = new ArrayList<>();

    Exception expected = new InvalidTradeException("Trade must go to someone");
    Exception actual = assertThrows(expected.getClass(), () -> {
      session.proposePlayerTrade(proposer, Color.NONE, new TradeOffer(proposer, Color.NONE, requested, offered));
    });
    assertEquals(expected.getClass(), actual.getClass());
    assertEquals(expected.getMessage(), actual.getMessage());

  }

  @Test
  public void Propose_Player_Trade_Successful() {
    PlayerTradeHelper trader = EasyMock.createMock(PlayerTradeHelper.class);
    GameSession session = new GameSession(
            new PlacementHelper(),
            trader,
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );


    List<ResourceStack> offered = new ArrayList<>();
    List<ResourceStack> requested = new ArrayList<>();
    TradeOffer offer = new TradeOffer(proposer, receiver, requested, offered);

    trader.proposeTrade(proposer, offer); // from self
    EasyMock.expectLastCall();

    EasyMock.replay(trader);


    try {
      session.proposePlayerTrade(proposer, receiver, offer); // to other
    } catch (Exception e) {
      throw new RuntimeException("Unexpected call failure");
    }

    // I suppose the test is for a call to add the trade offer to the ledger
    EasyMock.verify(trader);
  }

  @Test
  public void Accept_Player_Trade_Successful() {
    PlayerTradeHelper trader = EasyMock.createMock(PlayerTradeHelper.class);
    GameSession session = new GameSession(
            new PlacementHelper(),
            trader,
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    List<ResourceStack> offered = List.of(new OreResourceStack(1));
    List<ResourceStack> requested = List.of(new GrainResourceStack(1));
    TradeOffer offer = new TradeOffer(proposer, receiver, requested, offered);

    trader.conductTrade(proposer, offer);
    EasyMock.expectLastCall();


    EasyMock.replay(trader);

    session.acceptPlayerTrade(proposer, receiver, offer);

    EasyMock.verify(trader);
  }

  @Test
  public void Accept_Player_Trade_To_No_One_Unsuccessful() {
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    List<ResourceStack> offered = new ArrayList<>();
    List<ResourceStack> requested = new ArrayList<>();

    Exception expected = new InvalidTradeException("Trade must go to someone");
    Exception actual = assertThrows(expected.getClass(), () -> {
      session.acceptPlayerTrade(proposer, Color.NONE, new TradeOffer(proposer, Color.NONE, requested, offered));
    });
    assertEquals(expected.getClass(), actual.getClass());
    assertEquals(expected.getMessage(), actual.getMessage());

  }

  @Test
  public void Accept_Player_Trade_To_Same_Player_Unsuccessful() {
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    List<ResourceStack> offered = new ArrayList<>();
    List<ResourceStack> requested = new ArrayList<>();

    Exception expected = new InvalidTradeException("Cannot offer to same player as proposed");
    Exception actual = assertThrows(expected.getClass(), () -> {
      session.acceptPlayerTrade(proposer, proposer, new TradeOffer(proposer, proposer, requested, offered));
    });
    assertEquals(expected.getClass(), actual.getClass());
    assertEquals(expected.getMessage(), actual.getMessage());

  }

  @Test
  public void Accept_Player_Trade_Not_Enough_Resources_Unsuccessful() {
    PlayerTradeHelper trader = EasyMock.createMock(PlayerTradeHelper.class);
    GameSession session = new GameSession(
            new PlacementHelper(),
            trader,
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    List<ResourceStack> offered = List.of(new OreResourceStack(1));
    List<ResourceStack> requested = List.of(new GrainResourceStack(1));
    TradeOffer offer = new TradeOffer(proposer, receiver, requested, offered);

    trader.conductTrade(proposer, offer);

    Exception expected_ex = new InvalidTradeException("Not enough resources for that trade");
    EasyMock.expectLastCall().andThrow(expected_ex);
    EasyMock.replay(trader);

    boolean exception_seen = false;

    try {
      session.acceptPlayerTrade(proposer, receiver, offer);
    } catch (Exception e) {
      assertEquals(e.getMessage(), expected_ex.getMessage());
      exception_seen = true;
    }
    assertTrue(exception_seen);
    EasyMock.verify(trader);

  }

  @Test
  public void Get_Valid_Placements_Tests_City_At_Least_One() {
    PieceData data = EasyMock.createMock(PieceData.class);
    BankResourceDistributor dist = EasyMock.createMock(BankResourceDistributor.class);
    ScoreTracker tracker = EasyMock.createMock(ScoreTracker.class);

    PlacementHelper placer = EasyMock.createMock(PlacementHelper.class);
    GameSession session = new GameSession(
            placer,
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    Piece piece = new City(data, dist, tracker);

    EasyMock.expect(placer.getValidBuildingSpots(Color.RED)).andReturn(List.of(new Vertex(new Point(0, 0))));
    EasyMock.replay(placer);

    List<Location> actual_locs = session.getValidPlacements(Color.RED, piece);

    assertFalse(actual_locs.isEmpty());


    EasyMock.verify(placer);

  }

  @Test
  public void Get_Valid_Placements_Tests_Road_At_Least_One() {
    PieceData data = EasyMock.createMock(PieceData.class);

    PlacementHelper placer = EasyMock.createMock(PlacementHelper.class);
    GameSession session = new GameSession(
            placer,
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    Piece piece = new Road(data);

    Edge edge = new Edge(new Point(0, 0), new Point(1, 0));
    EasyMock.expect(placer.getValidRoadSpots(Color.RED)).andReturn(List.of(edge));
    EasyMock.replay(placer);

    List<Location> actual_locs = session.getValidPlacements(Color.RED, piece);

    assertFalse(actual_locs.isEmpty());


    EasyMock.verify(placer);

  }

  @Test
  public void Get_Valid_Placements_Test_Settlement_NONE() {
    PieceData data = EasyMock.createMock(PieceData.class);
    BankResourceDistributor dist = EasyMock.createMock(BankResourceDistributor.class);
    ScoreTracker tracker = EasyMock.createMock(ScoreTracker.class);

    PlacementHelper placer = EasyMock.createMock(PlacementHelper.class);
    GameSession session = new GameSession(
            placer,
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    Piece piece = new Settlement(data, dist, tracker);

    EasyMock.expect(placer.getValidBuildingSpots(Color.RED)).andReturn(new ArrayList<>());
    EasyMock.replay(placer);

    List<Location> actual_locs = session.getValidPlacements(Color.RED, piece);

    assertTrue(actual_locs.isEmpty());


    EasyMock.verify(placer);

  }

  @Test
  public void Get_Valid_Placements_Try_To_Move_Harbor() {

    PlacementHelper placer = EasyMock.createMock(PlacementHelper.class);
    GameSession session = new GameSession(
            placer,
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    Exception expected = new IllegalArgumentException("Cannot move a harbor");
    Exception actual = assertThrowsExactly(
            expected.getClass(),
            () -> session.getValidPlacements(Color.NONE, new Harbor())
    );

    assertEquals(expected.getMessage(), actual.getMessage());

  }

  @Test
  public void Get_Valid_Placements_Try_To_Move_Other_For_Jacoco_Coverage() {

    PlacementHelper placer = EasyMock.createMock(PlacementHelper.class);
    GameSession session = new GameSession(
            placer,
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    Exception expected = new RuntimeException("Invalid piece type");
    Exception actual = assertThrowsExactly(expected.getClass(), () -> session.getValidPlacements(Color.RED, EasyMock.createMock(Piece.class)));

    assertEquals(expected.getMessage(), actual.getMessage());

  }

  @Test
  public void Get_Valid_Placements_Try_To_Move_Robber() {

    PlacementHelper placer = EasyMock.createMock(PlacementHelper.class);
    GameSession session = new GameSession(
            placer,
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            new BankTradeHelper(mockedBoard,
                    mockedBank,
                    mockedInventories,
                    mockedTradeContext
            )
    );

    EasyMock.expect(placer.getValidRobberSpots()).andReturn(new ArrayList<>());
    EasyMock.replay(placer);

    List<Location> locs = session.getValidPlacements(Color.NONE, new Robber());

    assertTrue(locs.isEmpty());
    EasyMock.verify(placer);

  }


  @Test
  public void Bank_Trade_Valid() {

    BankTradeHelper bankTradeHelper = EasyMock.createMock(BankTradeHelper.class);
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            bankTradeHelper
    );

    ResourceStack give = new OreResourceStack(4);
    ResourceStack receive = new WoolResourceStack(1);

    bankTradeHelper.tradeWithBank(Color.RED, give, receive);
    EasyMock.expectLastCall();

    EasyMock.replay(bankTradeHelper);

    session.tradeWithBank(Color.RED, give, receive);


    EasyMock.verify(bankTradeHelper);


  }

  static List<Arguments> invalid_bank_trades = List.of(
          Arguments.arguments(
                  new GrainResourceStack(1),
                  new BrickResourceStack(4)
          ),
          Arguments.arguments(
                  new LumberResourceStack(3),
                  new WoolResourceStack(1)
          )
  );

  @ParameterizedTest
  @FieldSource("invalid_bank_trades")
  public void Bank_Trade_Invalid_Due_To_Number_Of_Resource(ResourceStack give, ResourceStack receive) {

    BankTradeHelper bankTradeHelper = EasyMock.createMock(BankTradeHelper.class);
    GameSession session = new GameSession(
            new PlacementHelper(),
            new PlayerTradeHelper(mockedInventories, mockedTradeContext),
            new PurchaseHelper(),
            bankTradeHelper
    );

    Exception expected = new InvalidPlacementException("Trade needs to be 4 to 1");

    bankTradeHelper.tradeWithBank(Color.RED, give, receive);
    EasyMock.expectLastCall().andStubThrow(expected);

    EasyMock.replay(bankTradeHelper);

    // I guess for the time being this just tests that the exception would not be swallowed
    Exception actual = assertThrows(expected.getClass(), () -> session.tradeWithBank(Color.RED, give, receive));

    assertEquals(expected.getMessage(), actual.getMessage());

    EasyMock.verify(bankTradeHelper);

  }
}
