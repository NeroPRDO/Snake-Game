package ds131.pedro.snakegame;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.LinkedList;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel implements ActionListener {

    private static final int TILE_SIZE = 25;
    private static final int COLUMNS = 24;
    private static final int ROWS = 24;
    private static final int HUD_HEIGHT = 50;
    private static final int WIDTH = COLUMNS * TILE_SIZE;
    private static final int HEIGHT = ROWS * TILE_SIZE + HUD_HEIGHT;
    private static final int INITIAL_DELAY_MS = 120;

    private final LinkedList<Point> snake;
    private final Random random;
    private final Timer timer;

    private Point apple;
    private Direction currentDirection;
    private Direction nextDirection;
    private boolean running;
    private boolean gameOver;
    private int score;
    private int applesEaten;

    public GamePanel() {
        this.snake = new LinkedList<>();
        this.random = new Random();
        this.timer = new Timer(INITIAL_DELAY_MS, this);

        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(18, 18, 18));
        setFocusable(true);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPressed(e);
            }
        });

        startGame();
    }

    private void startGame() {
        snake.clear();

        int startX = COLUMNS / 2;
        int startY = ROWS / 2;

        snake.add(new Point(startX, startY));
        snake.add(new Point(startX - 1, startY));
        snake.add(new Point(startX - 2, startY));

        currentDirection = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
        running = true;
        gameOver = false;
        score = 0;
        applesEaten = 0;

        spawnApple();
        timer.setDelay(INITIAL_DELAY_MS);
        timer.start();

        requestFocusInWindow();
        repaint();
    }

    private void handleKeyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();

        if (keyCode == KeyEvent.VK_R) {
            startGame();
            return;
        }

        if (gameOver) {
            return;
        }

        Direction requestedDirection = switch (keyCode) {
            case KeyEvent.VK_UP -> Direction.UP;
            case KeyEvent.VK_DOWN -> Direction.DOWN;
            case KeyEvent.VK_LEFT -> Direction.LEFT;
            case KeyEvent.VK_RIGHT -> Direction.RIGHT;
            default -> null;
        };

        if (requestedDirection != null && !requestedDirection.isOpposite(currentDirection)) {
            nextDirection = requestedDirection;
        }
    }

    private void spawnApple() {
        Point newApple;
        do {
            int x = random.nextInt(COLUMNS);
            int y = random.nextInt(ROWS);
            newApple = new Point(x, y);
        } while (snakeContains(newApple));

        apple = newApple;
    }

    private boolean snakeContains(Point point) {
        for (Point segment : snake) {
            if (segment.equals(point)) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawHud(g);
        drawBoard(g);
        drawSnake(g);
        drawApple(g);

        if (gameOver) {
            drawCenteredMessage(g, "Fim de jogo", "Pressione R para reiniciar");
        }
    }

    private void drawHud(Graphics g) {
        g.setColor(new Color(28, 28, 28));
        g.fillRect(0, 0, WIDTH, HUD_HEIGHT);

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 20));
        g.drawString("Snake Game", 15, 30);

        g.setFont(new Font("SansSerif", Font.PLAIN, 16));
        g.drawString("Pontos: " + score, 200, 30);
        g.drawString("Maçãs: " + applesEaten, 320, 30);
        g.drawString("R = Reiniciar", 450, 30);
    }

    private void drawBoard(Graphics g) {
        Color tileColorA = new Color(37, 96, 42);
        Color tileColorB = new Color(47, 122, 54);

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLUMNS; col++) {
                boolean evenTile = (row + col) % 2 == 0;
                g.setColor(evenTile ? tileColorA : tileColorB);
                g.fillRect(col * TILE_SIZE, row * TILE_SIZE + HUD_HEIGHT, TILE_SIZE, TILE_SIZE);
            }
        }
    }

    private void drawSnake(Graphics g) {
        for (int i = snake.size() - 1; i >= 0; i--) {
            Point segment = snake.get(i);

            if (i == 0) {
                g.setColor(new Color(20, 48, 20));
            } else {
                g.setColor(new Color(89, 195, 87));
            }

            int x = segment.x * TILE_SIZE;
            int y = segment.y * TILE_SIZE + HUD_HEIGHT;
            g.fillRoundRect(x + 2, y + 2, TILE_SIZE - 4, TILE_SIZE - 4, 10, 10);
        }
    }

    private void drawApple(Graphics g) {
        if (apple == null) {
            return;
        }

        int x = apple.x * TILE_SIZE;
        int y = apple.y * TILE_SIZE + HUD_HEIGHT;

        g.setColor(new Color(210, 25, 25));
        g.fillOval(x + 4, y + 4, TILE_SIZE - 8, TILE_SIZE - 8);

        g.setColor(new Color(70, 140, 40));
        g.fillRect(x + TILE_SIZE / 2 - 1, y + 2, 3, 7);
    }

    private void drawCenteredMessage(Graphics g, String line1, String line2) {
        g.setColor(new Color(0, 0, 0, 170));
        g.fillRoundRect(90, 230, WIDTH - 180, 120, 20, 20);

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 28));
        FontMetrics titleMetrics = g.getFontMetrics();
        int titleX = (WIDTH - titleMetrics.stringWidth(line1)) / 2;
        g.drawString(line1, titleX, 275);

        g.setFont(new Font("SansSerif", Font.PLAIN, 18));
        FontMetrics subtitleMetrics = g.getFontMetrics();
        int subtitleX = (WIDTH - subtitleMetrics.stringWidth(line2)) / 2;
        g.drawString(line2, subtitleX, 310);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkCollisions();
        }
        repaint();
    }

    private void move() {
        currentDirection = nextDirection;

        Point currentHead = snake.getFirst();
        Point newHead = new Point(currentHead);

        switch (currentDirection) {
            case UP -> newHead.y--;
            case DOWN -> newHead.y++;
            case LEFT -> newHead.x--;
            case RIGHT -> newHead.x++;
        }

        snake.addFirst(newHead);

        if (newHead.equals(apple)) {
            applesEaten++;
            score += 10;
            adjustSpeed();
            spawnApple();
        } else {
            snake.removeLast();
        }
    }

    private void adjustSpeed() {
        int newDelay = Math.max(60, INITIAL_DELAY_MS - (applesEaten * 2));
        timer.setDelay(newDelay);
    }

    private void checkCollisions() {
        Point head = snake.getFirst();

        if (head.x < 0 || head.x >= COLUMNS || head.y < 0 || head.y >= ROWS) {
            finishGame();
            return;
        }

        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                finishGame();
                return;
            }
        }
    }

    private void finishGame() {
        running = false;
        gameOver = true;
        timer.stop();
        Toolkit.getDefaultToolkit().beep();
    }
}
