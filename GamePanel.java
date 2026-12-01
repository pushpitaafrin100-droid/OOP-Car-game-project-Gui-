import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    PlayerCar player = new PlayerCar();
    EnemyCar enemy = new EnemyCar();
    Score score = new Score();

    Timer timer;
    boolean gameOver = false;

    public GamePanel() {

        setPreferredSize(new Dimension(500, 700));
        setBackground(Color.DARK_GRAY);

        setFocusable(true);
        addKeyListener(this);

        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        // Road
        g.setColor(Color.GRAY);
        g.fillRect(50, 0, 400, 700);

        // Road Border
        g.setColor(Color.WHITE);
        g.fillRect(50, 0, 5, 700);
        g.fillRect(445, 0, 5, 700);

        // Center Line
        g.setColor(Color.YELLOW);

        for (int y = 0; y < 700; y = y + 80) {
            g.fillRect(247, y, 6, 40);
        }

        // Player Car
        player.draw(g);

        // Enemy Car
        enemy.draw(g);

        // Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));

        g.drawString("Score: " + score.getScore(), 15, 35);

        // Game Over
        if (gameOver == true) {

            g.setColor(Color.BLACK);
            g.fillRect(0, 0, 500, 700);

            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 45));

            g.drawString("GAME OVER", 110, 300);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 25));

            g.drawString("Score: " + score.getScore(), 190, 350);

            g.drawString("Press R to Restart", 140, 400);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (gameOver == false) {

            enemy.move(score.getSpeed());

            if (enemy.y > 700) {

                enemy.reset();
                score.increase();
            }

            if (Collision.check(player, enemy) == true) {

                gameOver = true;
                timer.stop();
            }
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        if (gameOver == false) {

            // Left
            if (key == KeyEvent.VK_LEFT) {
                player.moveLeft();
            }

            // Right
            if (key == KeyEvent.VK_RIGHT) {
                player.moveRight();
            }

            // Forward
            if (key == KeyEvent.VK_UP) {
                player.moveUp();
            }

            // Backward
            if (key == KeyEvent.VK_DOWN) {
                player.moveDown();
            }
        }

        // Restart
        if (key == KeyEvent.VK_R && gameOver == true) {
            restartGame();
        }

        repaint();
    }

    public void restartGame() {

        player = new PlayerCar();

        enemy.reset();

        score.reset();

        gameOver = false;

        timer.start();

        requestFocusInWindow();

        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}