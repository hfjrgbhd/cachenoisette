import javax.swing.*;
import java.awt.*;

public class LevelButton extends JButton
{
    //Change in level
    private int level;

    public LevelButton(int lvl)
    {
        this.level = lvl;
        if (lvl == 1)
        {
            this.setText("Next level");
        }
        else if (lvl == -1)
        {
            this.setText("Previous level");
        }
    }

    public int getLevel()
    {
        return this.level;
    }
}