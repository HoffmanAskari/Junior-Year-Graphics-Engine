public class Projection {

    private static Vertex p0;
    private static float d; // d is a constant which modifies the strength of the perspective effect
    // a lower d means a stronger perspective effect

    public Projection(){


    }


    public static float projectedX(Vertex p0){
        return p0.xCoord + d/(d+p0.zCoord);
    }

    public static float projectedY(Vertex p0){
        return p0.yCoord + d/(d+p0.zCoord);
    }



    public float[] weakPerspectiveProjection(){
        //There are two main methods I could use for projection that
        //are "realistic"
        //Weak perspective projection, or just regular perspective projection
        //I might implement the regular version but the weak version
        //Is way faster, cheaper, and easier to implement

        return new float[0];
    }

    public static Vertex getP0() {
        return p0;
    }

    public static void setP0(Vertex p0) {
        Projection.p0 = p0;
    }

    public static float getD() {
        return d;
    }

    public static void setD(float d) {
        Projection.d = d;
    }

}
