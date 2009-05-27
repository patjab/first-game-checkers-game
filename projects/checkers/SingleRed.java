package projects.checkers;

import javax.swing.*;
import java.awt.event.*;

public class SingleRed extends SinglePiece
{
    public SingleRed()
    {
        super();
    }
    
    public boolean canMoveLeft()
    {
        try
        {
            if ( myGrid.get(new Location(locPiece.getRow()-1, locPiece.getCol()-1)) == null )
                return true;
            return false;
        }
        catch (IllegalArgumentException e)
        {
            return false;
        }
    }
    
    public boolean canMoveRight()
    {
        try
        {
            if ( myGrid.get(new Location(locPiece.getRow()-1, locPiece.getCol()+1)) == null )
                return true;
            return false;
        }
        catch (IllegalArgumentException e)
        {
            return false;
        }
    }
    
    public boolean canJumpLeft()
    {
        Location oneLeft = new Location(locPiece.getRow()-1, locPiece.getCol()-1);
        Location twoLeft = new Location(locPiece.getRow()-2, locPiece.getCol()-2);

        try
        {
            if ( (myGrid.get(oneLeft).getPieceType()%2 == 1) && (myGrid.get(twoLeft) == null) )
                return true;
            return false;
        }
        catch (NullPointerException e)
        {
            return false;
        }
        catch (IllegalArgumentException e)
        { 
            return false;
        }
    }
    
    public boolean canJumpRight()
    {
        Location oneRight = new Location(locPiece.getRow()-1, locPiece.getCol()+1);
        Location twoRight = new Location(locPiece.getRow()-2, locPiece.getCol()+2);
        
        try
        {
            if ( (myGrid.get(oneRight).getPieceType()%2 == 1) && (myGrid.get(twoRight) == null) )
                return true;
            return false;
        }
        catch (NullPointerException e)
        {
            return false;
        }
        catch (IllegalArgumentException e)
        { 
            return false;
        } 
    }
    
    public void actLeft()
    {
        try
        {   
            if ( canMoveLeft() )
            {
                ComputerPlayer auto = new ComputerPlayer(myGrid);
                SingleRed temp = new SingleRed();
                temp.addSelf(myGrid, new Location(locPiece.getRow()-1, locPiece.getCol()-1));
                removeSelf();
                if ( temp.canMakeKing() ) { temp.makeKing(); }
                auto.randomAction();
            }
            if ( canJumpLeft() )
            {
                ComputerPlayer auto = new ComputerPlayer(myGrid);
                myGrid.get(new Location(locPiece.getRow()-1, locPiece.getCol()-1)).removeSelf();
                SingleRed temp = new SingleRed();
                temp.addSelf(myGrid, new Location(locPiece.getRow()-2, locPiece.getCol()-2));
                removeSelf();
                if ( temp.canMakeKing() ) { temp.makeKing(); }
                auto.randomAction();
            }
            else
            {
                (new JOptionPane()).showMessageDialog(null, "That move is not possible.", "Move Not Possible", JOptionPane.ERROR_MESSAGE);
            }
                     
        }
        catch (NullPointerException e)
        {

        }
    }
    
    public void actRight()
    {
        try
        {
            if ( canMoveRight() )
            {
                ComputerPlayer auto = new ComputerPlayer(myGrid);
                SingleRed temp = new SingleRed();
                temp.addSelf(myGrid, new Location(locPiece.getRow()-1, locPiece.getCol()+1));
                removeSelf();
                if ( temp.canMakeKing() ) { temp.makeKing(); }
                auto.randomAction();
            }
            if ( canJumpRight() )
            {
                ComputerPlayer auto = new ComputerPlayer(myGrid);
                myGrid.get(new Location(locPiece.getRow()-1, locPiece.getCol()+1)).removeSelf();
                SingleRed temp = new SingleRed();
                temp.addSelf(myGrid, new Location(locPiece.getRow()-2, locPiece.getCol()+2));
                removeSelf();
                if ( temp.canMakeKing() ) { temp.makeKing(); }
                auto.randomAction();
            }
            else
            {
                (new JOptionPane()).showMessageDialog(null, "That move is not possible.", "Move Not Possible", JOptionPane.ERROR_MESSAGE);
            }
        }
        catch (NullPointerException e)
        {

        }        
    }
    
    public int getPieceType()
    {
        return 0;
    }
    
    public boolean canMakeKing() 
    {
        if ( locPiece.getRow() == 0 )
            return true;
        return false;
    }
    
    public void makeKing()
    {
        (new KingRed()).addSelf(myGrid, locPiece);
    }
}

