import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class CarGame extends JPanel implements ActionListener, KeyListener {

    int carX = 220;
    int carY = 500;
    int carWidth = 50;
    int carHeight = 90;

    int enemyX;
    int enemyY = -100;
    int enemyWidth = 50;
    int enemyHeight = 90;

    int roadSpeed = 6;
    int score = 0;
    boolean gameOver = false;

    Timer timer;
    Random random = new Random();

    public CarGame() {
        setPreferredSize(new Dimension(500, 700));
        setBackground(Color.DARK_GRAY);

        setFocusable(true);
        addKeyListener(this);

        enemyX = random.nextInt(350) + 75;

        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Road
        g.setColor(Color.GRAY);
        g.fillRect(50, 0, 400, 700);

        // Road borders
        g.setColor(Color.WHITE);
        g.fillRect(50, 0, 5, 700);
        g.fillRect(445, 0, 5, 700);

        // Road center lines
        g.setColor(Color.YELLOW);

        for (int y = 0; y < 700; y += 80) {
            g.fillRect(247, y, 6, 40);
        }

        // Player car
        g.setColor(Color.RED);
        g.fillRoundRect(carX, carY, carWidth, carHeight, 10, 10);

        // Player windows
        g.setColor(Color.CYAN);
        g.fillRect(carX + 10, carY + 10, 30, 25);

        // Player wheels
        g.setColor(Color.BLACK);
        g.fillRect(carX - 5, carY + 15, 8, 25);
        g.fillRect(carX + 47, carY + 15, 8, 25);
        g.fillRect(carX - 5, carY + 55, 8, 25);
        g.fillRect(carX + 47, carY + 55, 8, 25);

        // Enemy car
        g.setColor(Color.BLUE);
        g.fillRoundRect(enemyX, enemyY, enemyWidth, enemyHeight, 10, 10);

        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(enemyX + 10, enemyY + 10, 30, 25);

        // Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 15, 35);

        // Game Over
        if (gameOver) {
            g.setColor(new Color(0, 0, 0, 180));
            g.fillRect(0, 0, 500, 700);

            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("GAME OVER", 115, 300);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 25));
            g.drawString("Score: " + score, 200, 350);
            g.drawString("Press R to Restart", 150, 400);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (!gameOver) {

            enemyY += roadSpeed;

            // Enemy reached bottom
            if (enemyY > 700) {
                enemyY = -100;
                enemyX = random.nextInt(350) + 75;
                score++;

                // Increase difficulty
                if (score % 5 == 0) {
                    roadSpeed++;
                }
            }

            // Collision detection
            Rectangle player = new Rectangle(
                    carX, carY, carWidth, carHeight
            );

            Rectangle enemy = new Rectangle(
                    enemyX, enemyY, enemyWidth, enemyHeight
            );

            if (player.intersects(enemy)) {
                gameOver = true;
                timer.stop();
            }
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        if (!gameOver) {

            // Left
            if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_A) {
                carX -= 15;
            }

            // Right
            if (key == KeyEvent.VK_RIGHT || key == KeyEvent.VK_D) {
                carX += 15;
            }

            // Keep car inside road
            if (carX < 60) {
                carX = 60;
            }

            if (carX > 390) {
                carX = 390;
            }
        }

        // Restart
        if (key == KeyEvent.VK_R && gameOver) {
            restartGame();
        }
    }

    void restartGame() {
        carX = 220;
        enemyY = -100;
        enemyX = random.nextInt(350) + 75;
        score = 0;
        roadSpeed = 6;
        gameOver = false;

        timer.start();
        requestFocusInWindow();
        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {

        JFrame frame = new JFrame("Java Car Racing Game");

        CarGame game = new CarGame();

        frame.add(game);
        frame.pack();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);

        game.requestFocusInWindow();
    }
}