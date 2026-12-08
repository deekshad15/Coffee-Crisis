import java.awt.*;

/**
 * CafeEnvironment class
 * Renders a top-down, grid-based cafe floor for Coffee Crisis.
 * The environment is drawn procedurally (no image files required) on a fixed
 * tile grid: a tiled floor, perimeter walls, tables with chairs, a service
 * counter, and an espresso machine bar.
 *
 * @author Purdue CS
 * @version December 8, 2026
 */
class CafeEnvironment implements Sprite {

    // Size of each grid tile in pixels
    private static final int TILE = 40;

    // Grid dimensions (columns x rows) the cafe is laid out on
    private static final int COLS = 20;
    private static final int ROWS = 15;

    // Color palette for the cafe
    private static final Color FLOOR_A = Color.decode("#e9d8b6");
    private static final Color FLOOR_B = Color.decode("#dcc79c");
    private static final Color WALL = Color.decode("#6b4f3a");
    private static final Color WALL_TOP = Color.decode("#8a6a4f");
    private static final Color TABLE = Color.decode("#9c6b3f");
    private static final Color TABLE_EDGE = Color.decode("#7a4f2b");
    private static final Color CHAIR = Color.decode("#4a7c8c");
    private static final Color COUNTER = Color.decode("#3a3a3a");
    private static final Color COUNTER_TOP = Color.decode("#565656");
    private static final Color MACHINE = Color.decode("#c0c0c0");
    private static final Color MACHINE_DARK = Color.decode("#8c8c8c");

    // Fixed origin (top-left of the grid) within the panel
    private final int originX;
    private final int originY;

    /*
     * CafeEnvironment constructor
     * Places the grid origin near the top-left with a small margin.
     */
    public CafeEnvironment(int x, int y) {
        this.originX = x;
        this.originY = y;
    }

    /*
     * Draws the full cafe scene. The environment is static, so it only uses
     * the Graphics context and does not move.
     */
    @Override
    public void draw(Graphics2D g, double x, double y, int frameW, int frameH) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        drawFloor(g);
        drawWalls(g);
        drawTablesAndChairs(g);
        drawCounter(g);
        drawEspressoBar(g);
    }

    // Draws the checkered tile floor across the whole grid.
    private void drawFloor(Graphics2D g) {
        for (int c = 0; c < COLS; c++) {
            for (int r = 0; r < ROWS; r++) {
                g.setColor((c + r) % 2 == 0 ? FLOOR_A : FLOOR_B);
                g.fillRect(originX + c * TILE, originY + r * TILE, TILE, TILE);
            }
        }
    }

    // Draws a border of wall tiles around the perimeter of the grid.
    private void drawWalls(Graphics2D g) {
        for (int c = 0; c < COLS; c++) {
            drawWallTile(g, c, 0);
            drawWallTile(g, c, ROWS - 1);
        }
        for (int r = 0; r < ROWS; r++) {
            drawWallTile(g, 0, r);
            drawWallTile(g, COLS - 1, r);
        }
    }

    // Draws a single wall tile with a slightly lighter cap on top.
    private void drawWallTile(Graphics2D g, int c, int r) {
        int px = originX + c * TILE;
        int py = originY + r * TILE;
        g.setColor(WALL);
        g.fillRect(px, py, TILE, TILE);
        g.setColor(WALL_TOP);
        g.fillRect(px, py, TILE, TILE / 4);
    }

    // Draws a few round tables, each ringed with chairs, in the seating area.
    private void drawTablesAndChairs(Graphics2D g) {
        // Table centers expressed in tile coordinates
        int[][] tables = {{5, 6}, {10, 6}, {5, 11}, {10, 11}};
        for (int[] t : tables) {
            drawTable(g, t[0], t[1]);
        }
    }

    // Draws one circular table and four surrounding chairs.
    private void drawTable(Graphics2D g, int c, int r) {
        int cx = originX + c * TILE + TILE / 2;
        int cy = originY + r * TILE + TILE / 2;
        int diameter = (int) (TILE * 1.6);

        // Chairs first so the table sits on top of them
        g.setColor(CHAIR);
        int chair = TILE / 2;
        g.fillRoundRect(cx - chair / 2, cy - diameter / 2 - chair, chair, chair, 6, 6);
        g.fillRoundRect(cx - chair / 2, cy + diameter / 2, chair, chair, 6, 6);
        g.fillRoundRect(cx - diameter / 2 - chair, cy - chair / 2, chair, chair, 6, 6);
        g.fillRoundRect(cx + diameter / 2, cy - chair / 2, chair, chair, 6, 6);

        // Table top
        g.setColor(TABLE_EDGE);
        g.fillOval(cx - diameter / 2 - 2, cy - diameter / 2 - 2, diameter + 4, diameter + 4);
        g.setColor(TABLE);
        g.fillOval(cx - diameter / 2, cy - diameter / 2, diameter, diameter);
    }

    // Draws the service counter along the upper-right of the room.
    private void drawCounter(Graphics2D g) {
        int cStart = 13;
        int rStart = 3;
        int cEnd = 18;
        int rEnd = 5;
        for (int c = cStart; c <= cEnd; c++) {
            for (int r = rStart; r <= rEnd; r++) {
                int px = originX + c * TILE;
                int py = originY + r * TILE;
                g.setColor(COUNTER);
                g.fillRect(px, py, TILE, TILE);
                g.setColor(COUNTER_TOP);
                g.fillRect(px, py, TILE, TILE / 2);
            }
        }
    }

    // Draws a stylized espresso machine on the counter.
    private void drawEspressoBar(Graphics2D g) {
        int px = originX + 14 * TILE;
        int py = originY + 3 * TILE;
        int w = TILE * 2;
        int h = (int) (TILE * 0.9);

        g.setColor(MACHINE_DARK);
        g.fillRoundRect(px, py, w, h, 8, 8);
        g.setColor(MACHINE);
        g.fillRoundRect(px + 4, py + 4, w - 8, h - 8, 6, 6);

        // Group heads (little portafilter nubs)
        g.setColor(MACHINE_DARK);
        for (int i = 0; i < 3; i++) {
            int gx = px + 12 + i * ((w - 24) / 2);
            g.fillRect(gx, py + h - 10, 8, 8);
        }

        // Steam wand accent
        g.setColor(new Color(0x88, 0x88, 0x88));
        g.fillRect(px + w - 14, py + 6, 4, h / 2);
    }

    // The environment is static; keep fixed coordinates for the interface.
    @Override
    public double getX() {
        return originX;
    }

    @Override
    public double getY() {
        return originY;
    }
}
