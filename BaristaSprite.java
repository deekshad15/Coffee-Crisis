import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;

/**
 * BaristaSprite class
 * A recognizable top-down barista character drawn procedurally with Graphics2D.
 * The character has brown hair, skin-toned face, a green apron over a shirt,
 * and holds a coffee cup. It gently bobs up and down to read as "alive".
 *
 * @author Purdue CS
 * @version December 8, 2026
 */
class BaristaSprite implements Sprite {

    // Character position (top-left of the sprite box)
    private double x;
    private double y;

    // The sprite is designed on a 32px box and scaled up for visibility
    private final int size;

    // Animation phase counter for the bobbing idle motion
    private int animationStep = 0;

    // Color palette for the barista
    private static final Color SKIN = Color.decode("#f1c27d");
    private static final Color HAIR = Color.decode("#5a3825");
    private static final Color SHIRT = Color.decode("#d7d2c4");
    private static final Color APRON = Color.decode("#2e7d4f");
    private static final Color PANTS = Color.decode("#34495e");
    private static final Color CUP = Color.decode("#ffffff");
    private static final Color COFFEE = Color.decode("#6f4e37");
    private static final Color OUTLINE = Color.decode("#2b2b2b");

    /*
     * BaristaSprite constructor
     * Sets the starting position and the on-screen size of the character.
     */
    public BaristaSprite(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    /*
     * Overrides the interface draw method.
     * Renders the barista facing the viewer (top-down) with an idle bob.
     */
    @Override
    public void draw(Graphics2D g, double xx, double yy, int frameW, int frameH) {
        this.x = xx;
        this.y = yy;

        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Gentle vertical bob for the idle animation
        int bob = (int) (Math.sin(animationStep / 6.0) * (size / 20.0));
        int px = (int) x;
        int py = (int) y + bob;

        // Use a unit box based on size for proportional placement
        double s = size;

        drawBody(g, px, py, s);
        drawHead(g, px, py, s);
        drawApron(g, px, py, s);
        drawCoffeeCup(g, px, py, s);

        animationStep++;
    }

    // Draws legs and torso/shirt beneath the head.
    private void drawBody(Graphics2D g, int px, int py, double s) {
        // Legs / pants
        g.setColor(PANTS);
        g.fillRect((int) (px + s * 0.34), (int) (py + s * 0.70),
                (int) (s * 0.12), (int) (s * 0.28));
        g.fillRect((int) (px + s * 0.54), (int) (py + s * 0.70),
                (int) (s * 0.12), (int) (s * 0.28));

        // Torso / shirt
        g.setColor(SHIRT);
        roundRect(g, px + s * 0.28, py + s * 0.40, s * 0.44, s * 0.34, s * 0.08);

        // Arms
        g.setColor(SHIRT);
        roundRect(g, px + s * 0.18, py + s * 0.44, s * 0.12, s * 0.28, s * 0.06);
        roundRect(g, px + s * 0.70, py + s * 0.44, s * 0.12, s * 0.28, s * 0.06);
        // Hands
        g.setColor(SKIN);
        circle(g, px + s * 0.24, py + s * 0.72, s * 0.10);
        circle(g, px + s * 0.76, py + s * 0.72, s * 0.10);
    }

    // Draws the head with hair and a face.
    private void drawHead(Graphics2D g, int px, int py, double s) {
        double cx = px + s * 0.5;
        double cy = py + s * 0.26;
        double r = s * 0.22;

        // Hair (back layer, slightly larger)
        g.setColor(HAIR);
        circle(g, cx, cy, r * 1.05);

        // Face
        g.setColor(SKIN);
        circle(g, cx, cy + r * 0.10, r * 0.85);

        // Hair fringe on top
        g.setColor(HAIR);
        g.fillArc((int) (cx - r), (int) (cy - r * 1.05), (int) (r * 2), (int) (r * 2),
                20, 140);

        // Eyes
        g.setColor(OUTLINE);
        circle(g, cx - r * 0.32, cy + r * 0.05, r * 0.12);
        circle(g, cx + r * 0.32, cy + r * 0.05, r * 0.12);

        // Smile
        g.setColor(OUTLINE);
        g.drawArc((int) (cx - r * 0.35), (int) (cy + r * 0.15),
                (int) (r * 0.7), (int) (r * 0.5), 200, 140);
    }

    // Draws the barista apron over the torso.
    private void drawApron(Graphics2D g, int px, int py, double s) {
        g.setColor(APRON);
        roundRect(g, px + s * 0.34, py + s * 0.46, s * 0.32, s * 0.30, s * 0.05);
        // Apron neck strap
        g.setColor(APRON);
        g.fillRect((int) (px + s * 0.44), (int) (py + s * 0.40),
                (int) (s * 0.12), (int) (s * 0.08));
    }

    // Draws a coffee cup held to one side of the character.
    private void drawCoffeeCup(Graphics2D g, int px, int py, double s) {
        double cx = px + s * 0.82;
        double cy = py + s * 0.58;
        double w = s * 0.16;
        double h = s * 0.18;

        // Cup body
        g.setColor(CUP);
        roundRect(g, cx, cy, w, h, s * 0.03);
        g.setColor(OUTLINE);
        g.setStroke(new BasicStroke(Math.max(1f, (float) (s * 0.015))));
        g.draw(new Rectangle2D.Double(cx, cy, w, h));

        // Coffee surface
        g.setColor(COFFEE);
        g.fill(new Ellipse2D.Double(cx + w * 0.12, cy + h * 0.05,
                w * 0.76, h * 0.28));

        // Steam wisps
        g.setColor(new Color(255, 255, 255, 160));
        g.setStroke(new BasicStroke(Math.max(1f, (float) (s * 0.02))));
        for (int i = 0; i < 2; i++) {
            double sx = cx + w * (0.35 + i * 0.3);
            double top = cy - h * 0.15;
            g.drawArc((int) (sx - s * 0.03), (int) (top - s * 0.06),
                    (int) (s * 0.06), (int) (s * 0.06), 90, 180);
        }
    }

    // Helper: fill a rounded rectangle from doubles.
    private void roundRect(Graphics2D g, double x, double y, double w, double h,
                           double arc) {
        g.fill(new RoundRectangle2D.Double(x, y, w, h, arc, arc));
    }

    // Helper: fill a circle centered at (cx, cy) with radius r.
    private void circle(Graphics2D g, double cx, double cy, double r) {
        g.fill(new Ellipse2D.Double(cx - r, cy - r, r * 2, r * 2));
    }

    @Override
    public double getX() {
        return this.x;
    }

    @Override
    public double getY() {
        return this.y;
    }
}
