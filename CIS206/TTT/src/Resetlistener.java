/*
File: Resetlistener.java
Description:
Created: 5/29/16
Last Edited: 5/59/16 by Stephen
Author: Stephen Willard - 0337811
Email: willardstephen6@gmail.com
*/

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingUtilities;

public class Resetlistener implements ActionListener{
    public void actionPerformed(ActionEvent e){
        TTTDriver.movecount=0;

        TTTDriver.frame.remove(Buttonlistener.winning);
        TTTDriver.frame.remove(Buttonlistener.reset);

        TTTDriver.setup();

        TTTDriver.buttons();

        SwingUtilities.updateComponentTreeUI(TTTDriver.frame);
        //This is a terrible line of code to forget.
    }
}
