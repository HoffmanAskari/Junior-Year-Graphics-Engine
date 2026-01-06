import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;


public class DropdownMenu extends JPanel {

    private JComboBox<String> comboBox;
    private DrawingPanel drawingPanel; // Reference to the DrawingPanel

    public DropdownMenu(DrawingPanel drawingPanel) throws FileNotFoundException {
        this.drawingPanel = drawingPanel;

        // Create the JComboBox (drop-down menu)
        String[] options = {"Sphere", "Heart", "Teapot"};
        comboBox = new JComboBox<>(options);

        // Add an ActionListener to the JComboBox
        comboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get the selected item
                String selectedItem = (String) comboBox.getSelectedItem();
                // Handle the selection
                handleSelection(selectedItem);
            }
        });

        // Add the JComboBox to this panel
        add(comboBox);
    }

    int counter = 0;
    int counter1 = 0;
    int counter2 = 0;

    // Method to handle the selected item
    private void handleSelection(String selectedItem) {

        Mesh givenMesh;

        // Modify a variable in the DrawingPanel based on the selection
        switch (selectedItem) {
            case "Sphere":
                drawingPanel.setShape(definitions.sphere);
                if(counter1 == 0) {
                    givenMesh = definitions.sphere;
                    drawingPanel.setShape(givenMesh); // Assuming there's a setShape method

                    float n = (float) getHeight() / 2;
                    float m = (float) getWidth() / 2;
                    givenMesh.translate(m, n, 0, givenMesh);

                    givenMesh.scale((float) 0.012, givenMesh);
                    givenMesh.translate((float) 0, 0, (float) 0, givenMesh);

                    givenMesh.rotateX((float) Math.toRadians(260), givenMesh, 0, 0, 0);
                    givenMesh.translate(400, 0, 0, givenMesh);
                    givenMesh.translate(0, 500, 0, givenMesh);
                    counter1++;
                }
                break;
            case "Heart":
                drawingPanel.setShape(definitions.heart);
                if(counter1 == 0) {
                    givenMesh = definitions.heart;
                    drawingPanel.setShape(givenMesh); // Assuming there's a setShape method

                    float n = (float) getHeight() / 2;
                    float m = (float) getWidth() / 2;
                    givenMesh.translate(m, n, 0, givenMesh);

                    givenMesh.scale((float) 0.012, givenMesh);
                    givenMesh.translate((float) 0, 0, (float) 0, givenMesh);

                    givenMesh.rotateX((float) Math.toRadians(260), givenMesh, 0, 0, 0);
                    givenMesh.translate(400, 100, 0, givenMesh);
                    givenMesh.translate(0, 300, 0, givenMesh);
                    counter1++;
                }

                break;

            case "Teapot":
                drawingPanel.setShape(definitions.teapot);
                if(counter2 == 0) {
                    givenMesh = definitions.teapot;
                    drawingPanel.setShape(givenMesh); // Assuming there's a setShape method

                    float n = (float) getHeight() / 2;
                    float m = (float) getWidth() / 2;
                    givenMesh.translate(m, n, 0, givenMesh);

                    givenMesh.scale((float) 0.01, givenMesh);
                    givenMesh.translate((float) 0, 0, (float) 0, givenMesh);

                    givenMesh.rotateX((float) Math.toRadians(260), givenMesh, 0, 0, 0);
                    givenMesh.translate(400, 0, 0, givenMesh);
                    givenMesh.translate(0, 525, 0, givenMesh);
                    counter2++;
                }
                break;
            default:
                System.out.println("Unknown selection");
                break;
        }
        drawingPanel.repaint(); // Redraw the panel to reflect changes
    }
}
