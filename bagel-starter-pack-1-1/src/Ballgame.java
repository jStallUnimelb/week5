import bagel.*;
import java.awt.Point;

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

  private final int STEP_SIZE = 1;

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

    if (input.wasPressed(Keys.ESCAPE)) {
      Window.close();
    }

    player.draw(playerPos.x, playerPos.y);

    ball.draw(ballPos.x, ballPos.y);
    if (getDist(playerPos, ballPos) <= 20) {
      Font font = new Font("res/conformable.otf", 24);
      font.drawString("Hello", 32, 32);
    }
  }
}
