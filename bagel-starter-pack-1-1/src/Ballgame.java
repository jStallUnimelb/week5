import bagel.*;

class Point {
  public double x, y;

  public Point(double x, double y) {
    this.x = x;
    this.y = y;
  }
}

/**
 * An example Bagel game.
 *
 * @author Eleanor McMurtry
 */
public class Ballgame extends AbstractGame {
  private Image player;
  private Image ball;
  private Point playerPos = new Point(200, 350);
  private Point ballPos = new Point(650, 180);
  private int score;

  private final int STEP_SIZE = 1;
  private final double BALL_SPEED = 0.5;
  private final double CLOSE_THRESH = 20;
  private final double JUMP_DIST = 30;

  private Point ballSpeed = new Point(BALL_SPEED, BALL_SPEED);

  public Ballgame() {
    super(800, 600, "Hello World");
    player = new Image("res/player.png");
    ball = new Image("res/ball.png");
  }

  /** The entry point for the program. */
  public static void main(String[] args) {
    Ballgame game = new Ballgame();
    game.run();
  }

  public Integer getDist(Point p1, Point p2) {
    return (int) Math.sqrt(Math.pow(p1.x - p2.x, 2) + Math.pow(p1.y - p2.y, 2));
  }

  public void randomiseBallSpeed() {
    if (Math.random() > .5) {
      ballSpeed.y = -ballSpeed.y;
    }
    if (Math.random() > .5) {
      ballSpeed.x = -ballSpeed.x;
    }
  }

  public Point getUnitVector(Point src, Point dest) {
    double unitx =
        (dest.x - src.x) / Math.sqrt(Math.pow(src.x - dest.x, 2) + Math.pow(src.y - dest.y, 2));
    double unity =
        (dest.y - src.y) / Math.sqrt(Math.pow(src.x - dest.x, 2) + Math.pow(src.y - dest.y, 2));
    return new Point(unitx, unity);
  }

  public void jump() {
    if (getDist(playerPos, ballPos) < JUMP_DIST) {
      playerPos.x = ballPos.x;
      playerPos.y = ballPos.y;
      playerPos.y = ballPos.y;
    } else {
      playerPos.x += JUMP_DIST * getUnitVector(playerPos, ballPos).x;
      playerPos.y += JUMP_DIST * getUnitVector(playerPos, ballPos).y;
    }
  }

  public void randomiseBallPosition() {
    ballPos.y = Math.random() * Window.getHeight();
    ballPos.x = Math.random() * Window.getWidth();
  }

  /**
   * Performs a state update. This simple example shows an image that can be controlled with the
   * arrow keys, and allows the game to exit when the escape key is pressed.
   */
  @Override
  public void update(Input input) {
    double speed = 0.5;

    if (input.isDown(Keys.LEFT)) {
      playerPos.x -= STEP_SIZE;
    }
    if (input.isDown(Keys.RIGHT)) {
      playerPos.x += STEP_SIZE;
    }
    if (input.isDown(Keys.UP)) {
      playerPos.y -= STEP_SIZE;
    }
    if (input.isDown(Keys.DOWN)) {
      playerPos.y += STEP_SIZE;
    }

    if (input.wasPressed(Keys.ENTER)) {
      jump();
    }
    if (input.wasPressed(Keys.ESCAPE)) {
      Window.close();
    }

    player.draw(playerPos.x, playerPos.y);

    ballPos.x += ballSpeed.x;
    ballPos.y += ballSpeed.y;

    if (ballPos.x < 0) {
      ballSpeed.x = BALL_SPEED;
    }
    if (ballPos.x > Window.getWidth()) {
      ballSpeed.x = -BALL_SPEED;
    }
    if (ballPos.y > Window.getHeight()) {
      ballSpeed.y = -BALL_SPEED;
    }
    if (ballPos.y < 0) {
      ballSpeed.y = BALL_SPEED;
    }
    Font font = new Font("res/conformable.otf", 24);
    String strScore = String.format("Score: %d", score);
    font.drawString(strScore, 32, 32);
    ball.draw(ballPos.x, ballPos.y);
    if (getDist(playerPos, ballPos) <= 20) {
      score++;
      randomiseBallPosition();
      randomiseBallSpeed();
    }
  }
}
