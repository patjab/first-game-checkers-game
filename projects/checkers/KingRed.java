package projects.checkers;

import javax.swing.*;

public class KingRed extends KingPiece
{
    public KingRed()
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
    
    public boolean canMoveBackLeft()
    {
        try
        {
            if ( myGrid.get(new Location(locPiece.getRow()+1, locPiece.getCol()-1)) == null )
                return true;
            return false;
        }
        catch (IllegalArgumentException e)
        {
            return false;
        }
    }    

    public boolean canMoveBackRight()
    {
        try
        {
            if ( myGrid.get(new Location(locPiece.getRow()+1, locPiece.getCol()+1)) == null )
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

    public boolean canJumpBackLeft()
    {
        Location oneLeft = new Location(locPiece.getRow()+1, locPiece.getCol()-1);
        Location twoLeft = new Location(locPiece.getRow()+2, locPiece.getCol()-2);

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
    
    public boolean canJumpBackRight()
    {
        Location oneRight = new Location(locPiece.getRow()+1, locPiece.getCol()+1);
        Location twoRight = new Location(locPiece.getRow()+2, locPiece.getCol()+2);
        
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
                (new KingRed()).addSelf(myGrid, new Location(locPiece.getRow()-1, locPiece.getCol()-1));
                removeSelf();   
                auto.randomAction();
            }
            if ( canJumpLeft() )
            {
                ComputerPlayer auto = new ComputerPlayer(myGrid);
                myGrid.get(new Location(locPiece.getRow()-1, locPiece.getCol()-1)).removeSelf();
                (new KingRed()).addSelf(myGrid, new Location(locPiece.getRow()-2, locPiece.getCol()-2));
                removeSelf();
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
                (new KingRed()).addSelf(myGrid, new Location(locPiece.getRow()-1, locPiece.getCol()+1));
                removeSelf();   
                auto.randomAction();
            }
            if ( canJumpRight() )
            {
                ComputerPlayer auto = new ComputerPlayer(myGrid);
                myGrid.get(new Location(locPiece.getRow()-1, locPiece.getCol()+1)).removeSelf();
                (new KingRed()).addSelf(myGrid, new Location(locPiece.getRow()-2, locPiece.getCol()+2));
                removeSelf();
                auto.randomAction();
            }
            else
            {
                (new JOptionPane()).showMessageDialog(null, "That move is not possible", "Move Not Possible", JOptionPane.ERROR_MESSAGE);
            }
        }
        catch (NullPointerException e)
        {

        }        
    }
    
    public void actBackLeft()
    {
        try
        {
            if ( canMoveBackLeft() )
            {
                ComputerPlayer auto = new ComputerPlayer(myGrid);
                (new KingRed()).addSelf(myGrid, new Location(locPiece.getRow()+1, locPiece.getCol()-1));
                removeSelf();  
                auto.randomAction();
            }
            if ( canJumpBackLeft() )
            {
                ComputerPlayer auto = new ComputerPlayer(myGrid);
                myGrid.get(new Location(locPiece.getRow()+1, locPiece.getCol()-1)).removeSelf();
                (new KingRed()).addSelf(myGrid, new Location(locPiece.getRow()+2, locPiece.getCol()-2));
                removeSelf();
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
    
    public void actBackRight()
    {
        try
        {
            if ( canMoveBackRight() )
            {
                ComputerPlayer auto = new ComputerPlayer(myGrid);
                (new KingRed()).addSelf(myGrid, new Location(locPiece.getRow()+1, locPiece.getCol()+1));
                removeSelf();
                auto.randomAction();
            }
            if ( canJumpBackRight() )
            {
                ComputerPlayer auto = new ComputerPlayer(myGrid);
                myGrid.get(new Location(locPiece.getRow()+1, locPiece.getCol()+1)).removeSelf();
                (new KingRed()).addSelf(myGrid, new Location(locPiece.getRow()+2, locPiece.getCol()+2));
                removeSelf();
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
        return 2;
    }
}