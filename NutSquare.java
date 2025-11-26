import javax.swing.*;   
import java.awt.*;
import java.awt.*;
import java.awt.event.*;

public class NutSquare extends JButton
{
    //Basic variables for the squares
    
    //x and y coords
    private int xPos;
    private int yPos;

    //If it is a hole
    public boolean isAHole;
    private boolean hasNut;

    //If it is occupied, and by squirrel of which colour
    public boolean isOccupied; 
    private String squirrelColour;
    
    public Icon getIcon;

    //Constructor for all squares
    public NutSquare(String fileName, int x, int y, boolean hole)
    {
        super(new ImageIcon(fileName));

        getIcon = this.getIcon();
        this.xPos = x;
        this.yPos = y;
        this.isAHole = hole;
        this.isOccupied = false;
        this.squirrelColour = null;
    }

    //Returns x position
    public int getXPosition()
    {
        return this.xPos;
    }

    //Returns y position
    public int getYPosition()
    {
        return this.yPos;
    }

    //Tells when there is a nut 
    public boolean hasNut()
    {
        return this.hasNut;
    }

    //When a hole meets a nut
    public void putNut()
    {
        if(this.isAHole == true && this.hasNut == false)
        {
            this.hasNut = true;
        }
    }

    //Sets a square as a flower during initialisation
    public void setAsFlower(Flower a)
    {
        this.setIcon(a.flowerName());
        this.isOccupied = true; //Set it so that it is considered occupied 
    }

    //Puts a squirrel in
    public void putSquirrel(String colour)
    {
        this.squirrelColour = colour;
        this.isOccupied = true;
    }

    //Returns colour value
    public String getColour()
    {
        return this.squirrelColour;
    }

    //Remove square's squirrel
    public void removeSquirrel()
    {
        this.squirrelColour = null;
        this.isOccupied = false;
    }

    //Cloning squares
    public void cloneSquares(NutSquare a)
    {
        //Cloning image
        this.setIcon(a.getIcon());
        
        //Cloning variables
        this.isAHole = a.isAHole;
        this.isOccupied = a.isOccupied;
        this.squirrelColour = a.getColour();
        this.hasNut = a.hasNut();
    }
}