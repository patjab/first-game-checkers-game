package projects.checkers;

public class SpaceFiller implements CheckerPiece
{
    private Board<CheckerPiece> myGrid;
    private Location locPiece;
    
    public SpaceFiller()
    {
        locPiece = null;
        myGrid = null;
    }
    
    public Location getLocation() { return locPiece; }
    public boolean canMoveLeft() { return false; }
    public boolean canMoveRight() { return false; }
    public boolean canMoveBackLeft() { return false; }
    public boolean canMoveBackRight() { return false; }
    public boolean canJumpLeft() { return false; }
    public boolean canJumpRight() { return false; }
    public boolean canJumpBackLeft() { return false; }
    public boolean canJumpBackRight() { return false; }
    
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
    
    public void actLeft() { }
    public void actRight() { }
    public void actBackLeft() { }
    public void actBackRight() { }
    public Board<CheckerPiece> getGrid() { return myGrid; }
    
    public int getPieceType()
    {
        return 4;
    }
}
