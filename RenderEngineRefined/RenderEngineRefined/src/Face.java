import java.awt.*;
import java.io.FileNotFoundException;

public class Face extends Mesh {

    float xCoord;
    float yCoord;
    float zCoord;
    Color faceColor;

    Matrix normal;
    Matrix lightDirectionVector;
    Matrix lightPositionVector;
    Matrix cameraDirectionVector;

    Vertex p1;
    Vertex p2;
    Vertex p3;

    boolean doRender = true;

    public Face() throws FileNotFoundException {
        super();
    }

    public Face(Vertex p1, Vertex p2, Vertex p3, Matrix normal, Light light, Camera camera) throws FileNotFoundException {
        super();

        // each face is constituted by three points
        // these three points are defined when the face class is constructed
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;

        this.normal = normal;

        // this xcoord, ycoord, zcoord nonsense is just the center of the face itself
        // to make translation easier in the future
        xCoord = (p1.xCoord + p2.xCoord + p3.xCoord)/3;
        yCoord = (p1.yCoord + p2.yCoord + p3.yCoord)/3;
        zCoord = (p1.zCoord + p2.zCoord + p3.zCoord)/3;

        int place = 0;


    }

    public void rotateX(float theta, float originX, float originY, float originZ){ //rotates around the x axis

        p1.rotateX(theta, originX, originY, originZ);
        p2.rotateX(theta, originX, originY, originZ);
        p3.rotateX(theta, originX, originY, originZ);

        this.normal = rotateNormalX(normal, theta);

    }

    public void rotateY(float theta, float originX, float originY, float originZ){ //rotates around the x axis

        p1.rotateY(theta, originX, originY, originZ);
        p2.rotateY(theta, originX, originY, originZ);
        p3.rotateY(theta, originX, originY, originZ);

        this.normal = rotateNormalY(normal, theta);

    }

    public Matrix rotateNormalY(Matrix normal, float theta) {
        // Define the rotation matrix
        Matrix rotationMatrix = new Matrix(new float[][]{
                {(float) Math.cos(theta), 0, (float) Math.sin(theta)},
                {0, 1, 0},
                {-(float) Math.sin(theta), 0, (float) Math.cos(theta)}
        });

        //this stuff rotates the normal
        Matrix newNormal = new Matrix(new float[][]{{normal.get(0,0)},{normal.get(1,0)},{normal.get(2,0)}});
        newNormal = rotationMatrix.multiply(newNormal);
        this.normal = rotationMatrix.multiply(normal);
        return newNormal;
    }

    public Matrix rotateNormalX(Matrix normal, float theta) {
        // Define the rotation matrix
        Matrix rotationMatrix = new Matrix(new float[][]{
                {1, 0, 0},
                {0, (float) Math.cos(theta), (float) -Math.sin(theta)},
                {0, (float) Math.sin(theta), (float) Math.cos(theta)}
        });

        // Rotate the normal

        this.normal = rotationMatrix.multiply(normal);
        Matrix newNormal = new Matrix(new float[][]{{normal.get(0,0)},{normal.get(1,0)},{normal.get(2,0)}});
        newNormal = rotationMatrix.multiply(newNormal);
        return newNormal;
    }

    public void determineFaceColor(Light light){

        //lightvectors is the vector made up from the three points of the light
        Matrix lightPositionVector = new Matrix(new float[][]{{light.getxCoord(), light.getyCoord(), light.getzCoord()}});
        Matrix facePositionVector = new Matrix(new float[][]{{xCoord, yCoord, zCoord}});

        //the direction vector is the face position vector minus the normal, and will be used
        //for future rasterization calculations. ie i will be taking
        //the dot product of the vector between light and face and the normal of the face itself :p
        lightDirectionVector = lightPositionVector.add(facePositionVector.multiply(1));
        float colorMultiplier = Matrix.normalize(lightDirectionVector).dotProduct(Matrix.normalize(normal));
        float normalizedColor = (colorMultiplier + 2.5F)/5; // Normalize to [0, 1]
        // FIND OUT WHY THIS IS FROM [-2 to somewhere between 1 & 2] INSTEAD OF [-1,1]!!!
        this.faceColor = Color.getHSBColor(0.1F+Math.abs(normalizedColor)/3, 1, Math.abs(normalizedColor)); //fix
        //this.faceColor = Color.getHSBColor(Math.abs(normalizedColor), 1, 1); //fix

    }

    public void determineFaceExists(Light light, Camera camera){

        //lightvectors is the vector made up from the three points of the light
        Matrix cameraPositionVector = new Matrix(new float[][]{{camera.getxCoord(), camera.getyCoord(), camera.getzCoord()}});
        Matrix facePositionVector = new Matrix(new float[][]{{xCoord, yCoord, zCoord}});

        //the direction vector is the face position vector minus the normal, and will be used
        //for future rasterization calculations. ie i will be taking
        //the dot product of the vector between light and face and the normal of the face itself :p
        cameraDirectionVector = cameraPositionVector.add(facePositionVector.multiply(1));
        float normalizedVal = Matrix.normalize(cameraDirectionVector).dotProduct(Matrix.normalize(normal));

        if(normalizedVal<0){
            doRender = true;
        }
        if(normalizedVal>0){
            doRender = true;
        }

    }


    public void scale(float scaleFactor){
        p1.scale(scaleFactor);
        p2.scale(scaleFactor);
        p3.scale(scaleFactor);
    }

    public void translate(float offsetX, float offsetY, float offsetZ){
        p1.translate(offsetX, offsetY, offsetZ);
        p2.translate(offsetX, offsetY, offsetZ);
        p3.translate(offsetX, offsetY, offsetZ);
    }

    public double getDistanceToCamera(Face face, Camera camera) {
        //just gets how far away this face is from the camera
        //pythagorean theorem durrrrrrrrr
        int m = 10000;
        double distance = Math.sqrt(Math.pow(camera.getxCoord() - face.getxCoord(), 2) + Math.pow(camera.getyCoord() - face.getyCoord(), 2) + Math.pow(camera.getzCoord() - face.getzCoord(), 2));

        return distance;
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

    public float getzCoord() {
        return zCoord;
    }

    public void setzCoord(float zCoord) {
        this.zCoord = zCoord;
    }

    public Vertex getP1() {
        return p1;
    }

    public void setP1(Vertex p1) {
        this.p1 = p1;
    }

    public Vertex getP2() {
        return p2;
    }

    public void setP2(Vertex p2) {
        this.p2 = p2;
    }

    public Vertex getP3() {
        return p3;
    }

    public void setP3(Vertex p3) {
        this.p3 = p3;
    }

}
