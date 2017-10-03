/*
File: TTTDriver.java
Description:
Created: 5/23/16
Last Edited: 5/29/16 by Stephen
Author: Stephen Willard - 0337811
Email: willardstephen6@gmail.com
*/

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.Font;
import javax.swing.JLabel;
import java.awt.BorderLayout;

public class TTTDriver{
    private static final int width=500;
    private static final int length=350;

    public static JFrame frame=new JFrame();
    public static JPanel gameboard;
    public static JButton[] BA=new JButton[9];
    public static boolean player;
    public static JLabel status;
    public static int movecount=0;

    public static void main(String[] args){
        frame.setSize(width, length);
        frame.setTitle("TicTacToe");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(0, 5));

        setup();

        buttons();

        frame.setVisible(true);
    }

    public static void setup(){
        gameboard=new JPanel();
        player=true;
        status=new JLabel("X's Turn.");

        frame.getContentPane().removeAll();
        frame.getContentPane().repaint();

        status.setHorizontalAlignment(JLabel.CENTER);
        status.setVerticalAlignment(JLabel.CENTER);
        status.setFont(new Font("Impact", Font.PLAIN, 35));
        frame.add(status, BorderLayout.PAGE_START);

        gameboard.setLayout(new GridLayout(3, 3));
        frame.add(gameboard, BorderLayout.CENTER);
    }

    public static void buttons(){
        for(int i=0; i<9; i++){
            BA[i]=new JButton("");

            BA[i].setFont(new Font("Impact", Font.BOLD, 120));

            BA[i].addActionListener(new Buttonlistener(i));
            gameboard.add(BA[i]);
        }
    }
}
