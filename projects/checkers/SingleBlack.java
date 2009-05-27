package projects.checkers;

import javax.swing.*;

public class SingleBlack extends SinglePiece
{
    public SingleBlack()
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
    
    public void actLeft()
    {
        try
        {
            if ( canMoveLeft() )
            {
                SingleBlack temp = new SingleBlack();
                temp.addSelf(myGrid, new Location(locPiece.getRow()+1, locPiece.getCol()+1));
                removeSelf();
                if ( temp.canMakeKing() ) { temp.makeKing(); }
            }
            if ( canJumpLeft() )
            {
                myGrid.get(new Location(locPiece.getRow()+1, locPiece.getCol()+1)).removeSelf();
                SingleBlack temp = new SingleBlack();
                temp.addSelf(myGrid, new Location(locPiece.getRow()+2, locPiece.getCol()+2));
                removeSelf();
                if ( temp.canMakeKing() ) { temp.makeKing(); }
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
                SingleBlack temp = new SingleBlack();
                temp.addSelf(myGrid, new Location(locPiece.getRow()+1, locPiece.getCol()-1));
                removeSelf();
                if ( temp.canMakeKing() ) { temp.makeKing(); }
            }
            if ( canJumpRight() )
            {
                myGrid.get(new Location(locPiece.getRow()+1, locPiece.getCol()-1)).removeSelf();
                SingleBlack temp = new SingleBlack();
                temp.addSelf(myGrid, new Location(locPiece.getRow()+2, locPiece.getCol()-2));
                removeSelf();
                if ( temp.canMakeKing() ) { temp.makeKing(); }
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
        return 1;
    }
    
    public boolean canMakeKing() 
    {
        if ( locPiece.getRow() == 7 )
            return true;
        return false;
    }
    
    public void makeKing()
    {
        (new KingBlack()).addSelf(myGrid, locPiece);
    }
}