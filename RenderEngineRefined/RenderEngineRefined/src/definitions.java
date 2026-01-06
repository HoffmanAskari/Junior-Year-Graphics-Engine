import java.io.FileNotFoundException;

public class definitions {

    static Camera camera = new Camera(0,10000,0);
    static Light light = new Light(25000,10000,10000,1);
    static Mesh heart;
    static Mesh teapot;
    static Mesh cube;
    static Mesh sphere;

    static {
        try {
            heart = new Mesh("src/MeshData/HeartData.txt", light,camera);
            teapot = new Mesh("src/MeshData/TeapotData.txt", light,camera);
            cube = new Mesh("src/MeshData/CubeData.txt", light,camera);
            sphere = new Mesh("src/MeshData/SphereData.txt", light,camera);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public definitions() throws FileNotFoundException {
    }
}
