public class Score {

    int score = 0;
    int speed = 6;

    public void increase() {
        score++;

        if (score % 5 == 0) {
            speed++;
        }
    }

    public void reset() {
        score = 0;
        speed = 6;
    }

    public int getScore() {
        return score;
    }

    public int getSpeed() {
        return speed;
    }
}