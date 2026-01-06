import java.io.FileNotFoundException;

public class ProjectedVertex extends ProjectedFace{


    //essentially just the 2d version of the vertex class I defined

    private float xCoord;
    private float yCoord;

    public ProjectedVertex() throws FileNotFoundException {
        super();
    };


    //really useful; creates a projected vertex from a regular vertex automatically


    public ProjectedVertex(Vertex p0) throws FileNotFoundException {

        super();

        xCoord = Projection.projectedX(p0);
        yCoord = Projection.projectedY(p0);
    }

    public ProjectedVertex(float xCoord, float yCoord) throws FileNotFoundException {
        super();

        xCoord = this.xCoord;
        yCoord = this.yCoord;

    }

    public float getxCoord() {
        return xCoord;
    }

    public void setxCoord(float xCoord) {
        this.xCoord = xCoord;
    }

    public float getyCoord() {
        return yCoord;
    }

    public void setyCoord(float yCoord) {
        this.yCoord = yCoord;
    }
}
