package edu.macalester.comp127.hw2;

import edu.macalester.graphics.CanvasWindow;
import edu.macalester.graphics.Rectangle;

import java.awt.Color;
import java.util.Random;
import java.util.Scanner;

/**
 * The main game class to run the game popping bubbles.
 */
@SuppressWarnings("WeakerAccess")
public class BubbleBlitz {

    private Random random;
    private Cannon cannon;
    private BubbleManager bubbleManager;
    private CanvasWindow canvas;
    private CannonBall cannonBall;
    private Bubble bubble; 
    private double userInputtV_0, userInputdAngle;

    public static final int WINDOW_PADDING = 30;
    public static final Color SKY_COLOR = new Color(188, 217, 255);
    public static final Color GROUND_COLOR = new Color(122, 181, 107);


    public static void main(String[] args) {
        BubbleBlitz game = new BubbleBlitz();
        game.run();
    }

    public CannonBall processingTheShot(double newAngle){
        Scanner scan =  new Scanner(System.in);
        System.out.println("input a value for initial speed: ");
        double speed = scan.nextDouble();
        CannonBall ball = new CannonBall (cannon.getX1(), cannon.getY1(), speed, newAngle, 800 - WINDOW_PADDING, 600 - WINDOW_PADDING);
        ball.addToCanvas(canvas);

        return ball;
    }

    public double angleInput() {
        Scanner scan =  new Scanner(System.in);
        System.out.println("input an angles between 0 and 180: ");
        double angle = scan.nextDouble();
        cannon.updateCannon(angle);
        canvas.draw();
        return angle; 
    }

    public void repeatTheShot(CannonBall ball){
       while(bubbleManager.testHit(ball) == false && ball.updatePosition(0.1)){
        ball.updatePosition(0.1);
        canvas.draw();
        canvas.pause(10);
       }
       ball.removeFromCanvas (canvas);
       canvas.draw();
    }


    public BubbleBlitz() {
        canvas = new CanvasWindow("BubbleBlitz", 800, 600);
        random = new Random();
        bubbleManager = new BubbleManager(canvas);
    }

    public void run() {
        resetGame();
        playGame();
    }

    /**
     * Resets the canvas by removing everything and redrawing new bubbles and a new random placement for the cannon.
     */
    public void resetGame() {
        bubbleManager.removeAllBubbles();
        canvas.removeAll();
        createBackground();
        bubbleManager.generateBubbles();
        createCannon(random.nextDouble() * (canvas.getWidth() - WINDOW_PADDING) + WINDOW_PADDING, canvas.getHeight() - WINDOW_PADDING, 90);
        canvas.draw();
    }

    /**
     * Creates a cannon.
     * @param centerX The anchor position of the cannon
     * @param centerY The anchor position of the cannon
     * @param angleDegrees The direction of the cannon
     */
    private void createCannon(double centerX, double centerY, double angleDegrees) {
        cannon = new Cannon(centerX, centerY, angleDegrees);
        canvas.add(cannon);
    }

    private void playGame(){
        while (true) {
            if (bubbleManager.bubblesStillExist() == true){
                double angle = angleInput();
                CannonBall ball = processingTheShot(angle);
                repeatTheShot(ball);
            }
            if (bubbleManager.bubbleStillExists() == false) {
                resetGame();
                double angle = angleInput();
                CannonBall ball = processingTheShot(angle);
                repeatTheShot(ball);
            }
        }
    }
    /**
     * Creates the sky and ground background
     */
    private void createBackground() {
        Rectangle sky = new Rectangle(0, 0, canvas.getWidth(), canvas.getHeight());
        sky.setFillColor(SKY_COLOR);
        sky.setFilled(true);
        canvas.add(sky);

        Rectangle ground = new Rectangle(0, canvas.getHeight() - WINDOW_PADDING, canvas.getWidth(), WINDOW_PADDING);
        ground.setFilled(true);
        ground.setFillColor(GROUND_COLOR);
        ground.setStroked(false);
        canvas.add(ground);
    }

}
