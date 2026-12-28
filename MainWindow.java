import javax.swing.*;
import java.awt.*;

public class MainWindow {

    private JFrame window;
    boolean playing = false;



    public MainWindow() {
        window = new JFrame();

        window.setTitle("Coffee's Game of Life");
        window.setSize(700, 700);
        window.setResizable(false);
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        int rows = 32;
        int cols = 32;
        

        Color piss = Color.YELLOW;

        int[][] matrix = new int[rows][cols];
        int[][] newmatrix = new int[rows][cols];

        matrix[0][1] = 1;
        matrix[1][2] = 1;
        matrix[2][0] = 1;
        matrix[2][1] = 1;
        matrix[2][2] = 1;
       
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(rows, cols));

        JButton[][] cells = new JButton[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                String uniqueName = r + "_" + c;

                JButton btn = new JButton();
                
                if (matrix[r][c] == 1) {
                    btn.setBackground(piss);
                }
                btn.setFocusPainted(false);

                btn.setName(uniqueName);

                cells[r][c] = btn;

                btn.getInputMap().put(KeyStroke.getKeyStroke("SPACE"), "none");
                
                btn.addActionListener(e -> {
                    JButton src = (JButton) e.getSource();
                    String[] coords = src.getName().split("_");
                    if (matrix[Integer.parseInt(coords[0])][Integer.parseInt(coords[1])] == 1) {
                        cells[Integer.parseInt(coords[0])][Integer.parseInt(coords[1])].setBackground(null);
                        matrix[Integer.parseInt(coords[0])][Integer.parseInt(coords[1])] = 0;
                    } else if (matrix[Integer.parseInt(coords[0])][Integer.parseInt(coords[1])] == 0){
                        cells[Integer.parseInt(coords[0])][Integer.parseInt(coords[1])].setBackground(piss);
                        matrix[Integer.parseInt(coords[0])][Integer.parseInt(coords[1])] = 1;
                    }
                });

                cells[r][c] = btn;
                mainPanel.add(btn);
            }
        }

        mainPanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("SPACE"), "spacePressed");

        mainPanel.getActionMap().put("spacePressed", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                if (playing) {
                    playing = false;
                    System.out.println("Playing: " + playing);

                
                }else if (!playing) {
                    playing = true;
                    System.out.println("Playing: " + playing);

                }
            }
        });


        window.add(mainPanel);
    }

    public void show() {
        window.setVisible(true);
    }
}
