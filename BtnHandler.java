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
import java.awt.event.*;

public class BtnHandler implements ActionListener {
    
    JFrame fr;
    
    public BtnHandler(JFrame fr)
    {
        this.fr=fr;
    }
    
    @Override
    public void actionPerformed(ActionEvent e)
    {
        JButton btn= (JButton) e.getSource();
        if(btn.getText().equals("UP"))
        {
            fr.setLocation(fr.getLocation().x, fr.getLocation().y-10);
        }
        else if(btn.getText().equals("DOWN"))
        {
            fr.setLocation(fr.getLocation().x, fr.getLocation().y+10);
        }
        else if(btn.getText().equals("LEFT"))
        {
            fr.setLocation(fr.getLocation().x-10, fr.getLocation().y);
        }
        else
        {
            fr.setLocation(fr.getLocation().x+10, fr.getLocation().y);
        }
            
    }
    
}
