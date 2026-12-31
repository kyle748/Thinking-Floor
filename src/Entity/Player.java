package Entity;

import Main.GamePanel;
import Main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.Buffer;

public class Player extends Entity{

    GamePanel gp;
    KeyHandler keyH;

    public Player(GamePanel gp, KeyHandler keyH){
        this.gp = gp;
        this.keyH = keyH;

        setDefaultValues();
        getPlayerImage();
    }

    public void setDefaultValues(){
        x = 100;
        y = 100;
        speed = 4;
        direction = "down";
    }

    public void getPlayerImage(){
        try{
            up1 = ImageIO.read(getClass().getResourceAsStream("/Walking Animations/boy_up_1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/Walking Animations/boy_up_2.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/Walking Animations/boy_down_1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/Walking Animations/boy_down_2.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/Walking Animations/boy_left_1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/Walking Animations/boy_left_2.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/Walking Animations/boy_right_1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/Walking Animations/boy_right_2.png"));
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }

    public void update(){
        // Stops it from animating him walking in place
        if(keyH.upPressed || keyH.leftPressed || keyH.downPressed || keyH.rightPressed) {
            if (keyH.upPressed) {
                direction = "up";
                y -= speed;
            } else if (keyH.leftPressed) {
                direction = "left";
                x -= speed;
            } else if (keyH.downPressed) {
                direction = "down";
                y += speed;
            } else if (keyH.rightPressed) {
                direction = "right";
                x += speed;
            }

            // THIS PART IS WHAT CALCULATES WHEN TO DO THE IMAGE CHANGES
            spriteCounter++;
            if (spriteCounter > 12){
                if (spriteNum == 1){
                    spriteNum = 2;
                }
                else if (spriteNum == 2){
                    spriteNum = 1;
                }
                spriteCounter = 0;
            }
        }

    }

    public void draw(Graphics2D g2){
        // g2.setColor(Color.white);
        // g2.fillRect(x,y,gp.tileSize,gp.tileSize);

        BufferedImage image = null;

        // WHICH IMAGE TO USE GIVEN...
        switch (direction){
            case "up":
                if (spriteNum == 1){
                    image = up1;
                    break;
                }
                if (spriteNum == 2){
                    image = up2;
                    break;
                }

            case "down":
                if (spriteNum == 1){
                    image = down1;
                    break;
                }
                if (spriteNum == 2){
                    image = down2;
                    break;
                }


            case "left":
                if (spriteNum == 1){
                    image = left1;
                    break;
                }
                if (spriteNum == 2){
                    image = left2;
                    break;
                }


            case "right":
                if (spriteNum == 1){
                    image = right1;
                    break;
                }
                if (spriteNum == 2){
                    image = right2;
                    break;
                }

        }
        g2.drawImage(image, x, y, gp.tileSize, gp.tileSize, null);
    }
}
