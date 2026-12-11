package catan.game_table.domain;

import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.PlacementEvent;
import org.easymock.EasyMock;
import org.easymock.IMockBuilder;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class GameControllerTests {

    @Test
    public void Update_GivenNoEvent_AndSessionHasInvalidEvent_ExpectUpdateWithoutStartEvent() {

        Event event = EasyMock.createMock(PlacementEvent.class);
        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        EasyMock.expect(gameSession.peekCurrentEvent()).andReturn(event);

        IMockBuilder<GameController> builder = EasyMock.partialMockBuilder(GameController.class);
        builder.withConstructor(GameSession.class);
        builder.withArgs(gameSession);
        builder.addMockedMethod("updateWithoutEvent");
        builder.addMockedMethod("canHandleEventType");
        builder.addMockedMethod("startHandlingEvent");
        GameController gameController = builder.createMock();

        gameController.updateWithoutEvent();
        EasyMock.expectLastCall();
        EasyMock.expect(gameController.canHandleEventType(event)).andReturn(false);

        EasyMock.replay(gameController, gameSession, event);

        gameController.update();

        assertTrue(gameController.handledEvent.isEmpty());
        EasyMock.verify(gameController, gameSession);

    }

    @Test
    public void Update_GivenNoEvent_AndSessionHasValidEvent_ExpectUpdateAndStartEvent() {

        Event event = EasyMock.createMock(PlacementEvent.class);
        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        EasyMock.expect(gameSession.peekCurrentEvent()).andReturn(event);

        IMockBuilder<GameController> builder = EasyMock.partialMockBuilder(GameController.class);
        builder.withConstructor(GameSession.class);
        builder.withArgs(gameSession);
        builder.addMockedMethod("updateWithoutEvent");
        builder.addMockedMethod("canHandleEventType");
        builder.addMockedMethod("startHandlingEvent");
        GameController gameController = builder.createMock();

        gameController.updateWithoutEvent();
        EasyMock.expectLastCall();
        EasyMock.expect(gameController.canHandleEventType(event)).andReturn(true);
        gameController.startHandlingEvent();
        EasyMock.expectLastCall();
        gameSession.beginCurrentEvent(gameController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameController, gameSession, event);

        gameController.update();

        assertTrue(gameController.handledEvent.isPresent());
        EasyMock.verify(gameController, gameSession);

    }

    @Test
    public void Update_GivenAlreadyEvent_AndSessionHasValidEvent_ExpectUpdateWithoutStartEvent() {

        Event event = EasyMock.createMock(PlacementEvent.class);
        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        EasyMock.expect(gameSession.peekCurrentEvent()).andReturn(event);

        IMockBuilder<GameController> builder = EasyMock.partialMockBuilder(GameController.class);
        builder.withConstructor(GameSession.class);
        builder.withArgs(gameSession);
        builder.addMockedMethod("updateWithoutEvent");
        builder.addMockedMethod("canHandleEventType");
        builder.addMockedMethod("startHandlingEvent");
        GameController gameController = builder.createMock();

        gameController.handledEvent = Optional.of(event);

        gameController.updateWithoutEvent();
        EasyMock.expectLastCall();

        EasyMock.replay(gameController, gameSession, event);

        gameController.update();

        assertTrue(gameController.handledEvent.isPresent());
        assertEquals(gameController.handledEvent.get(), event);
        EasyMock.verify(gameController, gameSession);

    }

    @Test
    public void Update_GivenAlreadyEvent_AndSessionHasSameEvent_ExpectUpdateWithoutStartEvent() {

        Event event = EasyMock.createMock(PlacementEvent.class);
        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        EasyMock.expect(gameSession.peekCurrentEvent()).andReturn(event);

        IMockBuilder<GameController> builder = EasyMock.partialMockBuilder(GameController.class);
        builder.withConstructor(GameSession.class);
        builder.withArgs(gameSession);
        builder.addMockedMethod("updateWithoutEvent");
        builder.addMockedMethod("canHandleEventType");
        builder.addMockedMethod("startHandlingEvent");
        GameController gameController = builder.createMock();

        gameController.updateWithoutEvent();
        EasyMock.expectLastCall().times(2);
        EasyMock.expect(gameController.canHandleEventType(event)).andReturn(true);
        gameController.startHandlingEvent();
        EasyMock.expectLastCall();
        gameSession.beginCurrentEvent(gameController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameController, gameSession, event);

        gameController.update();
        gameController.update();

        assertTrue(gameController.handledEvent.isPresent());
        assertEquals(gameController.handledEvent.get(), event);
        EasyMock.verify(gameController, gameSession);

    }

    @Test
    public void IsEventBeingHandled_GivenEventPresent_ExpectTrue() {

        Event event = EasyMock.createMock(PlacementEvent.class);
        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        EasyMock.expect(gameSession.peekCurrentEvent()).andReturn(event);

        IMockBuilder<GameController> builder = EasyMock.partialMockBuilder(GameController.class);
        builder.withConstructor(GameSession.class);
        builder.withArgs(gameSession);
        GameController gameController = builder.createMock();

        gameController.handledEvent = Optional.of(event);

        boolean result = gameController.isEventBeingHandled();

        assertTrue(result);

    }

    @Test
    public void IsEventBeingHandled_GivenEventEmpty_ExpectFalse() {

        Event event = EasyMock.createMock(PlacementEvent.class);
        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        EasyMock.expect(gameSession.peekCurrentEvent()).andReturn(event);

        IMockBuilder<GameController> builder = EasyMock.partialMockBuilder(GameController.class);
        builder.withConstructor(GameSession.class);
        builder.withArgs(gameSession);
        GameController gameController = builder.createMock();

        gameController.handledEvent = Optional.empty();

        boolean result = gameController.isEventBeingHandled();

        assertFalse(result);

    }

    @Test
    public void UpdateWithoutEvent_WhenCalled_LeavesHandledEventUnchanged() {
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        Event event = EasyMock.createMock(PlacementEvent.class);
        GameController gameController = EasyMock.partialMockBuilder(GameController.class)
                .withConstructor(GameSession.class)
                .withArgs(gameSession)
                .addMockedMethod("canHandleEventType")
                .addMockedMethod("startHandlingEvent")
                .createMock();
        gameController.handledEvent = Optional.of(event);
        EasyMock.replay(gameController, gameSession, event);

        gameController.updateWithoutEvent();

        assertSame(event, gameController.handledEvent.orElseThrow());
        EasyMock.verify(gameController, gameSession, event);
    }

    @Test
    public void FinishHandlingEvent_GivenEventEmpty_ExpectIllegalStateException() {

        Event event = EasyMock.createMock(PlacementEvent.class);
        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        EasyMock.expect(gameSession.peekCurrentEvent()).andReturn(event);

        IMockBuilder<GameController> builder = EasyMock.partialMockBuilder(GameController.class);
        builder.withConstructor(GameSession.class);
        builder.withArgs(gameSession);
        GameController gameController = builder.createMock();

        gameController.handledEvent = Optional.empty();

        assertThrows(IllegalStateException.class, gameController::finishHandlingEvent);

    }

    @Test
    public void FinishHandlingEvent_GivenEventPresent_CompletesEventAndClearsHandledEvent() {
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameController gameController = EasyMock.partialMockBuilder(GameController.class)
                .withConstructor(GameSession.class)
                .withArgs(gameSession)
                .createMock();
        gameController.handledEvent = Optional.of(new PlacementEvent());
        gameSession.completeCurrentEvent(gameController);
        EasyMock.replay(gameSession);

        gameController.finishHandlingEvent();

        assertTrue(gameController.handledEvent.isEmpty());
        EasyMock.verify(gameSession);
    }

}
