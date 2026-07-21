
//establish a basic image class. 
//1) should read in a single BufferedImage image
//2) or establish a blank canvas
//3) You can access histograms and print pixel values.


import java.awt.*;
import java.awt.image.BufferedImage;

import java.io.*;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.WindowConstants;

public class GrayImage {
    private final int width;
    private final int height;
    int[] pixels;
    

    public GrayImage(BufferedImage image) {
        this.width = image.getWidth();
        this.height = image.getHeight();
        this.pixels = new int[width*height];

        for (int y = 0; y < height; y++) {
            for(int x = 0; x < width; x++) {
                int value = image.getRaster().getSample(x, y, 0);
                this.pixels[y* this.width+x] = value;
            }
        }
    }


    public GrayImage(int width, int height) {
        this.width = width;
        this.height = height;
        this.pixels = new int[width*height];
    }

     public GrayImage(int width, int height, int[] pixels) {
        this.width = width;
        this.height = height;
        this.pixels = pixels;
    }



    public int get(int x, int y) {
        return pixels[y*width + x];
    }

    public int get(int index) {
        
        //remember index = y*width+x
        //which means.... 
        int x = index % this.width;
        int y = index / this.width;

        return get(x,y);
    }

    public void set(int x, int y, int value) {
        pixels[y*width + x] = value;
    }

    public int[] histogram() {
        int[] histogram = new int[256];
        for(int i = 0; i < this.pixels.length; i++) {
            int value = this.pixels[i] & 0xFF;
            histogram[value]++;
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



    public BufferedImage makeBufferedImage() {
        //remember that index = y * width + x;
        BufferedImage resample = new BufferedImage(this.width,this.height, BufferedImage.TYPE_BYTE_GRAY);
        for(int x = 0; x < this.width; x++) {
            for(int y = 0; y < this.height; y++) {
                int pix = get(x,y);
                resample.getRaster().setSample(x,y,0,pix);
            }
        }
        return resample; 

    }



    public GrayImage convolution(Kernel knl) {
        //assume kernel is already ready to go. 
        int[] convolvedarray = new int[this.pixels.length];
        for(int i = 0; i < this.pixels.length - knl.kernel.length + 1; i++){
            float sum = 0;
            for(int j = 0; j < knl.kernel.length; j++) {
                sum += get(i+j)*knl.get(j);
            }
            convolvedarray[i] = (int)Math.clamp(sum,0,255);
            
        }

        int newwidth = this.width;
        int newheight = this.height;
        
        return new GrayImage(newwidth,newheight,convolvedarray);
    }



    static public void main(String args[]) throws Exception {
      try {
        File input = new File("bwframe_8b.png");
        BufferedImage image = ImageIO.read(input);

        GrayImage test = new GrayImage(image);

        System.out.println(test.width);
        System.out.println(test.height);
        System.out.println(test.get(1200,300));

        test.generateHist();

        BufferedImage resampled = test.makeBufferedImage();
        JFrame frame=new JFrame();
        frame.setTitle("stained_image");
        frame.setSize(resampled.getWidth(), resampled.getHeight());
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        JLabel label=new JLabel();
        label.setIcon(new ImageIcon(resampled));
        frame.getContentPane().add(label,BorderLayout.CENTER);
        frame.setLocationRelativeTo(null);
        frame.pack();
        frame.setVisible(true);

        File output = new File("output_test.png");
        ImageIO.write(resampled, "png", output);
        System.out.println("Image saved successfully!");


        float[] kernelData = {
            0, -1,  0,
            -1,  5, -1,
            0, -1,  0
        };
        Kernel sharpKernel = new Kernel(3, 3, kernelData);

        // Apply it to your image
        GrayImage convolvedImage = test.convolution(sharpKernel);
        BufferedImage kndld = convolvedImage.makeBufferedImage();

        JFrame nframe= new JFrame();
        nframe.setTitle("sharpened image");
        nframe.setSize(kndld.getWidth(), kndld.getHeight());
        nframe.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        JLabel nlabel=new JLabel();
        nlabel.setIcon(new ImageIcon(kndld));
        nframe.getContentPane().add(nlabel,BorderLayout.CENTER);
        nframe.setLocationRelativeTo(null);
        nframe.pack();
        nframe.setVisible(true);

         

      } catch (Exception e) {
        System.out.println("We encountered a problem.");
        System.out.println(e);
      }
   }
}
