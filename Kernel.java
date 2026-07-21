
public class Kernel {
    private final int width;
    private final int height;
    final float[] kernel;

    public Kernel(int width, int height, float[] kernel) {
        this.width = width;
        this.height = height;
        this.kernel = kernel;

    }

    public float get(int x, int y) {
        return this.kernel[y*width + x];
    }

    public float get(int index) {
        int length = this.kernel.length;
        //remember index = y*width+x
        //which means.... 
        int x = index % this.width;
        int y = index / this.width;

        return get(x,y);
    }

    public void set(int x, int y, float value) {
        this.kernel[y*width + x] = value;
    }

    public int[] anchor() {
       int centheight=this.height/2;
       int centwidth=this.width/2;

       return new int[]{centheight,centwidth};
       
    }

    public static void main(String[] args) {
        System.out.println("Hello world. placeholder.");
    }

}
