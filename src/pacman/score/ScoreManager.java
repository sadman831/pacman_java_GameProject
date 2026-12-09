package pacman.score;

public class ScoreManager {

    private int score = 0;
    private int lives = 3;
    private int highScore = 0;

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public int getHighScore() {
        return highScore;
    }

    public void addSmallDot() {
        score += 10;

        if (score > highScore) {
            highScore = score;
        }
    }

    public void addPowerDot() {
        score += 50;

        if (score > highScore) {
            highScore = score;
        }
    }

    public void loseLife() {
        lives--;
    }

    public void reset() {
        score = 0;
        lives = 3;
    }
}
