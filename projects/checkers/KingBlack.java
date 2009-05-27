package projects.checkers;

import javax.swing.*;

public class KingBlack extends KingPiece
{
  public KingBlack()
    {
        super();
    }
    
    public boolean canMoveLeft()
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
    
    public boolean canMoveRight()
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

    public boolean canMoveBackLeft()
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
    
    public boolean canMoveBackRight()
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
    
    public boolean canJumpLeft()
    {
        Location oneLeft = new Location(locPiece.getRow()+1, locPiece.getCol()+1);
        Location twoLeft = new Location(locPiece.getRow()+2, locPiece.getCol()+2);

        try
        {
            if ( (myGrid.get(oneLeft).getPieceType()%2 == 0) && (myGrid.get(twoLeft) == null) )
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
        Location oneRight = new Location(locPiece.getRow()+1, locPiece.getCol()-1);
        Location twoRight = new Location(locPiece.getRow()+2, locPiece.getCol()-2);
        
        try
        {
            if ( (myGrid.get(oneRight).getPieceType()%2 == 0) && (myGrid.get(twoRight) == null) )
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
        Location oneLeft = new Location(locPiece.getRow()-1, locPiece.getCol()+1);
        Location twoLeft = new Location(locPiece.getRow()-2, locPiece.getCol()+2);

        try
        {
            if ( (myGrid.get(oneLeft).getPieceType()%2 == 0) && (myGrid.get(twoLeft) == null) )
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
        Location oneRight = new Location(locPiece.getRow()-1, locPiece.getCol()-1);
        Location twoRight = new Location(locPiece.getRow()-2, locPiece.getCol()-2);
        
        try
        {
            if ( (myGrid.get(oneRight).getPieceType()%2 == 0) && (myGrid.get(twoRight) == null) )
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
                (new KingBlack()).addSelf(myGrid, new Location(locPiece.getRow()+1, locPiece.getCol()+1));
                removeSelf();             
            }
            if ( canJumpLeft() )
            {
                myGrid.get(new Location(locPiece.getRow()+1, locPiece.getCol()+1)).removeSelf();
                (new KingBlack()).addSelf(myGrid, new Location(locPiece.getRow()+2, locPiece.getCol()+2));
                removeSelf();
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
                (new KingBlack()).addSelf(myGrid, new Location(locPiece.getRow()+1, locPiece.getCol()-1));
                removeSelf();             
            }
            if ( canJumpRight() )
            {
                myGrid.get(new Location(locPiece.getRow()+1, locPiece.getCol()-1)).removeSelf();
                (new KingBlack()).addSelf(myGrid, new Location(locPiece.getRow()+2, locPiece.getCol()-2));
                removeSelf();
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

    public void actBackLeft()
    {
        try
        {
            if ( canMoveBackLeft() )
            {
                (new KingBlack()).addSelf(myGrid, new Location(locPiece.getRow()-1, locPiece.getCol()+1));
                removeSelf();             
            }
            if ( canJumpBackLeft() )
            {
                myGrid.get(new Location(locPiece.getRow()-1, locPiece.getCol()+1)).removeSelf();
                (new KingBlack()).addSelf(myGrid, new Location(locPiece.getRow()-2, locPiece.getCol()+2));
                removeSelf();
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
                (new KingBlack()).addSelf(myGrid, new Location(locPiece.getRow()-1, locPiece.getCol()-1));
                removeSelf();             
            }
            if ( canJumpBackRight() )
            {
                myGrid.get(new Location(locPiece.getRow()-1, locPiece.getCol()-1)).removeSelf();
                (new KingBlack()).addSelf(myGrid, new Location(locPiece.getRow()-2, locPiece.getCol()-2));
                removeSelf();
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
        return 3;
    }
}
