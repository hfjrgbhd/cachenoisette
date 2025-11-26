import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

public class NutMap extends JPanel implements ActionListener
{
    //Array of squares
    public NutSquare[][] squares = new NutSquare[4][4];
    public Squirrel[] squirrelArray;
    public int maxNuts;
    public int squirrelIndex;

    //Images for convenience
    public Picture squarePic = new Picture("Empty.png", 0);
    public Picture hole = new Picture("Hole.png", 0);
    public Picture holeNut = new Picture("HoleNut.png", 0);
    
    //Construct the map (centre grid) 
    public NutMap(int noOfNuts)
    {
        //Creates a 4 by 4 grid
        GridLayout layout = new GridLayout(4, 4);
        this.setLayout(layout);
        this.maxNuts = noOfNuts;
        this.squirrelIndex = 0;

        for (int j = 0; j < 4; j++)
        {
            for (int i = 0; i < 4; i++)
            {
                //Generates hole squares
                if ((i == 2 && j == 0) || (i == 0 && j == 1) || (i == 1 && j == 2) || (i == 3 && j == 3))
                {
                    squares[i][j] = new NutSquare("Hole.png", i, j, true);
                    squares[i][j].addActionListener(this);
                    this.add(squares[i][j]);

                }
                
                //Other than that, normal squares
                else
                {
                    squares[i][j] = new NutSquare("Empty.png", i, j, false);
                    squares[i][j].addActionListener(this);
                    this.add(squares[i][j]);

                }
            }
        }

        //Initialise array
        this.squirrelArray = new Squirrel[4];
    }

    
    
    //Creates a flower at given position
    public void createFlowers(String name, int x, int y)
    {
        Flower aFlower = new Flower(name, 0, x, y);
        this.squares[x][y].setAsFlower(aFlower);
    }

    //Creates a squirrel on the board
    public void setSquirrel(Squirrel aSquirrel)
    {
        
        //Add the squirrel into the array of all squirrels
        this.squirrelArray[squirrelIndex] = aSquirrel;
        squirrelIndex++;
        
        int x = aSquirrel.getXPosition();
        int y = aSquirrel.getYPosition();

        this.moveSquirrel(aSquirrel);

        System.out.println("Set down a " + aSquirrel.getColour() + " squirrel");
    }

    //Moving squirrel
    public void moveSquirrel(Squirrel aSquirrel)
    {
        int x = aSquirrel.getXPosition();
        int y = aSquirrel.getYPosition();

        //Set head of squirrel
        this.squares[x][y].setIcon(aSquirrel.squirrelBody[0]);
        this.squares[x][y].isOccupied = true; //Set the head of the squirrel first
        this.squares[x][y].putSquirrel(aSquirrel.getColour());

        //Initialising different squirrel's positions and orientations
        if(aSquirrel.getRot() == 0)
        {
            this.squares[x][y + 1].setIcon(aSquirrel.squirrelBody[1]);
            this.squares[x][y + 1].isOccupied = true;
            this.squares[x][y + 1].putSquirrel(aSquirrel.getColour());

            if(aSquirrel.getSize() == 3) 
            {
                if(aSquirrel.getColour() == "Brown")
                {
                    this.squares[x + 1][y].setIcon(aSquirrel.squirrelBody[2]);
                    this.squares[x + 1][y].isOccupied = true;
                    this.squares[x + 1][y].putSquirrel(aSquirrel.getColour());
                }

                else if(aSquirrel.getColour() == "Black")
                {
                    this.squares[x + 1][y + 1].setIcon(aSquirrel.squirrelBody[2]);
                    this.squares[x + 1][y + 1].isOccupied = true;
                    this.squares[x + 1][y + 1].putSquirrel(aSquirrel.getColour());
                }
            }
        }
        
        else if(aSquirrel.getRot() == 90)
        {
            this.squares[x - 1][y].setIcon(aSquirrel.squirrelBody[1]);
            this.squares[x - 1][y].isOccupied = true;
            this.squares[x - 1][y].putSquirrel(aSquirrel.getColour());
            
            if(aSquirrel.getSize() == 3) 
            {
                if(aSquirrel.getColour() == "Brown")
                {
                    this.squares[x][y + 1].setIcon(aSquirrel.squirrelBody[2]);
                    this.squares[x][y + 1].isOccupied = true;
                    this.squares[x][y + 1].putSquirrel(aSquirrel.getColour());
                }

                else if(aSquirrel.getColour() == "Black")
                {
                    this.squares[x - 1][y + 1].setIcon(aSquirrel.squirrelBody[2]);
                    this.squares[x - 1][y + 1].isOccupied = true;
                    this.squares[x - 1][y + 1].putSquirrel(aSquirrel.getColour());
                }
            }
        }
        
        else if(aSquirrel.getRot() == 180)
        {
            this.squares[x][y - 1].setIcon(aSquirrel.squirrelBody[1]);
            this.squares[x][y - 1].isOccupied = true;
            this.squares[x][y - 1].putSquirrel(aSquirrel.getColour());
            
            if(aSquirrel.getSize() == 3) 
            {
                if(aSquirrel.getColour() == "Brown")
                {
                    this.squares[x - 1][y].setIcon(aSquirrel.squirrelBody[2]);
                    this.squares[x - 1][y].isOccupied = true;
                    this.squares[x - 1][y].putSquirrel(aSquirrel.getColour());
                }

                else if(aSquirrel.getColour() == "Black")
                {
                    this.squares[x - 1][y - 1].setIcon(aSquirrel.squirrelBody[2]);
                    this.squares[x - 1][y - 1].isOccupied = true;
                    this.squares[x - 1][y - 1].putSquirrel(aSquirrel.getColour());
                }
            }
        }
        
        else if(aSquirrel.getRot() == 270)
        {
            this.squares[x + 1][y].setIcon(aSquirrel.squirrelBody[1]);
            this.squares[x + 1][y].isOccupied = true;
            this.squares[x + 1][y].putSquirrel(aSquirrel.getColour());
            
            if(aSquirrel.getSize() == 3) 
            {
                if(aSquirrel.getColour() == "Brown")
                {
                    this.squares[x][y - 1].setIcon(aSquirrel.squirrelBody[2]);
                    this.squares[x][y - 1].isOccupied = true;
                    this.squares[x][y - 1].putSquirrel(aSquirrel.getColour());
                }

                else if(aSquirrel.getColour() == "Black")
                {
                    this.squares[x + 1][y - 1].setIcon(aSquirrel.squirrelBody[2]);
                    this.squares[x + 1][y - 1].isOccupied = true;
                    this.squares[x + 1][y - 1].putSquirrel(aSquirrel.getColour());
                }
            }
        }
    }
    
