/*
Name: Theodore Baca
File: GameReset.java
Email:theodorebaca@gmail.com
Date: 6/2/16
Description: Implement a program that allows two players to play tic tac toe. Draw the game grid and indicate whose turn it is. Upon the neck click, check that the mouse click falls into an empty location,
fill the location with the mark of the current player, and give the other player a turn. If the game is won,
indicate a winner. Also supply a button for starting over.
 */

import java.awt.event.*;


public class GameReset implements ActionListener{
    public void actionPerformed(ActionEvent e) {
        Driver.buttons[0].removeActionListener(this);
        Driver.panel.remove(Driver.buttons[0]);
        new Driver();
    }
}
