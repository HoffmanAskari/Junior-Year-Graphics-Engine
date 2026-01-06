import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class Mesh {
    private ArrayList<Face> Faces = new ArrayList<>();
    private int numberOfVertices;

    // A mesh is created when the mesh method is called with a filepath lol

    public Mesh() throws FileNotFoundException {}

    public Mesh(String filePath, Light light, Camera camera) throws FileNotFoundException {

        //defines a Mesh object by being given a file
        //then turning all the info from that file into vertices and faces

        // This just gets the number of lines in the input file
        // And by extension, the number of vertices and (when divided by 3)
        // the number of faces
        // Just iterates over the number of lines in the file
        // This part is from chatgpt :p
        try (BufferedReader reader = Files.newBufferedReader(Path.of(filePath))) {
            while (reader.readLine() != null) {
                numberOfVertices++;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        //this part just sorts through all the data lol
        //the data structure is structured into groups of three vertices
        //these three vertices form a face
        Scanner keyboard = new Scanner(new File(filePath));

        int counter = 0;

        int currentFace = 0;

            for(int i = 0; i < numberOfVertices; i++){

            while (keyboard.hasNextLine()) {

                String lineData = keyboard.nextLine();

                String[] temp = lineData.split(",");

                //checking if we're dealing with the same face
                if(currentFace == Integer.parseInt(temp[0])){

                    currentFace++;
                    counter++;

                } else {

                    int j = 1;
                    int k = 2;
                    int l = 3;

                    // we're dealing with a new face here
                    // Yes I know I'm passing ints to a float field. idc

                    Vertex p1 = new Vertex(Integer.parseInt(temp[j]), Integer.parseInt(temp[k]), Integer.parseInt(temp[l]));
                    lineData = keyboard.nextLine();
                    temp = lineData.split(",");

                    Vertex p2 = new Vertex(Integer.parseInt(temp[j]), Integer.parseInt(temp[k]), Integer.parseInt(temp[l]));
                    lineData = keyboard.nextLine();
                    temp = lineData.split(",");

                    Vertex p3 = new Vertex(Integer.parseInt(temp[j]), Integer.parseInt(temp[k]), Integer.parseInt(temp[l]));

                    //all of this is to create the normal vector for later rasterization/shading of the faces :p
                    float normalX = Float.parseFloat(temp[4]);
                    float normalY = Float.parseFloat(temp[5]);
                    float normalZ = Float.parseFloat(temp[6]);

                    Matrix normal = new Matrix(new float[][]{{normalX}, {normalY}, {normalZ}});
                    //System.out.println(normal);

                    //Defining a new face
                    //that fourth parameter is the matrix normal parameter
                    Face newFace = new Face(p1, p2, p3, normal, light, camera);

                    counter++;

                    if(counter > 5000){
                        break;
                    }

                    Faces.add(newFace);


                }

            }

        }

    }


    //this method will render the given mesh when called, in wireframe form
    //after this I will write the translate, scale, and rotate methods
    //generateWireFrame creates a wireframe for drawing panel to render
    public void translate(){

    }

    public void scale(float scaleFactor, Mesh mesh){
        for(int i = 0; i < mesh.getFaces().size(); i++){
            mesh.getFaces().get(i).scale(scaleFactor);
        }
    }

    public void translate(float offsetX, float offsetY, float offsetZ, Mesh mesh){
        for(int i = 0; i < mesh.getFaces().size(); i++){
            mesh.getFaces().get(i).translate(offsetX, offsetY, offsetZ);
        }
    }

    public void rotateX(float theta, Mesh mesh, float originX, float originY, float originZ){

        for(int i = 0; i < mesh.getFaces().size(); i++){
            mesh.getFaces().get(i).rotateX(theta, originX, originY, originZ);
        }

    }

    public void rotateY(float theta, Mesh mesh, float originX, float originY, float originZ){

        for(int i = 0; i < mesh.getFaces().size(); i++){
            mesh.getFaces().get(i).rotateY(theta, originX, originY, originZ);
        }

    }

    public ArrayList<Face> getFaces() {
        return Faces;
    }

    public void setFaces(ArrayList<Face> faces) {
        Faces = faces;
    }

    public int getNumberOfVertices() {
        return numberOfVertices;
    }

    public void setNumberOfVertices(int numberOfVertices) {
        this.numberOfVertices = numberOfVertices;
    }
}