    //Remove and reset squirrel
    public void removeSquirrel(int xPos, int yPos)
    {
        //Remove occupation
        this.squares[xPos][yPos].removeSquirrel();
        
        //For normal squares
        if(this.squares[xPos][yPos].isAHole == false)
        {
            this.squares[xPos][yPos].setIcon(squarePic);
        }
        
        //For holes
        else 
        {
            //Filled holes
            if(this.squares[xPos][yPos].hasNut() == true)
            {
                this.squares[xPos][yPos].setIcon(holeNut);
            }

            //Empty holes
            else
            {
                this.squares[xPos][yPos].setIcon(hole);
            }
        }
    }

    //Check if we moved a squirrel into a hole 
    public int squirrelCheck(Squirrel a)
    {
        //If square is an empty, is a hole, and if squirrel has a nut
        if(this.squares[a.getXPosition()][a.getYPosition()].isAHole == true && this.squares[a.getXPosition()][a.getYPosition()].hasNut() == false && a.carriesNut == true)
        {
            a.putNut();
            this.squares[a.getXPosition()][a.getYPosition()].putNut();
            return 1;
        }

        else
        {
            return 0;
        }
    }
    
    //Action event to select a square with a squirrel's head
    public void actionPerformed(ActionEvent e)
    {
        NutSquare n = (NutSquare) e.getSource(); //Get object reference to the tile being selected 

        //Search through the squirrelArray to find a matching coord of Squirrel
        for(int i = 0; i < this.maxNuts; i++)
        {
            
            //Condition met
            if (n.getXPosition() == this.squirrelArray[i].getXPosition() && n.getYPosition() == this.squirrelArray[i].getYPosition())
            {
                //Deselect other squirrels
                for (int j = 0; j < maxNuts; j++)
                {
                    if(this.squirrelArray[j].isSelected == true)
                    {
                        this.squirrelArray[j].isSelected = false;
                        System.out.println(this.squirrelArray[j].getColour() + " selection state is " + this.squirrelArray[j].isSelected);
                    }
                }

                //After that, select the squirrel on the square
                this.squirrelArray[i].isSelected = true;
                System.out.println("Selected " + this.squirrelArray[i].getColour() + " squirrel");
                break;
            }
        }
    }

    //Empty squirrel array
    public void emptyArray()
    {
        for(int i = 0; i < this.maxNuts; i++)
        {
            this.squirrelArray[i] = null;
            System.out.println("Removed a squirrel");
            this.squirrelIndex = 0;
        }
    }

}