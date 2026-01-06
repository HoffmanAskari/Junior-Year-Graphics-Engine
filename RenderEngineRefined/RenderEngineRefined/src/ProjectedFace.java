import java.awt.*;
import java.io.FileNotFoundException;

public class ProjectedFace extends ProjectedMesh{

    //2d version of the Face class
    //this xcoord and ycoord refers to the average position of the face im space
    float xCoord;
    float yCoord;

    Color faceColor;


    ProjectedVertex p1;
    ProjectedVertex p2;
    ProjectedVertex p3;

    boolean doRender = true;

    public ProjectedFace() throws FileNotFoundException {
        super();
    }

    public ProjectedFace(Face f1) throws FileNotFoundException {
        p1 = new ProjectedVertex(f1.getP1());
        p2 = new ProjectedVertex(f1.getP2());
        p3 = new ProjectedVertex(f1.getP3());
        this.faceColor = f1.faceColor;
    }

    public ProjectedFace(ProjectedVertex p1, ProjectedVertex p2, ProjectedVertex p3) throws FileNotFoundException {
        super();
        // each face is constituted by three points
        // these three points are defined when the face class is constructed
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;

        // this xcoord, ycoord, zcoord nonsense is just the center of the face itself
        // to make translation easier in the future
        xCoord = (p1.getxCoord() + p2.getxCoord() + p3.getxCoord())/3;
        yCoord = (p1.getyCoord() + p2.getyCoord() + p3.getyCoord())/3;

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

    public ProjectedVertex getP1() {
        return p1;
    }

    public void setP1(ProjectedVertex p1) {
        this.p1 = p1;
    }

    public ProjectedVertex getP2() {
        return p2;
    }

    public void setP2(ProjectedVertex p2) {
        this.p2 = p2;
    }

    public ProjectedVertex getP3() {
        return p3;
    }

    public void setP3(ProjectedVertex p3) {
        this.p3 = p3;
    }

    public Color getFaceColor() {
        return faceColor;
    }

    public void setFaceColor(Color faceColor) {
        this.faceColor = faceColor;
    }
}
