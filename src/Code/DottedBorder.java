/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author afker
 */
package Code;

import java.awt.*;
import javax.swing.border.AbstractBorder;

public class DottedBorder extends AbstractBorder {
    private final Color color;
    private final float[] dashPattern = {6f, 4f}; // Longer dashes, small gap

    public DottedBorder(Color color) {
        this.color = color;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(color);

        // Thicker stroke + rounded caps + rounded joins
        Stroke dashed = new BasicStroke(
            1f,                             // thickness
            BasicStroke.CAP_ROUND,           // rounded ends
            BasicStroke.CAP_ROUND,          // rounded corners
            1.0f,
            dashPattern,
            0
        );

        g2.setStroke(dashed);

        // Add some padding for nicer visual appearance
        int arc = 10; // for rounded rectangle corners
        g2.drawRoundRect(x + 2, y + 2, width - 5, height - 5, arc, arc);

        g2.dispose();
    }

    // Paint the panel's background with rounded corners
    
    //@Override
    public void paintBorderAndBackground(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2 = (Graphics2D) g.create();

        // Set background color if the panel has one
        Color bgColor = c.getBackground();
        g2.setColor(bgColor);
        
        int arc = 10; // Radius for rounded corners

        // Fill the background with rounded corners
        g2.fillRoundRect(x, y, width, height, arc, arc);
        
        // Now paint the border on top
        paintBorder(c, g, x, y, width, height);

        g2.dispose();
    }
}