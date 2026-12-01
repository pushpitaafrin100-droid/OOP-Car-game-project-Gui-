import javax.swing.*;

public class GameFrame extends JFrame {

    public GameFrame() {

        GamePanel panel = new GamePanel();

        add(panel);

        setTitle("Java Car Racing Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        panel.requestFocusInWindow();
    }
}