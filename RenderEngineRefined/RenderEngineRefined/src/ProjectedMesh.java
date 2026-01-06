import java.io.FileNotFoundException;
import java.util.ArrayList;

public class ProjectedMesh {

    ArrayList<ProjectedFace> ProjectedFaces = new ArrayList<>();
    int numberOfVertices;

    // A mesh is created when the mesh method is called with a filepath lol

    public ProjectedMesh() throws FileNotFoundException {}


    //iterates over every face in the given mesh
    //then creates a projectedmesh from the projected face
    //this projected mesh is then rendered by drawingpanel (i'm p sure)
    public ProjectedMesh(Mesh OGmesh, Light light, Camera camera) throws FileNotFoundException {

        for(int i = 0; i < OGmesh.getFaces().size(); i++){

            OGmesh.getFaces().get(i).determineFaceExists(light, camera);

            ProjectedFaces.add(new ProjectedFace(OGmesh.getFaces().get(i)));
            //im sorry for this
            ProjectedFaces.get(i).doRender = OGmesh.getFaces().get(i).doRender;

        }

    }

    public ArrayList<ProjectedFace> getProjectedFaces() {
        return ProjectedFaces;
    }

    public void setProjectedFaces(ArrayList<ProjectedFace> projectedFaces) {
        ProjectedFaces = projectedFaces;
    }

    public int getNumberOfVertices() {
        return numberOfVertices;
    }

    public void setNumberOfVertices(int numberOfVertices) {
        this.numberOfVertices = numberOfVertices;
    }
}
