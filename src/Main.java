import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Window::new);
    }

    static class Window extends JFrame {
        public Window() {
            setSize(800, 600);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setTitle("Домик");

            var draw = new Draw();
            add(draw);
            setVisible(true);
        }

        private void drawHouse(Graphics2D graphics) {
            graphics.setColor(new Color(135, 206, 235)); // голубое небо
            graphics.fillRect(0, 0, 800, 400);

            graphics.setColor(new Color(34, 139, 34)); // зеленая трава
            graphics.fillRect(0, 400, 800, 200);

            graphics.setColor(Color.YELLOW);
            graphics.fillOval(650, 50, 80, 80);

            graphics.setColor(new Color(139, 69, 19)); // коричневый
            graphics.fillRect(300, 250, 200, 150);

            graphics.setColor(new Color(178, 34, 34)); // темно-красный
            int[] xPoints = {250, 400, 550};
            int[] yPoints = {250, 150, 250};
            graphics.fillPolygon(xPoints, yPoints, 3);

            graphics.setColor(new Color(101, 67, 33)); // темно-коричневый
            graphics.fillRect(370, 320, 60, 80);

            graphics.setColor(Color.YELLOW);
            graphics.fillOval(420, 360, 8, 8);

            graphics.setColor(new Color(135, 206, 250)); // голубой
            graphics.fillRect(320, 270, 50, 50); // левое окно
            graphics.fillRect(430, 270, 50, 50); // правое окно

            graphics.setColor(Color.BLACK);
            graphics.drawRect(320, 270, 50, 50);
            graphics.drawLine(345, 270, 345, 320); // вертикальная
            graphics.drawLine(320, 295, 370, 295); // горизонтальная

            graphics.drawRect(430, 270, 50, 50);
            graphics.drawLine(455, 270, 455, 320); // вертикальная
            graphics.drawLine(430, 295, 480, 295); // горизонтальная

            graphics.setColor(new Color(105, 105, 105)); // серый
            graphics.fillRect(450, 180, 25, 40);

            graphics.setColor(new Color(220, 220, 220)); // светло-серый
            graphics.fillOval(440, 140, 30, 30);
            graphics.fillOval(455, 120, 25, 25);

            graphics.setColor(new Color(101, 67, 33)); // ствол
            graphics.fillRect(100, 280, 30, 120);

            graphics.setColor(new Color(0, 100, 0)); // крона
            graphics.fillOval(60, 230, 110, 90);

            graphics.setColor(Color.WHITE);
            graphics.fillOval(100, 80, 60, 40);
            graphics.fillOval(120, 70, 70, 40);
            graphics.fillOval(140, 80, 60, 40);

            graphics.setColor(Color.BLACK);
            graphics.setFont(new Font("Arial", Font.BOLD, 24));
            graphics.drawString("Мой домик", 350, 450);
        }

        class Draw extends JPanel {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D graphics = (Graphics2D) g;

                graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                drawHouse(graphics);
            }
        }
    }
}