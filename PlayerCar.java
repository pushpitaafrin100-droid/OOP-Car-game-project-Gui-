import java.awt.*;

public class PlayerCar {

    int x = 220;
    int y = 500;

    int width = 50;
    int height = 90;

    public void moveLeft() {
        x = x - 15;

        if (x < 60) {
            x = 60;
        }
    }

    public void moveRight() {
        x = x + 15;

        if (x > 390) {
            x = 390;
        }
    }

    public void moveUp() {
        y = y - 15;

        if (y < 50) {
            y = 50;
        }
    }

    public void moveDown() {
        y = y + 15;

        if (y > 600) {
            y = 600;
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void draw(Graphics g) {

        g.setColor(Color.RED);
        g.fillRoundRect(x, y, width, height, 10, 10);

        g.setColor(Color.CYAN);
        g.fillRect(x + 10, y + 10, 30, 25);

        g.setColor(Color.BLACK);

        g.fillRect(x - 5, y + 15, 8, 25);
        g.fillRect(x + 47, y + 15, 8, 25);

        g.fillRect(x - 5, y + 55, 8, 25);
        g.fillRect(x + 47, y + 55, 8, 25);
    }
}