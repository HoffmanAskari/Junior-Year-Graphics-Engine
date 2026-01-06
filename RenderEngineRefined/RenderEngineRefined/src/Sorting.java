import java.util.ArrayList;

public class Sorting {
    public static Face[] sort(Face[] faces, Camera camera) {
        // Bubble sort implementation
        int n = faces.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                double distance1 = faces[j].getDistanceToCamera(faces[j],camera);
                double distance2 = faces[j + 1].getDistanceToCamera(faces[j+1],camera);
                if (distance1 > distance2) {
                    // Swap faces[j] and faces[j + 1]
                    Face temp = faces[j];
                    faces[j] = faces[j + 1];
                    faces[j + 1] = temp;
                }
            }
        }
        return faces;
    }


    public static void invertFaces(Face[] faces) {
        int left = 0;
        int right = faces.length - 1;
        while (left < right) {
            // Swap faces[left] and faces[right]
            Face temp = faces[left];
            faces[left] = faces[right];
            faces[right] = temp;

            // Move towards the center
            left++;
            right--;
        }
    }


}
