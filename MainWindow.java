import javax.swing.*;
import java.awt.*;


public class MainWindow {

    private JFrame window;
    boolean playing = false;

    int rows = 32;
    int cols = 32;

    int[][] matrix = new int[rows][cols];
    int[][] newmatrix = new int[rows][cols];

    public void update() {

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                int alive = 0;

                for (int X = -1; X <= 1; X++) {
                    for (int Y = -1; Y <= 1; X++) {

                        if (Y == 0 && X == 0) {
                            continue;
                        }
                        
                        int searchX = r + X;
                        int searchY = c + Y;

                        if (searchX < 0 || searchX >= rows || searchY < 0 || searchY >= cols) {
                            continue;
                        }
                        if (matrix[searchX][searchY] == 1) {
                            alive++;
                        }

                    } 

                }

                if (matrix[r][c] == 1) {
                    if (alive == 2 || alive == 3) {
                        newmatrix[r][c] = 1;
                    } else {
                        newmatrix[r][c] = 0;
                    }
                } else {
                    if (alive == 3) {
                        newmatrix[r][c] = 1;
                    } else {
                        newmatrix[r][c] = 0;
                    }
                }

            }


        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                matrix[r][c] = newmatrix[r][c];
            }
        }

    }



    public MainWindow() {
        window = new JFrame();

        window.setTitle("Coffee's Game of Life");
        window.setSize(700, 700);
        window.setResizable(false);
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        

        Color piss = Color.YELLOW;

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

        while (playing) {
            update();
        }


        window.add(mainPanel);
    }

    public void show() {
        window.setVisible(true);
    }
}
