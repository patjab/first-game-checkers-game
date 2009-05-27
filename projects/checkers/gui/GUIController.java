/* 
 * AP(r) Computer Science GridWorld Case Study:
 * Copyright(c) 2002-2006 College Entrance Examination Board 
 * (http://www.collegeboard.com).
 *
 * This code is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation.
 *
 * This code is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * @author Julie Zelenski
 * @author Cay Horstmann
 */

package projects.checkers.gui;

import projects.checkers.*;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.lang.reflect.Modifier;
import java.util.Comparator;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.TreeSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;

import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.*;

/**
 * The GUIController controls the behavior in a WorldFrame. <br />
 * This code is not tested on the AP CS A and AB exams. It contains GUI
 * implementation details that are not intended to be understood by AP CS
 * students.
 */

public class GUIController<T>
{
    public static final int INDEFINITE = 0, FIXED_STEPS = 1, PROMPT_STEPS = 2;

    private static final int MIN_DELAY_MSECS = 10, MAX_DELAY_MSECS = 1000;
    private static final int INITIAL_DELAY = MIN_DELAY_MSECS
            + (MAX_DELAY_MSECS - MIN_DELAY_MSECS) / 2;

    private Timer timer;
    private JButton resetButton, suggestButton, newLevelButton;
    private JComponent controlPanel;
    private GridPanel display;
    private WorldFrame<T> parentFrame;
    private int numStepsToRun, numStepsSoFar;
    private ResourceBundle resources;
    private DisplayMap displayMap;
    private boolean running;
    private Set<Class> occupantClasses;

    /**
     * Creates a new controller tied to the specified display and gui
     * frame.
     * @param parent the frame for the world window
     * @param disp the panel that displays the grid
     * @param displayMap the map for occupant displays
     * @param res the resource bundle for message display
     */
    public GUIController(WorldFrame<T> parent, GridPanel disp,
            DisplayMap displayMap, ResourceBundle res)
    {
        resources = res;
        display = disp;
        parentFrame = parent;
        this.displayMap = displayMap;
        makeControls();

        occupantClasses = new TreeSet<Class>(new Comparator<Class>()
        {
            public int compare(Class a, Class b)
            {
                return a.getName().compareTo(b.getName());
            }
        });

        World<T> world = parentFrame.getWorld();
        Board<T> gr = world.getBoard();
        for (Location loc : gr.getOccupiedLocations())
            addOccupant(gr.get(loc));
        for (String name : world.getOccupantClasses())
            try
            {
                occupantClasses.add(Class.forName(name));
            }
            catch (Exception ex)
            {
                ex.printStackTrace();
            }

        timer = new Timer(INITIAL_DELAY, new ActionListener()
        {
            public void actionPerformed(ActionEvent evt)
            {
                suggest();
            }
        });

        display.addMouseListener(new MouseAdapter()
        {
            public void mousePressed(MouseEvent evt)
            {
                Board<T> gr = parentFrame.getWorld().getBoard();
                Location loc = display.locationForPoint(evt.getPoint());
                if (loc != null && gr.isValid(loc) && !isRunning())
                {
                    display.setCurrentLocation(loc);
                    locationClicked();
                }
            }
        });
        //newLevel();
    }

    /**
     * Advances the world one step.
     */
    public void suggest()
    {
        ArrayList<Location> occLoc = parentFrame.getWorld().getBoard().getRedOccupiedLocations();
        ArrayList<Location> moveable = new ArrayList<Location>();
        
        Iterator<Location> it = occLoc.iterator();
        
        while ( it.hasNext() )
        {
            Location curr = it.next();
            
            boolean Left = ( (CheckerPiece) parentFrame.getWorld().getBoard().get(curr)).canMoveLeft();
            boolean Right = ( (CheckerPiece) parentFrame.getWorld().getBoard().get(curr)).canMoveRight();
            boolean BLeft = ( (CheckerPiece) parentFrame.getWorld().getBoard().get(curr)).canMoveBackLeft();
            boolean BRight = ( (CheckerPiece) parentFrame.getWorld().getBoard().get(curr)).canMoveBackRight();
            boolean JLeft = ( (CheckerPiece) parentFrame.getWorld().getBoard().get(curr)).canJumpLeft();
            boolean JRight = ( (CheckerPiece) parentFrame.getWorld().getBoard().get(curr)).canJumpRight();
            boolean JBLeft = ( (CheckerPiece) parentFrame.getWorld().getBoard().get(curr)).canJumpBackLeft();
            boolean JBRight = ( (CheckerPiece) parentFrame.getWorld().getBoard().get(curr)).canJumpBackRight();
            
            boolean total = ( Left || Right || BLeft || BRight || JLeft || JRight || JBLeft || JBRight );
            
            if ( total )
            {
                moveable.add(curr);
            }
        }
        
        Location random = moveable.get((int) (Math.random()*moveable.size()));
        CheckerPiece randCP = (CheckerPiece) (parentFrame.getWorld().getBoard().get(random));
        
        try
        {
            if ( randCP.canMoveLeft() || randCP.canJumpLeft() ) { randCP.actLeft(); }
            if ( randCP.canMoveRight() || randCP.canJumpRight() ) { randCP.actRight(); }
            if ( randCP.canMoveBackLeft() || randCP.canJumpBackLeft() ) { randCP.actBackLeft(); }
            if ( randCP.canMoveBackRight() || randCP.canJumpBackRight() ) { randCP.actBackRight(); }
        }
        catch(NullPointerException e) { }
        
        parentFrame.getWorld().setMessage("Red piece at location (" + random.getRow() + ", " + random.getCol() + ") was moved.");
    }

