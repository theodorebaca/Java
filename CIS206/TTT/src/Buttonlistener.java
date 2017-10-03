/*
File: Buttonlistener.java
Description:
Created: 5/23/16
Last Edited: 5/29/16 by Stephen
Author: Stephen Willard - 0337811
Email: willardstephen6@gmail.com
*/

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingUtilities;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.BorderLayout;

public class Buttonlistener implements ActionListener{
    private int index;

    public static JLabel winning;
    public static JButton reset;

    public Buttonlistener(int index){
        super();

        this.index=index;
    }

    public void actionPerformed(ActionEvent e){
        if(TTTDriver.player){
            TTTDriver.BA[index].setText("X");
            TTTDriver.player=false;
            TTTDriver.status.setText("O's turn");

            check("X");
        }else{
            TTTDriver.BA[index].setText("O");
            TTTDriver.player=true;
            TTTDriver.status.setText("X's turn");

            check("O");
        }

        TTTDriver.BA[index].removeActionListener(this);

        TTTDriver.movecount++;
        if(TTTDriver.movecount==9){
            endgame("No One\n");
            SwingUtilities.updateComponentTreeUI(TTTDriver.frame);
            return;
        }

        SwingUtilities.updateComponentTreeUI(TTTDriver.frame);
    }

    public static void check(String player){
        if(TTTDriver.BA[0].getText()==player){
            if(TTTDriver.BA[1].getText()==player && TTTDriver.BA[2].getText()==player){
                endgame(player);
                return;
            }else if(TTTDriver.BA[3].getText()==player && TTTDriver.BA[6].getText()==player){
                endgame(player);
                return;
            }else if(TTTDriver.BA[4].getText()==player && TTTDriver.BA[8].getText()==player){
                endgame(player);
                return;
            }
        }

        if(TTTDriver.BA[1].getText()==player &&
                TTTDriver.BA[4].getText()==player && TTTDriver.BA[7].getText()==player){
            endgame(player);
            return;
        }else if(TTTDriver.BA[2].getText()==player){
            if(TTTDriver.BA[5].getText()==player && TTTDriver.BA[8].getText()==player){
                endgame(player);
                return;
            }else if(TTTDriver.BA[4].getText()==player && TTTDriver.BA[6].getText()==player){
                endgame(player);
                return;
            }
        }

        if(TTTDriver.BA[3].getText()==player &&
                TTTDriver.BA[4].getText()==player && TTTDriver.BA[5].getText()==player){
            endgame(player);
            return;
        }

        if(TTTDriver.BA[6].getText()==player &&
                TTTDriver.BA[7].getText()==player && TTTDriver.BA[8].getText()==player){
            endgame(player);
            return;
        }
    }

    public static void endgame(String player){
        TTTDriver.movecount--;

        TTTDriver.frame.remove(TTTDriver.status);

        for(int i=0; i<9; i++){
            TTTDriver.gameboard.remove(TTTDriver.BA[i]);
        }

        TTTDriver.frame.remove(TTTDriver.gameboard);

        winning=new JLabel(player+" Wins!");
        winning.setFont(new Font("Impact", Font.BOLD, 70));
        winning.setHorizontalAlignment(JLabel.CENTER);
        TTTDriver.frame.add(winning, BorderLayout.CENTER);

        reset=new JButton("Reset?");
        reset.setFont(new Font("Impact", Font.PLAIN, 45));
        reset.addActionListener(new Resetlistener());
        TTTDriver.frame.add(reset, BorderLayout.PAGE_END);

        SwingUtilities.updateComponentTreeUI(TTTDriver.frame);
    }
}
