import java.awt.*;
import java.awt.image.BufferedImage;


import java.util.Scanner;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.WindowConstants;
import java.io.*;

import java.util.*;




public class GrayImage2D {
    private final int width;
    private final int height;
    int[][] pixels;
    
    
    public GrayImage2D(int width, int height) {
        this.width = width;
        this.height = height;
        this.pixels = new int[this.height][this.width];
    }

    public GrayImage2D(int width, int height, int[][] pixels) {
        this.width = width;
        this.height = height;
        this.pixels = pixels;
    }

    public GrayImage2D(BufferedImage image) {
        this.width = image.getWidth();
        this.height = image.getHeight();
        this.pixels = new int[this.height][this.width];

        //you walk down the rows before you walk across.
        for (int y = 0; y < this.height; y++) {
            for(int x = 0; x < this.width; x++) {
                int value = image.getRaster().getSample(x, y, 0);
                this.pixels[y][x] = value;
            }
        }
        
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int get(int x, int y) {
        return this.pixels[y][x];
    }


    public BufferedImage makeBufferedImage() {
        //remember that index = y * width + x;
        BufferedImage resample = new BufferedImage(this.width,this.height, BufferedImage.TYPE_BYTE_GRAY);
        for(int y = 0; y < this.height; y++) {
            for(int x = 0; x < this.width; x++) {
                int pix = get(x,y);
                resample.getRaster().setSample(x,y,0,pix);
            }
        }
        return resample; 

    }


    public void displayGrayImage2D(String title){ 
        BufferedImage bufimg = this.makeBufferedImage();

        JFrame frame= new JFrame();
        frame.setTitle(title);
        frame.setSize(bufimg.getWidth(), bufimg.getHeight());
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        JLabel label=new JLabel();
        label.setIcon(new ImageIcon(bufimg));
        frame.getContentPane().add(label,BorderLayout.CENTER);
        frame.setLocationRelativeTo(null);
        frame.pack();
        frame.setVisible(true);
    }

    public int[] histogram() {
        int[] histogram = new int[256];
        for(int y = 0; y < this.height; y++) {
            for(int x = 0; x < this.width; x++) {
                int value = this.pixels[y][x];
                histogram[value]++;
            }
        }
        return histogram;
    }

    public void generateHist() {
        int[] histogram = histogram();
        int total = 0;
         for(int i = 0; i < histogram.length; i++) {
            if(histogram[i] != 0) {
                System.out.println(i + ": " + histogram[i]);
                total += histogram[i];
            }
           
         }

         int totpx = this.width*this.height;
         System.out.println("Total pixels are " + totpx);
         System.out.println("Total pixels in histogram are " + total);
    }


    public int[][] convolution2D(Kernel2D knl2d) {
        int knlheight = knl2d.getHeight();
        int knlwidth = knl2d.getWidth();


        int newheight = this.height - knl2d.getHeight() + 1;
        int newwidth = this.width - knl2d.getWidth() + 1;
        int[][] convolved2D = new int[newheight][newwidth];
        for(int y = 0; y < newheight; y++) {
            for(int x = 0; x < newwidth; x++) {
                int sum = 0;
                for(int ky = 0; ky < knlheight; ky++) {
                    for(int kx = 0; kx < knlwidth; kx++) {
                       sum += this.pixels[y + ky][x + kx] * knl2d.get(kx,ky);
                    }
                }
                convolved2D[y][x] = sum;
            }
        }
        return convolved2D;
    }


    public static void main(String args[]) throws Exception {
        System.out.println("Initializing 2D field.");

        FileLoader input = new FileLoader();
        File loader = input.FileLoader();
        BufferedImage image = ImageIO.read(loader);

        GrayImage2D test = new GrayImage2D(image);

        System.out.println(test.getHeight()); //sample image reports 720
        System.out.println(test.getWidth()); //sample image reports 1280

        test.displayGrayImage2D("testing resampling");

        test.generateHist();


        int[][] imageGrid = {
            { 10,  10,  10,  10,  10,  10 },
            { 10,  10,  10,  10,  10,  10 },
            { 10,  10,  10,  10,  10,  10 },
            {200, 200, 200, 200, 200, 200 },
            {200, 200, 200, 200, 200, 200 },
            {200, 200, 200, 200, 200, 200 }};

            // A standard 3x3 horizontal edge detection kernel
        float[][] kernel = {
            { -1, -2, -1 },
            {  0,  0,  0 },
            {  1,  2,  1 } };
        GrayImage2D testgrid = new GrayImage2D(6,6, imageGrid);
        Kernel2D testknl2D = new Kernel2D(3,3,kernel);
        int[][] convolved = testgrid.convolution2D(testknl2D);
        GrayImage2D convod = new GrayImage2D(4,4, convolved);
        for(int y = 0; y < convod.height; y++) {
            for(int x = 0; x < convod.width; x++) {
                System.out.println(convod.get(x,y));
            }
        }




    }
    
}
