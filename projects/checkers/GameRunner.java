package projects.checkers;

import java.awt.Color;

public class GameRunner
{
    public static Board<CheckerPiece> grd = new Board<CheckerPiece>(8,8);
    public static World<CheckerPiece> world = new World<CheckerPiece>(grd);
    
    public static void main(String[] args)
    {
        for ( int i = 0; i < 8; i+=2 ) { (new SingleRed()).addSelf(grd, new Location(7, i)); }
        for ( int j = 1; j < 8; j+=2 ) { (new SingleRed()).addSelf(grd, new Location(6, j)); }
        for ( int k = 0; k < 8; k+=2 ) { (new SingleRed()).addSelf(grd, new Location(5, k)); }
        
        for ( int a = 1; a < 8; a+=2 ) { (new SingleBlack()).addSelf(grd, new Location(0, a)); }
        for ( int b = 0; b < 8; b+=2 ) { (new SingleBlack()).addSelf(grd, new Location(1, b)); }
        for ( int c = 1; c < 8; c+=2 ) { (new SingleBlack()).addSelf(grd, new Location(2, c)); }   
        
        for ( int x = 0; x < 8; x+=2 )
            for ( int y = 0; y < 8; y+=2 ) { (new SpaceFiller()).addSelf(grd, new Location(x, y)); } 
        
        for ( int x = 1; x < 8; x+=2 )
            for ( int y = 1; y < 8; y+=2 ) { (new SpaceFiller()).addSelf(grd, new Location(x, y)); } 
        
        world.show();
    }
}
