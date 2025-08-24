package edu.macalester.comp127.hw2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class CannonBallTest {

    // TODO: Uncomment this test
    @Test
    public void testBasicUpdatePosition() {
        CannonBall ball = new CannonBall(100, 100, 100, 45, 1100, 600);
    
        ball.updatePosition(0.1);
        assertEquals(107.071, ball.getCenterX(), 0.001);
        assertEquals(92.9289, ball.getCenterY(), 0.001);
    
        ball.updatePosition(0.1);
        assertEquals(114.142, ball.getCenterX(), 0.001);
        assertEquals(85.9558, ball.getCenterY(), 0.001);
    
        ball.updatePosition(0.1);
        assertEquals(121.213, ball.getCenterX(), 0.001);
        assertEquals(79.0807, ball.getCenterY(), 0.001);
    }

    //TODO: Add more test methods
    //  return true when ball is within the bounds
    @Test
    public void testUpdatePositionWithinBounds(){
    CannonBall ball = new CannonBall(50, 50, 100, 45, 200, 200);
        boolean result = ball.updatePosition(0.1);
        assertTrue(result, "updatePosition should return true when within bounds");
 }


    // return false if move is out of bounds, and ball's position stays unchanged when out of bounds
    @Test
    public void testUpdatePositionOutOfBounds() {
        CannonBall ball = new CannonBall(50, 50, 100, 45, 100, 100);
        double initialX = ball.getCenterX();
        double initialY = ball.getCenterY();
        boolean result = ball.updatePosition(1);
        assertFalse(result, "updatePosition should return false when out-of-bounds");

        assertEquals(initialX, ball.getCenterX(), 0.001, "Ball X coordinate should not change when out-of-bounds");
        assertEquals(initialY, ball.getCenterY(), 0.001, "Ball Y coordinate should not change when out-of-bounds");
    }

}
