import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

public class NutBoard extends JPanel implements ActionListener
{
    //Initial variables
    private int filledHoles;
    private int maxNuts;
    private NutMap centreMap;
    public boolean canMove;

    //Specific variables
    public Squirrel selectedSquirrel;

    //Winning state
    private boolean winState = false;

    public NutBoard(int levelNumber)
    {
        this.filledHoles = 0; //Number of filled holes used for each maps to determine number of holes needed
        this.canMove = true;

        BorderLayout layout = new BorderLayout();
        this.setLayout(layout);
        
        MoveButtons upButton = new MoveButtons("Arrow.png", 0);
        upButton.addActionListener(this);

        MoveButtons righButton = new MoveButtons("BigArrow.png", 90);
        righButton.addActionListener(this);

        MoveButtons downButton = new MoveButtons("Arrow.png", 180);
        downButton.addActionListener(this);

        MoveButtons lefButton = new MoveButtons("BigArrow.png", 270);
        lefButton.addActionListener(this);

        //Creates main map depending on the level
        if(levelNumber == 1)
        {

            this.centreMap = new NutMap(2); 
            this.addSquirrel("Red", 1, 1, 2, 270);
            this.addSquirrel("Grey", 2, 2, 2, 0);
            this.addFlower(1, 2);
            this.maxNuts = 2;
        }

        else if(levelNumber == 2)
        {
            this.centreMap = new NutMap(3); 
            this.addSquirrel("Red", 1, 1, 2, 270);
            this.addSquirrel("Brown", 0, 2, 3, 0);
            this.addSquirrel("Grey", 3, 2, 2, 180);
            this.maxNuts = 3;
        }

        else if(levelNumber == 3)
        {
            this.centreMap = new NutMap(4); 
            this.addSquirrel("Red", 0, 2, 2, 270);
            this.addSquirrel("Brown", 2, 3, 3, 180);
            this.addSquirrel("Grey", 3, 2, 2, 180);
            this.addSquirrel("Black", 2, 1, 3, 180);
            this.maxNuts = 4;
        }
        
        this.add("Center", centreMap);
        this.add("North", upButton);
        this.add("East", righButton);
        this.add("South", downButton);
        this.add("West", lefButton);
        System.out.println("Level begin!");
    }
    
    //For adding a squirrel
    public void addSquirrel(String colour, int x, int y, int size, int rotation)
    {
        Squirrel a = new Squirrel(colour, x, y, size, rotation);
        this.centreMap.setSquirrel(a);
        
    }

    //For adding a flower
    public void addFlower(int x, int y)
    {
        this.centreMap.createFlowers("Flower.png", x, y);
    }
    
    //Action when a nut is filled
    public void filledANut()
    {
        this.filledHoles++;
    }

    public void winCheck()
    {
        if(this.filledHoles() == this.maxNuts())
        {
            System.out.println("Congratulations, you filled all holes!");
            this.winState = true;
        }
    }

    public boolean getWinState()
    {
        return this.winState;
    }
    
    public void actionPerformed(ActionEvent e)
    {
        MoveButtons m = (MoveButtons) e.getSource();
        
        for (int i = 0; i < maxNuts; i++)
        {
            //Find the selected squirrel
            if (this.centreMap.squirrelArray[i].isSelected == true)
            {
                this.selectedSquirrel = this.centreMap.squirrelArray[i];
                break;
            }
        }

        //Search for all squares occupied by the squirrel of that colour
        for (int i = 0; i < 4; i++)
        {
            for (int j = 0; j < 4; j++)
            {
                if (this.centreMap.squares[i][j].getColour() == this.selectedSquirrel.getColour())
                {
                    //Check to see if move is valid
                    
                    if ((i + m.getXChange() > 3) || (i + m.getXChange() < 0) || (j + m.getYChange() > 3) || (j + m.getYChange() < 0))
                    {
                        System.out.println("Invalid move: Squirrel out of the board");
                        this.canMove = false;
                        i = 5;
                        break;
                    }
                    
                    else if (this.centreMap.squares[i + m.getXChange()][j + m.getYChange()].isOccupied != false && this.centreMap.squares[i + m.getXChange()][j + m.getYChange()].getColour() != this.selectedSquirrel.getColour())
                    {
                        System.out.println("Square is occupied");
                        this.canMove = false;
                        i = 5;
                        break;
                    }
                }
            }
        }

        //Initial squirrel moving when condition is met
        if (this.canMove == true)
        {
            //Another search to remove all squirrel from the table
            for (int i = 0; i < 4; i++)
            {
                for(int j = 0; j < 4; j++)
                {
                    if (this.centreMap.squares[i][j].getColour() == this.selectedSquirrel.getColour())
                    {
                        this.centreMap.removeSquirrel(i, j);
                    }
                }
            }

            //Change the recorded coord of the squirrel
            this.selectedSquirrel.setXPosition(selectedSquirrel.getXPosition() + m.getXChange());
            this.selectedSquirrel.setYPosition(selectedSquirrel.getYPosition() + m.getYChange());

            //Set it down again
            this.centreMap.moveSquirrel(selectedSquirrel);
            this.filledHoles = this.filledHoles + this.centreMap.squirrelCheck(selectedSquirrel);
        }

        //Reset the state of the board
        this.canMove = true;
        this.winCheck();
    }

    public int filledHoles()
    {
        return this.filledHoles;
    }

    public int maxNuts()
    {
        return this.maxNuts;
    }

    public NutMap getCentreMap()
    {
        return this.centreMap;
    }

    //Reset board
    public void resetBoard()
    {
        this.filledHoles = 0;
        this.canMove = true;
        this.winState = false;
        this.selectedSquirrel = null;
        this.centreMap.squirrelIndex = 0;

        for (int i = 0; i < 4; i++)
        {
            for (int j = 0; j < 4; j++)
            {
                this.centreMap.squares[i][j].removeSquirrel();
            }
        }
        
        //Empty out squirrel array
        this.centreMap.emptyArray();
    }
    
    //Swapping out the boards
    public void swapLevel(NutBoard a)
    {
        //Update visual
        for (int i = 0; i < 4; i++)
        {
            for (int j = 0; j < 4; j++)
            {
                this.centreMap.squares[i][j].removeSquirrel();
                this.centreMap.squares[i][j].cloneSquares(a.centreMap.squares[i][j]);
            }
        }
        //Copy squirrel array
        Squirrel[] newArray = new Squirrel[a.centreMap.maxNuts];
            for(int i = 0; i < a.centreMap.maxNuts; i++)
            {
                newArray[i] = a.centreMap.squirrelArray[i];
                this.centreMap.squirrelArray[i] = a.centreMap.squirrelArray[i];
            }

        //this.centreMap.squirrelArray = newArray;

        //Copy variables
        this.maxNuts = a.maxNuts();

        this.centreMap.maxNuts = a.centreMap.maxNuts;
    }   
}