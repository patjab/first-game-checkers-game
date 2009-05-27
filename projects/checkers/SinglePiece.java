package projects.checkers;

import javax.swing.*;

public abstract class SinglePiece implements CheckerPiece
{
    protected Board<CheckerPiece> myGrid;
    protected Location locPiece;

    public SinglePiece()
    {
        locPiece = null;
        myGrid = null;
    }
    
    public Location getLocation()
    {
        return locPiece;
    }
    
    public void addSelf(Board<CheckerPiece> b, Location loc)
    {
        if (myGrid != null)
        { throw new IllegalStateException("This piece is already on the board."); }

        CheckerPiece cp = (CheckerPiece) b.get(loc);
        
        if (cp != null)
        { cp.removeSelf(); }
        
        b.put(loc, this);
        myGrid = b;
        locPiece = loc;
    }
    
    public void removeSelf()
    {
        if (myGrid == null)
        { throw new IllegalStateException("This piece was not added correctly."); }
            
        if (myGrid.get(locPiece) != this)
        { throw new IllegalStateException("The grid contains a different actor at location " + locPiece + "."); }

        myGrid.remove(locPiece);
        myGrid = null;
        locPiece = null;
    }    
    
    public abstract void actLeft();
    public abstract void actRight();
    public void actBackLeft() { (new JOptionPane()).showMessageDialog(null, "You cannot move backwards without a King piece.", "Move Not Possible", JOptionPane.ERROR_MESSAGE); }
    public void actBackRight() { (new JOptionPane()).showMessageDialog(null, "You cannot move backwards without a King piece.", "Move Not Possible", JOptionPane.ERROR_MESSAGE); }
    
    public abstract boolean canMoveLeft();
    public abstract boolean canMoveRight();
    public boolean canMoveBackLeft() { return false; }
    public boolean canMoveBackRight() { return false; }
    
    public abstract boolean canJumpLeft();
    public abstract boolean canJumpRight();
    public boolean canJumpBackLeft() { return false; }
    public boolean canJumpBackRight() { return false; }
    
    public Board<CheckerPiece> getGrid()
    {
        return myGrid;
    }
    
    public abstract int getPieceType();
    
    public abstract boolean canMakeKing();
    public abstract void makeKing();
}
