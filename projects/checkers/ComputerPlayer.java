package projects.checkers;

import java.util.*;
import javax.swing.*;

public class ComputerPlayer
{
    private Board<CheckerPiece> myBoard;
    private World<CheckerPiece> myWorld = GameRunner.world;
    
    public ComputerPlayer(Board<CheckerPiece> b)
    {
        myBoard = b;
    }
    
    public Location randomLocation()
    {
        Map<Integer, Location> coordinate = new HashMap<Integer, Location>();
        Iterator<Location> it = myBoard.getBlackOccupiedLocations().iterator();
        
        int i = -1;
        
        while ( it.hasNext() )
        {
            i++;
            coordinate.put(new Integer(i), it.next());
        }
        
        Integer rand = new Integer((int) (Math.random()*i));
        
        return coordinate.get(rand);
    }
    
    public void randomAction()
    {
        Location loc = randomLocation();
        CheckerPiece cp = myBoard.get(loc);
        
        if ( cp.canMoveLeft() || cp.canJumpLeft() ) { cp.actLeft(); myWorld.setMessage("Black piece at (" + loc.getRow() + ", " + loc.getCol() + ") " + "was moved forwards left.");}
        else if ( cp.canMoveRight() || cp.canJumpRight() ) { cp.actRight(); myWorld.setMessage("Black piece at (" + loc.getRow() + ", " + loc.getCol() + ") " + "was moved forwards right.");}
        else if ( cp.canMoveBackLeft() || cp.canJumpBackLeft() ) { cp.actBackLeft(); myWorld.setMessage("Black piece at (" + loc.getRow() + ", " + loc.getCol() + ") " + "was moved backwards left.");}
        else if ( cp.canMoveBackRight() || cp.canJumpBackRight() ) { cp.actBackRight(); myWorld.setMessage("Black piece at (" + loc.getRow() + ", " + loc.getCol() + ") " + "was moved backwards right.");}
        else { randomAction(); }
        
        if ( myBoard.getRedOccupiedLocations().size() == 0 )
        {
            (new JOptionPane()).showMessageDialog(null, "You lost! Better luck next time.", "Loser", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
