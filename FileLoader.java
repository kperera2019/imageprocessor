import javax.swing.*;
import java.awt.event.*;
import javax.swing.filechooser.*;
import java.io.*;
public class FileLoader {
    public File FileLoader() {
        try {
            JFileChooser filechooser = new JFileChooser();
            FileNameExtensionFilter filter = new FileNameExtensionFilter("Image files", "png", "jpeg");
            filechooser.setFileFilter(filter);
            filechooser.setCurrentDirectory(new File("."));
            int result = filechooser.showOpenDialog(null);

            if(result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = new File(filechooser.getSelectedFile().getAbsolutePath());
                System.out.println("Loading from...");
                System.out.println(selectedFile.getAbsolutePath());
                return selectedFile;
            }

            return null;

        } catch (Exception e) {
            System.out.println(e);
            return null;
        }

    }


    
}
