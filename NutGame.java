import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NutGame implements ActionListener
{
    
    //Main frames and panels
    private JFrame a = new JFrame();
    private JPanel mainPanel = new JPanel();
    private JPanel levelPanel = new JPanel();

    //Checking if the game can be moved on and it's button
    private LevelButton nextLevel = new LevelButton(1);
    private LevelButton previousLevel = new LevelButton(-1);
    private NutBoard theBoard;

    //Current level 
    private int level;

    public NutGame()
    {
        
        this.level = 1;

        BorderLayout layout = new BorderLayout();
        mainPanel.setLayout(layout);
        
        GridLayout buttonLayout = new GridLayout(1, 2);
        levelPanel.setLayout(buttonLayout);

        //Creates the first level
        theBoard = new NutBoard(level);

        //Set up the level button
        nextLevel.addActionListener(this);
        previousLevel.addActionListener(this);

        levelPanel.add(previousLevel);
        levelPanel.add(nextLevel);

        mainPanel.add("Center", theBoard);
        mainPanel.add("North", levelPanel);

        a.setSize(500, 500);
        a.setVisible(true);
        a.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        a.setContentPane(mainPanel);

    }

    //Win condition check
    public void actionPerformed(ActionEvent e)
    {  
        
        LevelButton n = (LevelButton) e.getSource();

        if(this.level + n.getLevel() < 1 || this.level + n.getLevel() > 3)
        {
            System.out.println("Invalid level");
        }

        
        else if(theBoard.getWinState() == true)
        {
            this.theBoard.resetBoard();

            //Generates a fresh version of the next level before swapping it into the current map
            NutBoard newLevel = new NutBoard(level + n.getLevel());
            this.theBoard.swapLevel(newLevel);
            
            level = level + n.getLevel();
        }
        else
        {
            System.out.println("Level incomplete");
        }
    }

}