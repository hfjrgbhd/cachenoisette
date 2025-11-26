import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

public class Squirrel
{
    //Basic variables
    
    //Colour and array of picture for body
    private String colour;
    public Picture[] squirrelBody;

    //x and y coords
    private int xPos;
    private int yPos;

    //Size and rotation, made according to the colours
    private int size;
    private int rotation;

    //Whether it carries a nut or it is selected
    public boolean isSelected;
    public boolean carriesNut;


    //Constructor
    public Squirrel(String colour, int x, int y, int size, int rotation)
    {
        this.carriesNut = true;
        this.xPos = x;
        this.yPos = y;
        this.size = size;
        this.colour = colour;
        this.rotation = rotation;
        this.squirrelBody = new Picture[size];
        this.squirrelBody[0] = new Picture(colour + "Squirrel1Nut.png", rotation);
        this.squirrelBody[1] = new Picture(colour + "Squirrel2.png", rotation);
        if(size == 3)
        {
            squirrelBody[2] = new Picture("SquirrelFlower.png", rotation);
        }
        this.isSelected = false;
    }

    //Return head's xPosition
    public int getXPosition()
    {
        return this.xPos;
    }

    //Set head's xPosition
    public void setXPosition(int x)
    {
        this.xPos = x;
    }

    //Return head's yPosition
    public int getYPosition()
    {
        return this.yPos;
    }

    //Set head's yPosition
    public void setYPosition(int y)
    {
        this.yPos = y;
    }

    //Return squirrel's colour
    public String getColour()
    {
        return this.colour;
    }

    //Return size
    public int getSize()
    {
        return this.size;
    }

    //Return rotation
    public int getRot()
    {
        return this.rotation;
    }

    //Command when a Squirrel puts a nut in a hole
    public void putNut()
    {
        this.squirrelBody[0] = new Picture(colour + "Squirrel1.png", rotation);
        this.carriesNut = false;
    }
}