import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Character extends JPanel{
    private int posX = 50;
    private int posY = 50;
    private final int size = 30;
    private final int speed = 10;

    Character(){
        setPreferredSize(new Dimension(400,400));
        setBackground(Color.CYAN);
        keyBindings();
    }


    @Override
    protected void  paintComponent(Graphics g){
        super.paintComponent(g);
        g.setColor(Color.BLUE);
        g.fillRect(posX, posY, size, size);
    }

    private void keyBindings(){
        InputMap iMap = getInputMap(WHEN_IN_FOCUSED_WINDOW);
        ActionMap aMap = getActionMap();

        bindKey(iMap, aMap, "UP", 0, -speed);
        bindKey(iMap, aMap, "Down", 0, speed);
        bindKey(iMap, aMap, "Left", -speed, 0);
        bindKey(iMap, aMap, "Right", speed, 0);
    }

    private void bindKey(InputMap iMap, ActionMap aMap, String key, int dx, int dy){
        iMap.put(KeyStroke.getKeyStroke(key),key);
        aMap.put(key, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                posX += dx;
                posY += dy;
                repaint();
            }
        });
    }
}

