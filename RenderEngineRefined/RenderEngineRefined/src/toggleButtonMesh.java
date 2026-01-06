import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class toggleButtonMesh extends JPanel {
    private boolean isToggled;
    private JButton toggleButtonMesh;

    public toggleButtonMesh(DrawingPanel drawingPanel) {
        isToggled = false;

        //create the button w/ a default text
        toggleButtonMesh = new JButton("MESH ON");

        //add an actionlistener to the button
        toggleButtonMesh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //toggle the toggle value
                isToggled = !isToggled;

                //update the button's text based on the new value
                //inverted weirdly because I'm lazy
                if (isToggled) {
                    toggleButtonMesh.setText("MESH OFF");
                    drawingPanel.setDoDrawRaster(false);
                } else {
                    toggleButtonMesh.setText("MESH ON");
                    drawingPanel.setDoDrawRaster(true);
                }

            }
        });

        //add the button to the panel
        add(toggleButtonMesh);
    }

    //method to get the current value of the boolean
    public boolean isToggled() {
        return isToggled;
    }
}