import java.io.FileNotFoundException;

public class Vertex extends Face{

    float xCoord;
    float yCoord;
    float zCoord;

    public Vertex() throws FileNotFoundException {
        super();
    };

    public Vertex(float xCoord, float yCoord, float zCoord) throws FileNotFoundException {
        super();
        this.xCoord = xCoord;
        this.yCoord = yCoord;
        this.zCoord = zCoord;
    }

    public void scale(float scaleFactor){
        this.xCoord = scaleFactor*xCoord;
        this.yCoord = scaleFactor*yCoord;
        this.zCoord = scaleFactor*zCoord;
    }

    public void translate(float offsetX, float offsetY, float offsetZ){
        this.xCoord = xCoord + offsetX;
        this.yCoord = yCoord + offsetY;
        this.zCoord = zCoord + offsetZ;
    }

    public void rotateX(float theta, float originX, float originY, float originZ) {
        // Create a matrix representing the point to be rotated
        Matrix point = new Matrix(new float[][]{{this.xCoord - originX, this.yCoord - originY, this.zCoord - originZ}});

        // Define a 3x3 rotation matrix around the x-axis
        Matrix rotationMatrix = new Matrix(new float[][]{
                {1, 0, 0},
                {0, (float) Math.cos(theta), (float) -Math.sin(theta)},
                {0, (float) Math.sin(theta), (float) Math.cos(theta)}
        });

        // Rotate the point
        Matrix rotatedPoint = point.multiply(rotationMatrix);

        // Update the object's coordinates with the rotated values
        this.xCoord = rotatedPoint.get(0, 0) + originX;
        this.yCoord = rotatedPoint.get(0, 1) + originY;
        this.zCoord = rotatedPoint.get(0, 2) + originZ;
    }

    public void rotateY(float theta, float originX, float originY, float originZ) {
        // Create a matrix representing the point to be rotated
        Matrix point = new Matrix(new float[][]{{this.xCoord - originX, this.yCoord - originY, this.zCoord - originZ}});

        // Define a 3x3 rotation matrix around the y axis
        Matrix rotationMatrix = new Matrix(new float[][]{
                {(float) Math.cos(theta), 0, (float) Math.sin(theta)},
                {0,1, 0},
                {-1 * (float) Math.sin(theta), 0, (float) Math.cos(theta)}
        });

        // Rotate the point
        Matrix rotatedPoint = point.multiply(rotationMatrix);

        // Update the object's coordinates with the rotated values
        this.xCoord = rotatedPoint.get(0, 0) + originX;
        this.yCoord = rotatedPoint.get(0, 1) + originY;
        this.zCoord = rotatedPoint.get(0, 2) + originZ;
    }



    @Override
    public float getxCoord() {
        return xCoord;
    }

    @Override
    public void setxCoord(float xCoord) {
        this.xCoord = xCoord;
    }

    @Override
    public float getyCoord() {
        return yCoord;
    }

    @Override
    public void setyCoord(float yCoord) {
        this.yCoord = yCoord;
    }

    @Override
    public float getzCoord() {
        return zCoord;
    }

    @Override
    public void setzCoord(float zCoord) {
        this.zCoord = zCoord;
    }
}
