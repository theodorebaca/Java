import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.Math;

import static java.lang.System.exit;

public class TicTac extends JFrame {
    JPanel panel = new JPanel();
    XOButton buttons[][] = new XOButton[3][3];
    int clicked[][] = new int[3][3];
    private JLabel statusBar;

    public static void main(String[] args)
    {
        new TicTac();
    }



    public void xTurn()
    {
        statusBar.setText("X's turn");


    }

    public void oTurn()
    {
        statusBar.setText("O,s turn");
        if(ae.getS)

        buttons[1][1].doClick();
        buttons[1][1].getText();
        if (buttons[1][1].getText() == "X") {
            clicked[1][1] = 0;
        }


    }

    public class XOButton extends JButton implements ActionListener {
        int value = 0;

        public XOButton(){
            this.addActionListener(this);
        }

        public void actionPerformed(ActionEvent e){
            value++;
            value %= 3;
            setFont(new Font("TimesRoman", Font.PLAIN, 100));
            switch(value){
                case 0:
                    setText(null);
                    break;
                case 1:
                    setText("X");
                    removeActionListener(this);
                    break;
                case 2:
                    setText("O");
                    removeActionListener(this);
                    break;
            }
        }
    }
    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;
    import java.lang.Math;

    import static java.lang.System.exit;

    public class TicTac extends JFrame {
        JPanel panel = new JPanel();
        XOButton buttons[][] = new XOButton[3][3];
        int clicked[][] = new int[3][3];
        private JLabel statusBar;

        public static void main(String[] args)
        {
            new TicTac();
        }



        public void xTurn()
        {
            statusBar.setText("X's turn");


        }

        public void oTurn()
        {
            statusBar.setText("O,s turn");
            if(ae.getS)

                buttons[1][1].doClick();
            buttons[1][1].getText();
            if (buttons[1][1].getText() == "X") {
                clicked[1][1] = 0;
            }


        }

        public class XOButton extends JButton implements ActionListener {
            int value = 0;

            public XOButton(){
                this.addActionListener(this);
            }

            public void actionPerformed(ActionEvent e){
                value++;
                value %= 3;
                setFont(new Font("TimesRoman", Font.PLAIN, 100));
                switch(value){
                    case 0:
                        setText(null);
                        break;
                    case 1:
                        setText("X");
                        removeActionListener(this);
                        break;
                    case 2:
                        setText("O");
                        removeActionListener(this);
                        break;
                }
            }
        }

        public void actionPerformed(ActionEvent ae)
        {
            for (int i = 0; i < 3; i++)
            {
                for (int j = 0; j < 3; j++)
                {
                    if(ae.getSource()==buttons[i][j]) //gameButtons[i][j] was clicked
                    {

                    }
                }
            }
        }
        public  TicTac(){
            super("TicTacToe");
            setSize(500, 500);
            setResizable(false);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            panel.setLayout(new GridLayout(3, 3));
            for(int i=0; i<3; i++) {
                for(int j=0; j<3 ; j++){
                    buttons[i][j] = new XOButton();
                    buttons[i][j].addActionListener(this::actionPerformed);
                    panel.add(buttons[i][j]);
                }}
            statusBar = new JLabel(" ");
            statusBar.setFont(new Font(Font.DIALOG_INPUT, Font.BOLD, 15));
            statusBar.setBorder(BorderFactory.createEmptyBorder(2, 5, 4, 5));
            Container cp = getContentPane();
            cp.setLayout(new BorderLayout());
            cp.add(statusBar, BorderLayout.PAGE_END); // same as SOUTH
            add(panel);
            setVisible(true);
            statusBar.setForeground(Color.BLACK);
            int counter = 0;
            // int counter = Math.random()*2; //Makes it random who goes first
            while(true){
                if(counter%2 == 0)
                {
                    xTurn();
                }
                if(counter%2 == 1)
                {
                    oTurn();
                }
                counter++;
            }
            //statusBar.setText("X's turn");
        }

    }
    public void actionPerformed(ActionEvent ae)
    {
        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                if(ae.getSource()==buttons[i][j]) //gameButtons[i][j] was clicked
                {

                }
            }
        }
    }
    public  TicTac(){
        super("TicTacToe");
        setSize(500, 500);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        panel.setLayout(new GridLayout(3, 3));
        for(int i=0; i<3; i++) {
            for(int j=0; j<3 ; j++){
            buttons[i][j] = new XOButton();
                buttons[i][j].addActionListener(this::actionPerformed);
            panel.add(buttons[i][j]);
        }}
        statusBar = new JLabel(" ");
        statusBar.setFont(new Font(Font.DIALOG_INPUT, Font.BOLD, 15));
        statusBar.setBorder(BorderFactory.createEmptyBorder(2, 5, 4, 5));
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(statusBar, BorderLayout.PAGE_END); // same as SOUTH
        add(panel);
        setVisible(true);
        statusBar.setForeground(Color.BLACK);
        int counter = 0;
        // int counter = Math.random()*2; //Makes it random who goes first
        while(true){
            if(counter%2 == 0)
            {
                xTurn();
            }
            if(counter%2 == 1)
            {
                oTurn();
            }
            counter++;
        }
        //statusBar.setText("X's turn");
    }

}