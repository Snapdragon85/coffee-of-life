import javax.swing.JFrame;

public class MainWindow {

    private JFrame window;

    public MainWindow() {
        window = new JFrame();

        window.setTitle("Coffee's Game of Life");
        window.setSize(500, 500);
        window.setResizable(false);
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    }

    public void show() {
        window.setVisible(true);
    }
}
