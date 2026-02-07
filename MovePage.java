/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package movingwindow;

/**
 *
 * @author hp
 */
import javax.swing.*;
import java.awt.*;

public class MovePage 
{
    //Define GUI Components
    JFrame fr;
    JButton up,down,left,right;
    BtnHandler hnd;
    
    // Constructor
    public MovePage()
    {
        initPage();
    }
    
    
    // Initializing GUI
    public void initPage()
    {
        
        fr = new JFrame ();
        Container c = fr.getContentPane();
        c.setLayout(new FlowLayout());
        
        
        up=new JButton("UP");
        down=new JButton("DOWN");
        left= new JButton("LEFT");
        right= new JButton("RIGHT");
        
        // attaching event handler
        up.addActionListener(new BtnHandler(fr));
        down.addActionListener(new BtnHandler(fr));
        left.addActionListener(new BtnHandler(fr));
        right.addActionListener(new BtnHandler(fr));
        
        c.add(up);
        c.add(right);
        c.add(down);
        c.add(left);
        
        
        
        // setting window style
        fr.setTitle("Moving Simulator Window");
        fr.setSize(300, 200);
        fr.setLocationRelativeTo(null);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.setVisible(true);
    }

    
}
