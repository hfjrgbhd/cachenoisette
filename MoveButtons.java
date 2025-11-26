import javax.swing.*;
import java.awt.*;

public class MoveButtons extends JButton
{
    //Storing filename to import later
    public String filename;

    //Changes in x and y values when pressed
    private int xChange;
    private int yChange;

    public Icon getIcon;
    public int rotation;

    //Constructor
    public MoveButtons(String name, int rotation)
    {
        super(new ImageIcon(name));
        this.getIcon = this.getIcon();
        this.rotation = rotation;

        //Puts image into the actual button
        Picture thisButton = new Picture(name, rotation);
        this.setIcon(thisButton);
        
        //For top arrow
        if(rotation == 0)
        {
            this.xChange = 0;
            this.yChange = -1;
        }

        //Right arrow
        else if(rotation == 90)
        {
            this.xChange = 1;
            this.yChange = 0;
        }

        //Bottom arrow
        else if(rotation == 180)
        {
            this.xChange = 0;
            this.yChange = 1;
        }

        //Left arrow
        else if(rotation == 270)
        {
            this.xChange = -1;
            this.yChange = 0;
        }
    }

    public int getXChange()
    {
        return this.xChange;
    }

    public int getYChange()
    {
        return this.yChange;
    }

}