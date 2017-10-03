/*
Name: Theodore Baca
File: Listener.java
Email:theodorebaca@gmail.com
Date: 6/2/16
Description: Implement a program that allows two players to play tic tac toe. Draw the game grid and indicate whose turn it is. Upon the neck click, check that the mouse click falls into an empty location,
fill the location with the mark of the current player, and give the other player a turn. If the game is won,
indicate a winner. Also supply a button for starting over.
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;



public class Listener extends JButton implements ActionListener {
     int index;

    public Listener(int index) {
        super();
        this.addActionListener(this);
        this.index = index;
    }

    public void actionPerformed(ActionEvent e) {
        Driver.buttons[index].setFont(new Font("TimesRoman", Font.PLAIN, 100));
        if (Driver.counter % 2 == 0) {
            Driver.statusBar.setText("O's turn");
            Driver.buttons[index].setText("X");
            checkForWinner("X");
            Driver.buttons[index].removeActionListener(this);
            Driver.counter++;
        }
        else if(Driver.counter % 2 == 1){
            Driver.statusBar.setText("X's turn");
            Driver.buttons[index].setText("O");
            checkForWinner("O");
            Driver.buttons[index].removeActionListener(this);
            Driver.counter++;
        }
        else{
            Driver.statusBar.setText("Draw");
            end(null);
        }
        SwingUtilities.updateComponentTreeUI(Driver.panel);

    }

    public void checkForWinner(String XorO) {
        if (Driver.buttons[0].getText() == XorO && Driver.buttons[1].getText() == XorO && Driver.buttons[2].getText() == XorO) {
            end(XorO);
        } else if (Driver.buttons[0].getText() == XorO && Driver.buttons[3].getText() == XorO && Driver.buttons[6].getText() == XorO) {
            end(XorO);
        } else if (Driver.buttons[0].getText() == XorO && Driver.buttons[4].getText() == XorO && Driver.buttons[8].getText() == XorO) {
            end(XorO);
        } else if (Driver.buttons[2].getText() == XorO && Driver.buttons[4].getText() == XorO && Driver.buttons[6].getText() == XorO) {
            end(XorO);
        } else if (Driver.buttons[2].getText() == XorO && Driver.buttons[5].getText() == XorO && Driver.buttons[8].getText() == XorO) {
            end(XorO);
        } else if (Driver.buttons[6].getText() == XorO && Driver.buttons[7].getText() == XorO && Driver.buttons[8].getText() == XorO) {
            end(XorO);
        } else if (Driver.buttons[3].getText() == XorO && Driver.buttons[4].getText() == XorO && Driver.buttons[5].getText() == XorO) {
            end(XorO);
        } else if (Driver.buttons[1].getText() == XorO && Driver.buttons[4].getText() == XorO && Driver.buttons[7].getText() == XorO) {
            end(XorO);
        }
    }

    private void end(String XorO) {

        if (XorO == null) {
            Driver.statusBar.setText("The game was a draw.");
        } else {
            Driver.statusBar.setText(XorO + " was the winner.");
        }
        for (int i = 0; i < 9; i++) {
            for (ActionListener e : Driver.buttons[i].getActionListeners()) {
                Driver.buttons[i].removeActionListener(e);
            }
            Driver.panel.remove(Driver.buttons[i]);
            Driver.buttons[i].removeAll();
        }

        Driver.panel.add(Driver.buttons[0]);
        Driver.buttons[0].setFont(new Font("TimesRoman", Font.PLAIN, 40));
        Driver.buttons[0].setText("Click to play again");
        Driver.buttons[0].addActionListener(new GameReset());

    }
}


