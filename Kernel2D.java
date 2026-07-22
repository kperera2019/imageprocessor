public class Kernel2D {
    private final int width;
    private final int height;
    final float[][] kernel;
    
    public Kernel2D(int width, int height, float[][] kernel) {
        this.width = width;
        this.height = height;
        this.kernel = kernel;

    }

    public float get(int x, int y) {
        return this.kernel[y][x];
    }

    public void set(int x, int y, float value) {
        this.kernel[y][x] = value;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public int[][] anchor() {
       int centheight=this.height/2;
       int centwidth=this.width/2;

       return new int[centheight][centwidth];
       
    }

    public static void main(String[] args) {
        System.out.println("Placeholder for initializing kernel2D.");
    }



    
}
