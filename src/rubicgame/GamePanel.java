/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rubicgame;

/**
 *
 * @author alshamiri
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;

public class GamePanel extends JPanel implements ActionListener {
    static final int SCREEN_WIDTH = 600;
    static final int SCREEN_HEIGHT = 500;
    private JPanel[][] grid = new JPanel[5][5];
    private HashMap<Tuple,JButton> controlers = new HashMap<>();
    private HashMap<Tuple,Integer> hours = new HashMap<>();
    private final JLabel counter = new JLabel("0");

//    int[][] hours = new int[3][3];

    public GamePanel() {
        setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        setLayout(new GridLayout(5, 5, 5, 5));
        setBackground(Color.BLACK);

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                JPanel cell = new JPanel(new BorderLayout());
                cell.setBackground(Color.BLACK);

                if (i % 2 == 0 && j % 2 == 0) {
                    // Clock positions
                    var c = new ClockPanel();
                    cell.add(c, BorderLayout.CENTER);
                    hours.put(new Tuple(i,j),c.hour);
                } else if (i % 2 == 1 && j % 2 == 1) {
                    // Button positions
                    JButton btn = new JButton("●");
                    btn.setFont(new Font("Arial", Font.BOLD, 24));
                    btn.setBackground(Color.DARK_GRAY);
                    btn.setForeground(Color.CYAN);
                    btn.setFocusPainted(false);
                    btn.setBorderPainted(false);
                    btn.addActionListener(this);
                    cell.add(btn);
                    controlers.put(new Tuple(i,j),btn);
                }
                add(cell);
                grid[i][j] = cell;
            }
        }
    }

    private void rotate(int i, int j) {
        var cell = hours.get(new Tuple(i,j));
        hours.put(new Tuple(i,j), (cell % 12)+1);
//        hours[i][j] = (hours[i][j] % 12) + 1;
    }

    private void rotateNeighbors(int i, int j) {
//        rotate(i, j);
//        if (i + 1 < GRID_SIZE) rotate(i + 1, j);
//        if (i - 1 >= 0) rotate(i - 1, j);
//        if (j + 1 < GRID_SIZE) rotate(i, j + 1);
//        if (j - 1 >= 0) rotate(i, j - 1);
          rotate(i + 1, j-1);
          rotate(i + 1, j+1);
          rotate(i - 1, j-1);
          rotate(i - 1, j+1);
    }

    private void updateBoard() {
        for (int i = 0; i < grid.length; i++){
            for (int j = 0; j < grid.length; j++){
                if (i % 2 == 0 && j % 2 == 0) {
                    // Clock positions
                    JPanel cell = grid[i][j];
                    Component comp = cell.getComponent(0); // The clock panel inside
                    if (comp instanceof ClockPanel clock) {
                        int hour = hours.get(new Tuple(i, j));
                        hours.put(new Tuple(i,j),hour);
                        clock.setHour(hour);
                        
                    }
                }
            }
        }           
    }
    private boolean isSolved() {
        for (int i = 0; i < grid.length; i++){
            for (int j = 0; j < grid.length; j++){
                if (i % 2 == 0 && j % 2 == 0) {
                    // Clock positions
                    int hour = hours.get(new Tuple(i,j));
                    if(hour != 12) return false;
                }
            }
        }
        return true;
    }
    
    private void applyController(int i,int j) {
//        JButton target = controlers.get(new Tuple(i,j));
        rotateNeighbors(i,j);
        
    }

    // ==== EVENT HANDLER ====
    
    @Override
    public void actionPerformed(ActionEvent e) {
        var src = e.getSource();
    
        for (var b : controlers.keySet()) {
            JButton button = controlers.get(b);
            if (src == button) {
                int i = b.getI();
                int j = b.getJ();
                applyController(i,j);
                updateBoard();
                isSolved();
                int n = Integer.parseInt(counter.getText());
                counter.setText(String.valueOf(n+1));
                return;
            }
        }
    }
}
    
//
//class ClockPanel extends JPanel {
//    int hour = (int) (Math.random() * 12) + 1;
//
//    @Override
//    protected void paintComponent(Graphics g ) {
//        super.paintComponent(g);
//        Graphics2D g2 = (Graphics2D) g.create();
//
//        // Load the image corresponding to the current hour
//        String path = "/images/" + hour + ".png"; // e.g., /images/1.png
//        Image img = new ImageIcon(getClass().getResource(path)).getImage();
//
//        // Compute center position and scale
//        int size = Math.min(getWidth(), getHeight()) - 10;
//        int x = (getWidth() - size) / 2;
//        int y = (getHeight() - size) / 2;
//
//        // Draw image scaled to fit
//        g2.drawImage(img, x, y, size, size, this);
//
//        g2.dispose();
//    }
//    Graphics g ;
//    protected void reDrawComponent(int hour ) {
//        super.paintComponent(g);
//        Graphics2D g2 = (Graphics2D) g.create();
//
//        // Load the image corresponding to the current hour
//        String path = "/images/" + hour + ".png"; // e.g., /images/1.png
//        Image img = new ImageIcon(getClass().getResource(path)).getImage();
//
//        // Compute center position and scale
//        int size = Math.min(getWidth(), getHeight()) - 10;
//        int x = (getWidth() - size) / 2;
//        int y = (getHeight() - size) / 2;
//
//        // Draw image scaled to fit
//        g2.drawImage(img, x, y, size, size, this);
//
//        g2.dispose();
//    }
//    
//}

class ClockPanel extends JPanel {
    int hour = (int) (Math.random() * 12) + 1;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();

        String path = "/images/" + hour + ".png";
        Image img = new ImageIcon(getClass().getResource(path)).getImage();

        int size = Math.min(getWidth(), getHeight()) - 10;
        int x = (getWidth() - size) / 2;
        int y = (getHeight() - size) / 2;

        g2.drawImage(img, x, y, size, size, this);
        g2.dispose();
    }

    // ✅ simple setter that triggers repaint
    public void setHour(int hour) {
        this.hour = hour;
        repaint();
    }
}

class Tuple{
    int i;
    int j;
    Tuple(int i, int j){
        this.i = i;
        this.j = j;
    }

    public int getI() {
        return i;
    }

    public void setI(int i) {
        this.i = i;
    }

    public int getJ() {
        return j;
    }

    public void setJ(int j) {
        this.j = j;
    }

    @Override
    public int hashCode() {
        int hash = 31 * i + j;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Tuple other = (Tuple) obj;
        if (this.i != other.i) {
            return false;
        }
        return this.j == other.j;
    }
    
}
