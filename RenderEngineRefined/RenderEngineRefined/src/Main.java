import javax.swing.*;
import java.io.FileNotFoundException;
import java.awt.BorderLayout;

public class Main extends JFrame {

    public Main() throws FileNotFoundException {
        setTitle("Rendering");
        setSize(800, 800);
        setLayout(new BorderLayout()); // Use BorderLayout to organize components

        //create the drawing panel
        DrawingPanel drawingPanel = new DrawingPanel();

        //create the dropdown menu panel
        DropdownMenu dropdownMenu = new DropdownMenu(drawingPanel);

        //toggle buttons !!!
        toggleButtonWireframe toggleButtonWireframe = new toggleButtonWireframe(drawingPanel);
        toggleButtonMesh toggleButtonMesh = new toggleButtonMesh(drawingPanel);

        toggleButtonMesh.setBounds(10, 500, 150, 30); // Set custom position and size for the button
        toggleButtonWireframe.setBounds(10, 500, 150, 30); // Set custom position and size for the button
        drawingPanel.add(toggleButtonMesh);
        drawingPanel.add(toggleButtonWireframe);

        //add teh dropdown menu panel and drawing panel to the main frame
        add(drawingPanel, BorderLayout.CENTER);
        add(dropdownMenu, BorderLayout.NORTH);


        //make the frame visible
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) throws FileNotFoundException {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    new Main();
                } catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }
}
