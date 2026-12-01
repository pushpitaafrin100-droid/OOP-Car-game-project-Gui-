import java.awt.*;
import java.util.Random;

public class EnemyCar {

    int x;
    int y = -100;

    int width = 50;
    int height = 90;

    Random random = new Random();

    public EnemyCar() {
        reset();
    }

    public void move(int speed) {
        y += speed;
    }

    public void reset() {
        x = random.nextInt(350) + 75;
        y = -100;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void draw(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRoundRect(x, y, width, height, 10, 10);

        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(x + 10, y + 10, 30, 25);
    }
}