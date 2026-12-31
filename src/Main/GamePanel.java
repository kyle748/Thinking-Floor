package Main;
import Entity.Player;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable{

    // Set basic tile size
    final int ORIGINAL_TILE_SIZE = 16; // 16x16

    // Scale for newer computers with higher resolution
    int scale = 2;

    // Create tile size from these two
    public int tileSize = ORIGINAL_TILE_SIZE * scale;

    // Create the max width/height in tiles
    final int maxScreenCol = 24;
    final int maxScreenRow = 24;

    // Use the above parts to create the screen size/width
    int screenWidth = maxScreenCol * tileSize;
    int screenHeight = maxScreenRow * tileSize;


    Thread gameThread;  // This is what you can use
    KeyHandler keyH = new KeyHandler();
    Player player = new Player(this,keyH);

    // DEFAULT PLAYER POSITIONS
    int playerX = 100;
    int playerY = 100;
    int playerSpeed = 4;

    int FPS = 60;

    public GamePanel(){
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);   // Can improve rendering performance
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    // This is automatically called by the gameThread when the program starts
    @Override
    public void run(){

        // Draw interval. FPS is the number you divide by since it's in nanoseconds. The nextDrawTime is simply
        // how long until the next drawtime
        double drawInterval = 1000000000/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        while (gameThread!= null){
            // Getting time values (only really need one but both here for show
            currentTime = System.nanoTime();

            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if(delta >=1) {
                // 1. UPDATE: update system information
                update();
                // 2. REDRAW: draw items so you can see it all
                repaint();
                delta--;

                // to check drawCount
                drawCount++;
            }

            // simply to check the fps
            if (timer >= 1000000000){
                System.out.println("FPS:" + drawCount);
                // reset
                drawCount = 0;
                timer = 0;
            }



        }
    }

    // This is where you should be making all changes to the player/npc behaviour
    public void update(){
        player.update();
    }

    public void paintComponent(Graphics g){     // MAKE SURE NOT TO USE THE paintComponents() AS IT IS FOR CHILD
        super.paintComponent(g);                // COMPONENTS AND NOT JUST THE PANEL ITSELF

        Graphics2D g2 = (Graphics2D)g;

        player.draw(g2);
        g2.dispose();
    }

    public void doNPCLogic(){

    }

}
