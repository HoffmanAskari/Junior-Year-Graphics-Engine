import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class toggleButtonWireframe extends JPanel {
    private boolean isToggled;
    private JButton toggleButtonWireframe;

    public toggleButtonWireframe(DrawingPanel drawingPanel) {
        isToggled = false;

        //create the button
        toggleButtonWireframe = new JButton("WIRE ON");

        //add an actionlistener to the button
        toggleButtonWireframe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //toggle the toggle value
                isToggled = !isToggled;

                //update the button's text based on the new value
                //inverted weirdly because I'm lazy
                if (isToggled) {
                    toggleButtonWireframe.setText("WIRE OFF");
                    drawingPanel.setDoDrawWire(false);
                } else {
                    toggleButtonWireframe.setText("WIRE ON");
                    drawingPanel.setDoDrawWire(true);
                }
            }
        });

        //add the button to the panel
        add(toggleButtonWireframe);
    }

    // method to get the current value of the boolean
    public boolean isToggled() {
        return isToggled;
    }
}