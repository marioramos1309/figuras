/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.figuraspolimorfismo;

/**
 *
 * @author Mario Ramos
 */

import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JPanel;


public class PanelFigura extends JPanel {

    private String figura = "";

    public PanelFigura() {
        setPreferredSize(new Dimension(200, 180));
    }

    public void setFigura(String figura) {
        this.figura = figura;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (figura.equals("Círculo")) {

            g.drawOval(40, 20, 120, 120);
            g.drawString("Círculo", 75, 160);

        } else if (figura.equals("Rectángulo")) {

            g.drawRect(30, 40, 140, 80);
            g.drawString("Rectángulo", 60, 140);

        } else{
            // No dibuja ninguna figura
        
        }
    }
}