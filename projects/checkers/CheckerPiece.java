package projects.checkers;

public interface CheckerPiece
{
    /**
     * Returns the Location of the Piece.
     */
    Location getLocation();

    /**
     * Returns if the Piece can move left forwards
     */
    boolean canMoveLeft();
    
    /**
     * Returns if the Piece can move right forwards
     */
    boolean canMoveRight();
    
    /**
     * Returns if the Piece can move left backwards
     */
    boolean canMoveBackLeft();
    
    /**
     * Returns if the Piece can move right backwards
     */
    boolean canMoveBackRight();
    
    /**
     * Returns if the Piece can jump left forwards
     */
    boolean canJumpLeft();
    
    /**
     * Returns if the Piece an jump right forwards
     */
    boolean canJumpRight();
    
    /**
     * Returns if the Piece can jump left backwards
     */
    boolean canJumpBackLeft();
    
    /**
     * Returns if the Piece an jump right backwards
     */
    boolean canJumpBackRight();    
    
    /**
     * Adds the Piece to the Board.
     */
    void addSelf(Board<CheckerPiece> b, Location loc);

    /**
     * Removes the Piece from the Board.
     */
    void removeSelf();
    
    /**
     * Moves or Jumps the Piece to the left forwards.
     */
    void actLeft();
    
    /**
     * Moves or Jumps the Piece to the right forwards.
     */
    void actRight();
    
    /**
     * Moves or Jumps the Piece to the left backwards.
     */
    void actBackLeft();
    
    /**
     * Moves or Jumps the Piece to the right backwards.
     */
    void actBackRight();
    
    /**
     * Returns the Board the Piece is located in
     */
    Board<CheckerPiece> getGrid();

    /**
     * Identifies the type of Piece
     */
    int getPieceType();
}