    private void addOccupant(T occupant)
    {
        Class cl = occupant.getClass();
        do
        {
            if ((cl.getModifiers() & Modifier.ABSTRACT) == 0)
                occupantClasses.add(cl);
            cl = cl.getSuperclass();
        }
        while (cl != Object.class);
    }

    /**
     * Starts a timer to repeatedly carry out steps at the speed currently
     * indicated by the speed slider up Depending on the run option, it will
     * either carry out steps for some fixed number or indefinitely
     * until stopped.
     */
    public void reset()
    {
        ArrayList<Location> occLocs = parentFrame.getWorld().getBoard().getOccupiedLocations();
        Iterator<Location> it = occLocs.iterator();
        
        while ( it.hasNext() )
        {
            parentFrame.getWorld().getBoard().remove(it.next());
        }
        
        Board<CheckerPiece> grd = (Board<CheckerPiece>) parentFrame.getWorld().getBoard();
        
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
        
        parentFrame.getWorld().setMessage("Click on a checker piece to move.");
    }

    /**
     * Stops any existing timer currently carrying out steps.
     */
    public void newLevel()
    {
        ArrayList<Location> occLocs = parentFrame.getWorld().getBoard().getOccupiedLocations();
        Iterator<Location> it = occLocs.iterator();
        
        while ( it.hasNext() )
        {
            parentFrame.getWorld().getBoard().remove(it.next());
        }
        
        Board<CheckerPiece> grd = (Board<CheckerPiece>) parentFrame.getWorld().getBoard();
        
        for ( int k = 2; k < 7; k+=2 ) { (new KingRed()).addSelf(grd, new Location(3, k)); }
        
        for ( int a = 1; a < 8; a+=2 ) { (new SingleBlack()).addSelf(grd, new Location(0, a)); }
        for ( int b = 2; b < 5; b+=2 ) { (new SingleBlack()).addSelf(grd, new Location(b, 1)); (new SingleBlack()).addSelf(grd, new Location(b, 7)); }
        for ( int c = 1; c < 8; c+=2 ) { (new SingleBlack()).addSelf(grd, new Location(6, c)); }  
        
        for ( int x = 0; x < 8; x+=2 )
            for ( int y = 0; y < 8; y+=2 ) { (new SpaceFiller()).addSelf(grd, new Location(x, y)); } 
        
        for ( int x = 1; x < 8; x+=2 )
            for ( int y = 1; y < 8; y+=2 ) { (new SpaceFiller()).addSelf(grd, new Location(x, y)); }
        
        parentFrame.getWorld().setMessage("Click on a red checker piece to move.");
    }

    public boolean isRunning()
    {
        return running;
    }
    
    public void run()
    {

    }

    /**
     * Builds the panel with the various controls (buttons and
     * slider).
     */
    private void makeControls()
    {
        controlPanel = new JPanel();
        resetButton = new JButton("New Game");
        suggestButton = new JButton("Move Random");
        newLevelButton = new JButton("New Level");
        
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.X_AXIS));
        controlPanel.setBorder(BorderFactory.createEtchedBorder());
        
        Dimension spacer = new Dimension(5, resetButton.getPreferredSize().height + 10);
        
        controlPanel.add(Box.createRigidArea(spacer));

        controlPanel.add(resetButton);
        controlPanel.add(Box.createRigidArea(spacer));
        controlPanel.add(suggestButton);
        controlPanel.add(Box.createRigidArea(spacer));
        controlPanel.add(newLevelButton);
        suggestButton.setEnabled(true);
        resetButton.setEnabled(true);
        newLevelButton.setEnabled(true);

        resetButton.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                reset();
            }
        });
        suggestButton.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                suggest();
            }
        });
        newLevelButton.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                newLevel();
            }
        });
    }
    
    /**
     * Returns the panel containing the controls.
     * @return the control panel
     */
    public JComponent controlPanel()
    {
        return controlPanel;
    }

    /**
     * Callback on mousePressed when editing a grid.
     */
    private void locationClicked()
    {
        World<T> world = parentFrame.getWorld();
        Location loc = display.getCurrentLocation();
        if (loc != null && !world.locationClicked(loc))
            editLocation();
        parentFrame.repaint();
    }

    /**
     * Edits the contents of the current location, by displaying the constructor
     * or method menu.
     */
    public void editLocation()
    {
        World<T> world = parentFrame.getWorld();

        Location loc = display.getCurrentLocation();
        if (loc != null)
        {
            T occupant = world.getBoard().get(loc);
            if (occupant == null)
            {
                MenuMaker<T> maker = new MenuMaker<T>(parentFrame, resources,
                        displayMap);
                JPopupMenu popup = maker.makeConstructorMenu(occupantClasses,
                        loc);
                Point p = display.pointForLocation(loc);
                popup.show(display, p.x, p.y);
            }
            else
            {
                MenuMaker<T> maker = new MenuMaker<T>(parentFrame, resources,
                        displayMap);
                JPopupMenu popup = maker.makeMethodMenu(occupant, loc);
                Point p = display.pointForLocation(loc);
                popup.show(display, p.x, p.y);
            }
        }
        parentFrame.repaint();
    }

    /**
     * Edits the contents of the current location, by displaying the constructor
     * or method menu.
     */
    public void deleteLocation()
    {
        World<T> world = parentFrame.getWorld();
        Location loc = display.getCurrentLocation();
        if (loc != null)
        {
            world.remove(loc);
            parentFrame.repaint();
        }
    }
}
