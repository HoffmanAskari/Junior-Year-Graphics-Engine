import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;

public class DrawingPanel extends JPanel implements ActionListener {

    private Color currentCol;
    private int points;
    int curTime = 0;
    int delay = 40;

    boolean doDrawRaster = true;
    boolean doDrawWire = true;


    int updateDelay = 1000/60;
    Mesh meshOfChoice = definitions.sphere;


    public boolean getDoDrawRaster() {
        return doDrawRaster;
    }

    public void setDoDrawRaster(boolean doDrawRaster) {
        this.doDrawRaster = doDrawRaster;
    }

    public boolean getDoDrawWire() {
        return doDrawWire;
    }

    public void setDoDrawWire(boolean doDrawMesh) {
        this.doDrawWire = doDrawMesh;
    }


    public void setShape(Mesh mesh) {
        meshOfChoice = mesh;
    }

    public DrawingPanel() throws FileNotFoundException {

        currentCol = Color.pink;

        Timer timer = new Timer(delay, this){};
        timer.start();

        //these do stuff to the mesh
        //just once though
        float n = (float) getHeight() /2;
        float m = (float) getWidth() /2;
        meshOfChoice.translate(m,n,0,meshOfChoice);

        meshOfChoice.scale((float)0.02, meshOfChoice);
        meshOfChoice.translate((float)0,0,(float)0,meshOfChoice);

        meshOfChoice.rotateX((float) Math.toRadians(260), meshOfChoice, 0,0, 0);
        meshOfChoice.translate(400,0,0,meshOfChoice);
        meshOfChoice.translate(0,300,0,meshOfChoice);

        timer = new Timer(updateDelay, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //heart.rotateX((float) Math.toRadians(70),heart,0,0,0);
                meshOfChoice.rotateY((float)Math.toRadians(1.5F), meshOfChoice, 400,300,0);
                meshOfChoice.translate(0,1.5F*(float)Math.sin((double) curTime / 100),0,meshOfChoice);
                repaint(); // Repaint the panel after updating
            }
        });
        timer.start(); // Start the timer
    }



    public void paintComponent(Graphics g) {

        g.setColor(Color.black);
        g.fillRect(0, 0, getWidth(), getHeight());

        try {

            if(doDrawRaster){
                drawRasterizedSolid(g, meshOfChoice, definitions.light);
            }
            if(doDrawWire) {
                drawMeshWireframe(g, meshOfChoice);
            }

        } catch (FileNotFoundException | InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        curTime+=delay/10;
        repaint();
    }

    //when passed a mesh, it gets drawn lol
    private void drawMeshWireframe(Graphics g, Mesh mesh) throws FileNotFoundException {

        //creates a 2d projected mesh from a 3d mesh
        ProjectedMesh pMesh = new ProjectedMesh(mesh, definitions.light, definitions.camera);

        //iterates over all the faces, and then each vertex in that face
        //draws all necessary lines

        for(int i = 0; i < pMesh.getProjectedFaces().size(); i++){

            //the three drawlines between all the three points
            //its a bit of a mess lol

            int p1X = (int) pMesh.getProjectedFaces().get(i).getP1().getxCoord();
            int p1Y = (int) pMesh.getProjectedFaces().get(i).getP1().getyCoord();
            int p2X = (int) pMesh.getProjectedFaces().get(i).getP2().getxCoord();
            int p2Y = (int) pMesh.getProjectedFaces().get(i).getP2().getyCoord();
            int p3X = (int) pMesh.getProjectedFaces().get(i).getP3().getxCoord();
            int p3Y = (int) pMesh.getProjectedFaces().get(i).getP3().getyCoord();

            g.setColor(Color.white);
            g.drawLine(p1X, p1Y, p2X, p2Y);
            g.drawLine(p1X, p1Y, p3X, p3Y);
            g.drawLine(p2X, p2Y, p3X, p3Y);

        }
    }

    private void drawRasterizedSolid(Graphics g, Mesh mesh, Light light) throws FileNotFoundException, InterruptedException {

        //turns the arraylist of faces into an array of faces
        Face[] facesArray = mesh.getFaces().toArray(new Face[0]);
        //sorts them
        //the camera object is degenerate; it is just here for later use and implementation
        Sorting.sort(facesArray, definitions.camera);
        //turns them all back into an arraylist

        for (Face face : facesArray) {
            face.determineFaceColor(light);
        }

        ArrayList<Face> facesList = new ArrayList<>(Arrays.asList(facesArray));

        //sets the faces list to a sorted array of faces by distance to camera
        mesh.setFaces(facesList);

        //creates a buncha projected faces from the regular faces
        ProjectedMesh pMesh = new ProjectedMesh(mesh, light, definitions.camera);

        for(int i = 0; i < pMesh.getProjectedFaces().size(); i++){

            if(pMesh.getProjectedFaces().get(i).doRender == true) {

                //runs the calculations which govern what color the given face is
                Color faceColor = pMesh.getProjectedFaces().get(i).getFaceColor();

                //defines the color of this ensuing face
                g.setColor(faceColor);

                int p1X = (int) pMesh.getProjectedFaces().get(i).getP1().getxCoord();
                int p1Y = (int) pMesh.getProjectedFaces().get(i).getP1().getyCoord();
                int p2X = (int) pMesh.getProjectedFaces().get(i).getP2().getxCoord();
                int p2Y = (int) pMesh.getProjectedFaces().get(i).getP2().getyCoord();
                int p3X = (int) pMesh.getProjectedFaces().get(i).getP3().getxCoord();
                int p3Y = (int) pMesh.getProjectedFaces().get(i).getP3().getyCoord();

                //draws the triangle with the points defined above
                g.fillPolygon(new int[]{p1X, p2X, p3X}, new int[]{p1Y, p2Y, p3Y}, 3);
            }
        }

    }

}
