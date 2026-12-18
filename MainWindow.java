import javax.swing.*;
import java.awt.*;

public class MainWindow {

    private JFrame window;

    public MainWindow() {
        window = new JFrame();

        window.setTitle("Coffee's Game of Life");
        window.setSize(500, 500);
        window.setResizable(false);
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        

        JPanel mainPanel = new JPanel();
        JPanel heading = new JPanel();
        JPanel game = new JPanel();

        heading.setLayout(new GridBagLayout());
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        
        
        JLabel header = new JLabel("Coffee's Game of Life");
        header.setForeground(Color.YELLOW);


        window.getContentPane().setBackground(Color.BLACK);
        mainPanel.setOpaque(false);
        heading.setOpaque(false);
        game.setOpaque(false);


        heading.add(header);
        mainPanel.add(heading);
        mainPanel.add(game);

        window.add(mainPanel);

    }

    public void show() {
        window.setVisible(true);
    }
}
