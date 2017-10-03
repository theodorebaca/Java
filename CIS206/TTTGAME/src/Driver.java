/*
Name: Theodore Baca
File: Driver.java
Email:theodorebaca@gmail.com
Date: 6/2/16
Description: Implement a program that allows two players to play tic tac toe. Draw the game grid and indicate whose turn it is. Upon the neck click, check that the mouse click falls into an empty location,
fill the location with the mark of the current player, and give the other player a turn. If the game is won,
indicate a winner. Also supply a button for starting over.
 */
import javax.swing.*;
import java.awt.*;

public class Driver extends JFrame {

    static JPanel panel = new JPanel();
    static JButton buttons[] = new JButton[9];
    static JLabel statusBar;
    static int counter;

    public static void main(String[] args) {

        new Driver();
    }

    public Driver() {
        super("Tic-Tac-Toe");
        setSize(500, 500);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        panel.setLayout(new GridLayout(3, 3));
        setFont(new Font("TimesRoman", Font.PLAIN, 100));
        addButtons();
        statusBar = new JLabel(" ");
        statusBar.setFont(new Font(Font.DIALOG_INPUT, Font.BOLD, 15));
        statusBar.setBorder(BorderFactory.createEmptyBorder(2, 5, 4, 5));
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(statusBar, BorderLayout.PAGE_END); // same as SOUTH
        add(panel);
        setVisible(true);
        statusBar.setForeground(Color.BLACK);
        statusBar.setText("X's turn");

        counter = 0;
    }

    private void addButtons() {
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton();
            buttons[i].addActionListener(new Listener(i));
            panel.add(buttons[i]);
        }
    }

}
