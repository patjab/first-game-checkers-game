package projects.checkers;

public abstract class KingPiece implements CheckerPiece
{
    protected Board<CheckerPiece> myGrid;
    protected Location locPiece;

    public KingPiece()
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
    public abstract void actBackLeft();
    public abstract void actBackRight();
    
    public abstract boolean canMoveLeft();
    public abstract boolean canMoveRight();
    public abstract boolean canMoveBackLeft();
    public abstract boolean canMoveBackRight();
    
    public abstract boolean canJumpLeft();
    public abstract boolean canJumpRight();
    public abstract boolean canJumpBackLeft();
    public abstract boolean canJumpBackRight();
    
    public Board<CheckerPiece> getGrid()
    {
        return myGrid;
    }
    
    public abstract int getPieceType();
}