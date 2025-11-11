///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package rubicgame;
//
///**
// *
// * @author alshamiri
// */
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.HashSet;
//import java.util.Set;
//
//public class GamePanel extends JPanel implements ActionListener {
//    static final int SCREEN_WIDTH = 600;
//    static final int SCREEN_HEIGHT = 500;
//    private JPanel[][] grid = new JPanel[5][5];
//    private HashMap<Tuple,JButton> controlers = new HashMap<>();
//    private HashMap<Tuple,Integer> hours = new HashMap<>();
//    private final JLabel counter = new JLabel("0");
//    
//
//    JToggleButton pinTL;
//    JToggleButton pinTR;
//    JToggleButton pinBL;
//    JToggleButton pinBR;
//
//    public GamePanel() {
//        setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
//        setBackground(Color.BLACK);
//        setLayout(new BorderLayout(10, 10)); 
//
//        // CLOCK GRID 
//        JPanel gridPanel = new JPanel(new GridLayout(5, 5, 5, 5));
//        gridPanel.setBackground(Color.BLACK);
//
//        for (int i = 0; i < 5; i++) {
//            for (int j = 0; j < 5; j++) {
//                JPanel cell = new JPanel(new BorderLayout());
//                cell.setBackground(Color.BLACK);
//
//                if (i % 2 == 0 && j % 2 == 0) {
//                    // Clock positions
//                    ClockPanel clock = new ClockPanel();
//                    cell.add(clock, BorderLayout.CENTER);
//                    hours.put(new Tuple(i, j), clock.hour);
//                } else if (i % 2 == 1 && j % 2 == 1) {
//                    // Controller buttons
//                    JButton btn = new JButton("●");
//                    btn.setFont(new Font("Arial", Font.BOLD, 24));
//                    btn.setBackground(Color.DARK_GRAY);
//                    btn.setForeground(Color.CYAN);
//                    btn.setFocusPainted(false);
//                    btn.setBorderPainted(false);
//                    btn.addActionListener(this);
//                    cell.add(btn, BorderLayout.CENTER);
//                    controlers.put(new Tuple(i, j), btn);
//                }
//
//                grid[i][j] = cell;
//                gridPanel.add(cell);
//            }
//        }
//
//        // PIN PANEL 
//        JPanel pinPanel = new JPanel(new GridLayout(1, 4, 10, 10));
//        pinPanel.setBackground(Color.BLACK);
//
//        pinTL = createPinButton("TL");
//        pinTR = createPinButton("TR");
//        pinBL = createPinButton("BL");
//        pinBR = createPinButton("BR");
//
//        pinPanel.add(pinTL);
//        pinPanel.add(pinTR);
//        pinPanel.add(pinBL);
//        pinPanel.add(pinBR);
//
//        // COUNTER LABEL
//        counter.setFont(new Font("Arial", Font.BOLD, 24));
//        counter.setForeground(Color.YELLOW);
//
//        JPanel bottomPanel = new JPanel(new BorderLayout());
//        bottomPanel.setBackground(Color.BLACK);
//        bottomPanel.add(pinPanel, BorderLayout.CENTER);
//        bottomPanel.add(counter, BorderLayout.EAST);
//
//        //ADD TO MAIN PANEL
//        add(gridPanel, BorderLayout.CENTER);
//        add(bottomPanel, BorderLayout.SOUTH);
//    }
//
//
//    private JToggleButton createPinButton(String label) {
//        JToggleButton pin = new JToggleButton(label);
//        pin.setFont(new Font("Arial", Font.BOLD, 20));
//        pin.setBackground(Color.DARK_GRAY);
//        pin.setForeground(Color.ORANGE);
//        pin.setFocusPainted(false);
//        pin.addActionListener(this);
//        return pin;
//    }
//
//    private void rotate(int i, int j) {
//        int hour = hours.get(new Tuple(i,j));
//        hour = (hour % 12) + 1;
//        hours.put(new Tuple(i,j), hour);
//        ClockPanel clock = (ClockPanel) grid[i][j].getComponent(0);
//        clock.setHour(hour);
//    }
//
//    
//    private void rotateNeighbors(int i, int j) {
//        boolean tlUp = pinTL.isSelected();
//        boolean trUp = pinTR.isSelected();
//        boolean blUp = pinBL.isSelected();
//        boolean brUp = pinBR.isSelected();
//
//        int TL = 0, TR = 1, BL = 2, BR = 3;
//
//        // Connectivity matrix
//        boolean[][] conn = new boolean[4][4];
//
//        // self-connections
//        for (int a = 0; a < 4; a++) conn[a][a] = true;
//
//        // real clock adjacency rules
//        if (tlUp && trUp) conn[TL][TR] = conn[TR][TL] = true;
//        if (tlUp && blUp) conn[TL][BL] = conn[BL][TL] = true;
//        if (trUp && brUp) conn[TR][BR] = conn[BR][TR] = true;
//        if (blUp && brUp) conn[BL][BR] = conn[BR][BL] = true;
//        
//        if (tlUp && trUp && blUp && brUp) {
//        // If ANY pin is up, all regions are connected through center
//        conn[TL][TR] = conn[TR][TL] = true;
//        conn[TL][BL] = conn[BL][TL] = true;
//        conn[TR][BR] = conn[BR][TR] = true;
//        conn[BL][BR] = conn[BR][BL] = true;
//        conn[TL][BR] = conn[BR][TL] = true;
//        conn[TR][BL] = conn[BL][TR] = true;
//    }
//
//        // determine which region is being turned
//        int region = -1;
//        if (i == 1 && j == 1) region = TL;
//        if (i == 1 && j == 3) region = TR;
//        if (i == 3 && j == 1) region = BL;
//        if (i == 3 && j == 3) region = BR;
//
//        // determine which regions are connected to the controller
//        boolean[] active = conn[region];
//// After determining region, add this:
//System.out.println("Clicked position: " + i + ", " + j + " | Region: " + region);
//System.out.println("Active regions: TL=" + active[TL] + ", TR=" + active[TR] + 
//                   ", BL=" + active[BL] + ", BR=" + active[BR]);
//        // apply rotations only to connected regions
//        Set<Point> affected = new HashSet<>();
//
//        if (active[TL]) addTL(affected);
//        if (active[TR]) addTR(affected);
//        if (active[BL]) addBL(affected);
//        if (active[BR]) addBR(affected);
//
//    // rotate each unique clock once
//        for (Point p : affected) {
//            rotate(p.x, p.y);
//        }
//    }
//    private void addTL(Set<Point> s) {
//        s.add(new Point(0,0));
//        s.add(new Point(0,2));
//        s.add(new Point(2,0));
//        s.add(new Point(2,2));
//    }
//
//    private void addTR(Set<Point> s) {
//        s.add(new Point(0,2));
//        s.add(new Point(0,4));
//        s.add(new Point(2,2));
//        s.add(new Point(2,4));
//    }
//
//    private void addBL(Set<Point> s) {
//        s.add(new Point(2,0));
//        s.add(new Point(2,2));
//        s.add(new Point(4,0));
//        s.add(new Point(4,2));
//    }
//
//    private void addBR(Set<Point> s) {
//        s.add(new Point(2,2));
//        s.add(new Point(2,4));
//        s.add(new Point(4,2));
//        s.add(new Point(4,4));
//    }
//
//
//    private void updateBoard() {
//        for (int i = 0; i < grid.length; i++){
//            for (int j = 0; j < grid.length; j++){
//                if (i % 2 == 0 && j % 2 == 0) {
//                    // Clock positions
//                    JPanel cell = grid[i][j];
//                    Component comp = cell.getComponent(0); 
//                    if (comp instanceof ClockPanel clock) {
//                        int hour = hours.get(new Tuple(i, j));
//                        clock.setHour(hour);
//                    }
//                }
//            }
//        }           
//    }
//    private boolean isSolved() {
//        for (int i = 0; i < grid.length; i++){
//            for (int j = 0; j < grid.length; j++){
//                if (i % 2 == 0 && j % 2 == 0) {
//                    // Clock positions
//                    int hour = hours.get(new Tuple(i,j));
//                    if(hour != 12) return false;
//                }
//            }
//        }
//        return true;
//    }
//    
//    private void applyController(int i,int j) {
//        rotateNeighbors(i,j);
//    }
//
//    private void restartGame() {
//        for (int i = 0; i < 5; i++) {
//            for (int j = 0; j < 5; j++) {
//                if (i % 2 == 0 && j % 2 == 0) {
//                    int newHour = (int)(Math.random() * 12) + 1;
//                    hours.put(new Tuple(i,j), newHour);
//                }
//            }
//        }
//        counter.setText("0");
//        updateBoard();
//    }
//    private void checkWin() {
//        if (isSolved()) {
//            JOptionPane.showMessageDialog(this,
//                "🎉 You solved it in " + counter.getText() + " steps!");
//            restartGame();
//        }
//    }
//    
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        var src = e.getSource();
//        
//        for (var b : controlers.keySet()) {
//            JButton button = controlers.get(b);
//            if (src == button) {
//                int i = b.getI();
//                int j = b.getJ();
//                applyController(i,j);
//                checkWin();
//                int n = Integer.parseInt(counter.getText());
//                counter.setText(String.valueOf(n+1));
//                return;
//            }
//        }
//    }
//}
//    
//
//
//class ClockPanel extends JPanel {
//    int hour = (int) (Math.random() * 12) + 1;
//
//    @Override
//    protected void paintComponent(Graphics g) {
//        super.paintComponent(g);
//        Graphics2D g2 = (Graphics2D) g.create();
//
//        String path = "/images/" + hour + ".png";
//        Image img = new ImageIcon(getClass().getResource(path)).getImage();
//
//        int size = Math.min(getWidth(), getHeight()) - 10;
//        int x = (getWidth() - size) / 2;
//        int y = (getHeight() - size) / 2;
//
//        g2.drawImage(img, x, y, size, size, this);
//        g2.dispose();
//    }
//
//    
//    public void setHour(int hour) {
//        this.hour = hour;
//        repaint();
//    }
//}
//
//class Tuple{
//    int i;
//    int j;
//    Tuple(int i, int j){
//        this.i = i;
//        this.j = j;
//    }
//
//    public int getI() {
//        return i;
//    }
//
//    public void setI(int i) {
//        this.i = i;
//    }
//
//    public int getJ() {
//        return j;
//    }
//
//    public void setJ(int j) {
//        this.j = j;
//    }
//
//    @Override
//    public int hashCode() {
//        int hash = 31 * i + j;
//        return hash;
//    }
//
//    @Override
//    public boolean equals(Object obj) {
//        if (this == obj) {
//            return true;
//        }
//        if (obj == null) {
//            return false;
//        }
//        if (getClass() != obj.getClass()) {
//            return false;
//        }
//        final Tuple other = (Tuple) obj;
//        if (this.i != other.i) {
//            return false;
//        }
//        return this.j == other.j;
//    }
//    
//}
package rubicgame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class GamePanel extends JPanel implements ActionListener {
    static final int SCREEN_WIDTH = 700;
    static final int SCREEN_HEIGHT = 650;
    private JPanel[][] grid = new JPanel[5][5];
    private HashMap<Tuple,JButton> controlers = new HashMap<>();
    private HashMap<Tuple,Integer> hours = new HashMap<>();
    private JLabel counter = new JLabel("0");
    private JLabel userLabel = new JLabel("Guest");
    private String currentUser = "Guest";

    JToggleButton pinTL;
    JToggleButton pinTR;
    JToggleButton pinBL;
    JToggleButton pinBR;

    public void setCurrentUser(String user) {
        currentUser = user;
        userLabel.setText("User: " + currentUser);
    }

    public GamePanel() {
        setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        setBackground(Color.BLACK);
        setLayout(new BorderLayout(10, 10));

        //User Info and Title
        JPanel topPanel = createTopPanel();

        // CLOCK GRID 
        JPanel gridPanel = new JPanel(new GridLayout(5, 5, 5, 5));
        gridPanel.setBackground(Color.BLACK);

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                JPanel cell = new JPanel(new BorderLayout());
                cell.setBackground(Color.BLACK);

                if (i % 2 == 0 && j % 2 == 0) {
                    // Clock positions
                    ClockPanel clock = new ClockPanel();
                    cell.add(clock, BorderLayout.CENTER);
                    hours.put(new Tuple(i, j), clock.hour);
                } else if (i % 2 == 1 && j % 2 == 1) {
                    // Controller buttons
                    JButton btn = new JButton("●");
                    btn.setFont(new Font("Arial", Font.BOLD, 24));
                    btn.setBackground(Color.DARK_GRAY);
                    btn.setForeground(Color.CYAN);
                    btn.setFocusPainted(false);
                    btn.setBorderPainted(false);
                    btn.addActionListener(this);
                    cell.add(btn, BorderLayout.CENTER);
                    controlers.put(new Tuple(i, j), btn);
                }

                grid[i][j] = cell;
                gridPanel.add(cell);
            }
        }

        // PIN PANEL 
        JPanel pinPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        pinPanel.setBackground(Color.BLACK);

        pinTL = createPinButton("TL");
        pinTR = createPinButton("TR");
        pinBL = createPinButton("BL");
        pinBR = createPinButton("BR");

        pinPanel.add(pinTL);
        pinPanel.add(pinTR);
        pinPanel.add(pinBL);
        pinPanel.add(pinBR);

        // COUNTER AND STATS PANEL
        JPanel statsPanel = createStatsPanel();

        JPanel bottomPanel = new JPanel(new BorderLayout(15, 10));
        bottomPanel.setBackground(Color.BLACK);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bottomPanel.add(pinPanel, BorderLayout.CENTER);
        bottomPanel.add(statsPanel, BorderLayout.EAST);

        //ADD TO MAIN PANEL
        add(topPanel, BorderLayout.NORTH);
        add(gridPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel(new BorderLayout(15, 10));
        topPanel.setBackground(new Color(20, 20, 40));
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        // Title
        JLabel titleLabel = new JLabel("⏰ RUBIK'S CLOCK ⏰");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 255, 200));

        // User Info
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        userLabel.setForeground(new Color(255, 200, 0));
        userLabel.setText("👤 User: " + currentUser);

        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(userLabel, BorderLayout.EAST);

        return topPanel;
    }

    private JPanel createStatsPanel() {
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS));
        statsPanel.setBackground(new Color(30, 30, 50));
        statsPanel.setBorder(BorderFactory.createLineBorder(new Color(100, 200, 255), 2));
        statsPanel.setPreferredSize(new Dimension(140, 120));

        JLabel movesLabel = new JLabel("MOVES");
        movesLabel.setFont(new Font("Arial", Font.BOLD, 12));
        movesLabel.setForeground(new Color(150, 255, 150));
        movesLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        counter.setFont(new Font("Arial", Font.BOLD, 48));
        counter.setForeground(new Color(0, 255, 100));
        counter.setAlignmentX(Component.CENTER_ALIGNMENT);
        counter.setText("0");

        JButton resetBtn = new JButton("RESET");
        resetBtn.setFont(new Font("Arial", Font.BOLD, 11));
        resetBtn.setBackground(new Color(200, 100, 100));
        resetBtn.setForeground(Color.WHITE);
        resetBtn.setFocusPainted(false);
        resetBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        resetBtn.setMaximumSize(new Dimension(120, 30));
        resetBtn.addActionListener(e -> restartGame());

        statsPanel.add(Box.createVerticalStrut(8));
        statsPanel.add(movesLabel);
        statsPanel.add(Box.createVerticalStrut(5));
        statsPanel.add(counter);
        statsPanel.add(Box.createVerticalStrut(8));
        statsPanel.add(resetBtn);
        statsPanel.add(Box.createVerticalStrut(8));

        return statsPanel;
    }

    private JToggleButton createPinButton(String label) {
        JToggleButton pin = new JToggleButton(label);
        pin.setFont(new Font("Arial", Font.BOLD, 20));
        pin.setBackground(Color.DARK_GRAY);
        pin.setForeground(Color.ORANGE);
        pin.setFocusPainted(false);
        pin.addActionListener(this);
        return pin;
    }

    private void rotate(int i, int j) {
        int hour = hours.get(new Tuple(i,j));
        hour = (hour % 12) + 1;
        hours.put(new Tuple(i,j), hour);
        ClockPanel clock = (ClockPanel) grid[i][j].getComponent(0);
        clock.setHour(hour);
    }

    private void rotateNeighbors(int i, int j) {
        boolean tlUp = pinTL.isSelected();
        boolean trUp = pinTR.isSelected();
        boolean blUp = pinBL.isSelected();
        boolean brUp = pinBR.isSelected();

        int TL = 0, TR = 1, BL = 2, BR = 3;

        // Connectivity matrix
        boolean[][] conn = new boolean[4][4];

        // self-connections
        for (int a = 0; a < 4; a++) conn[a][a] = true;

        // real clock adjacency rules
        if (tlUp && trUp) conn[TL][TR] = conn[TR][TL] = true;
        if (tlUp && blUp) conn[TL][BL] = conn[BL][TL] = true;
        if (trUp && brUp) conn[TR][BR] = conn[BR][TR] = true;
        if (blUp && brUp) conn[BL][BR] = conn[BR][BL] = true;

        // Guarantee solvability: center clock connects all regions
        if (tlUp && trUp && blUp && brUp) {
        // If ANY pin is up, all regions are connected through center
        conn[TL][TR] = conn[TR][TL] = true;
        conn[TL][BL] = conn[BL][TL] = true;
        conn[TR][BR] = conn[BR][TR] = true;
        conn[BL][BR] = conn[BR][BL] = true;
        conn[TL][BR] = conn[BR][TL] = true;
        conn[TR][BL] = conn[BL][TR] = true;
    }

        // determine which region is being turned
        int region = -1;
        if (i == 1 && j == 1) region = TL;
        if (i == 1 && j == 3) region = TR;
        if (i == 3 && j == 1) region = BL;
        if (i == 3 && j == 3) region = BR;

        if (region == -1) return;

        // determine which regions are connected to the controller
        boolean[] active = conn[region];

        // apply rotations only to connected regions
        Set<Point> affected = new HashSet<>();

        if (active[TL]) addTL(affected);
        if (active[TR]) addTR(affected);
        if (active[BL]) addBL(affected);
        if (active[BR]) addBR(affected);

        // rotate each unique clock once
        for (Point p : affected) {
            rotate(p.x, p.y);
        }
    }

    private void addTL(Set<Point> s) {
        s.add(new Point(0,0));
        s.add(new Point(0,2));
        s.add(new Point(2,0));
        s.add(new Point(2,2));
    }

    private void addTR(Set<Point> s) {
        s.add(new Point(0,2));
        s.add(new Point(0,4));
        s.add(new Point(2,2));
        s.add(new Point(2,4));
    }

    private void addBL(Set<Point> s) {
        s.add(new Point(2,0));
        s.add(new Point(2,2));
        s.add(new Point(4,0));
        s.add(new Point(4,2));
    }

    private void addBR(Set<Point> s) {
        s.add(new Point(2,2));
        s.add(new Point(2,4));
        s.add(new Point(4,2));
        s.add(new Point(4,4));
    }

    private void updateBoard() {
        for (int i = 0; i < grid.length; i++){
            for (int j = 0; j < grid.length; j++){
                if (i % 2 == 0 && j % 2 == 0) {
                    JPanel cell = grid[i][j];
                    Component comp = cell.getComponent(0); 
                    if (comp instanceof ClockPanel clock) {
                        int hour = hours.get(new Tuple(i, j));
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
                    int hour = hours.get(new Tuple(i,j));
                    if(hour != 12) return false;
                }
            }
        }
        return true;
    }

    private void applyController(int i,int j) {
        rotateNeighbors(i,j);
    }

    private void restartGame() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (i % 2 == 0 && j % 2 == 0) {
                    int newHour = (int)(Math.random() * 12) + 1;
                    hours.put(new Tuple(i,j), newHour);
                }
            }
        }
        pinTL.setSelected(false);
        pinTR.setSelected(false);
        pinBL.setSelected(false);
        pinBR.setSelected(false);
        counter.setText("0");
        updateBoard();
    }

    private void checkWin() {
        if (isSolved()) {
            JOptionPane.showMessageDialog(this,
                "🎉 Congratulations!\n\nYou solved it in " + counter.getText() + " moves!",
                "Victory!",
                JOptionPane.INFORMATION_MESSAGE);
            restartGame();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        var src = e.getSource();
        
        for (var b : controlers.keySet()) {
            JButton button = controlers.get(b);
            if (src == button) {
                int i = b.getI();
                int j = b.getJ();
                applyController(i,j);
                checkWin();
                int n = Integer.parseInt(counter.getText());
                counter.setText(String.valueOf(n+1));
                return;
            }
        }
    }
}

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