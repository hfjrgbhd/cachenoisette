public class Flower 
{
    private Picture flowerName;
    private int xPos;
    private int yPos;

    //Constructing a flower with these attributes
    public Flower(String name, int rotation, int x, int y)
    {
        this.flowerName = new Picture(name, rotation);
        this.xPos = x;
        this.yPos = y;
    }
    
    //Return head's xPosition
    public int getXPosition()
    {
        return this.xPos;
    }

    //Return head's yPosition
    public int getYPosition()
    {
        return this.yPos;
    }

    //Return name of flower file 
    public Picture flowerName()
    {
        return this.flowerName;
    }

}