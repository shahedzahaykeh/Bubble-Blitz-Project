package edu.macalester.comp127.hw2;

import edu.macalester.graphics.CanvasWindow;
import edu.macalester.graphics.Ellipse;

/**
 * Represents a cannon ball that follows a parabolic arc based on physics equations.
 */
@SuppressWarnings("WeakerAccess")
public class CannonBall {
    public static final double GRAVITY = -9.8;
    public static final double BALL_RADIUS = 2.5;

    //TODO: Add instance variables. Remember that instance variables may or may not have corresponding constructor parameters.

    private Ellipse ballShape;
    private double centerX;
    private double centerY; 
    private double maxX; 
    private double maxY;
    private double initialSpeed;
    private double initialAngle;
    private double initial_x_velocity;
    private double initial_y_velocity;


    public CannonBall(
            double centerX,
            double centerY,
            double initialSpeed,
            double initialAngle,
            double maxX,
            double maxY) {

        // TODO: implement me.
        //        
        // You'll need to initialize ballShape.
        // Hint: Look at Ellipse's available constructors.
        //
        // You'll also need to initialize the instance variables you added above.
        //
        // To compute the initial velocity:
        //
        // double initialAngleRadians = Math.toRadians(initialAngle);
        //initialSpeed * cos(initialAngleInRadians)   // initial x velocity
        //initialSpeed * -sin(initialAngleInRadians)  // initial y velocity
        //
        // (You'll need to figure out how to use those values.)

        this.ballShape= new Ellipse(centerX, centerY, BALL_RADIUS*2, BALL_RADIUS*2);
        ballShape.setFillColor(java.awt.Color.BLACK);

        this.initialSpeed = initialSpeed;
        this.initialAngle = initialAngle;
        this.maxX = maxX;
        this.maxY = maxY;
        this.centerX = centerX;
        this.centerY = centerY;
        double initialAngleRadians = Math.toRadians(initialAngle);
        this.initial_x_velocity = initialSpeed * Math.cos(initialAngleRadians); 
        this.initial_y_velocity = initialSpeed * - Math.sin(initialAngleRadians);
    }

    /**
     * Update the cannon ball's position if it is in bounds
     * @return true if the ball is in within the maxXBound and maxYBound
     */
    public boolean updatePosition(double dt) {
        //TODO: fix me

        centerX += dt * initial_x_velocity;
        centerY += dt * initial_y_velocity;

        if (centerX > 0 && centerY > 0 && centerX <= maxX && centerY <= maxY) {
            ballShape.setPosition(centerX, centerY);
            initial_y_velocity -= (GRAVITY * dt);
            return true;
        } else{
            return false;
        }
       
    }

    /**
     * Adds the cannonball's shape to the given canvas.
     */
    public void addToCanvas(CanvasWindow canvas) {
        canvas.add(ballShape);
    }

    /**
     * Removes the cannonball's shape from the given canvas.
     */
    public void removeFromCanvas(CanvasWindow canvas) {
        canvas.remove(ballShape);
    }

    public double getCenterX() {
        return ballShape.getX();
    }

    public double getCenterY() {
        return ballShape.getY();
    }

}
