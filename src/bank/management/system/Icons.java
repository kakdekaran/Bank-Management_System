package bank.management.system;

import java.io.File;
import java.net.URL;
import javax.swing.ImageIcon;

public class Icons {

    public static ImageIcon load(String name) {
        URL resource = ClassLoader.getSystemResource("icons/" + name);
        if (resource != null) {
            return new ImageIcon(resource);
        }
        File file = new File("src/icons/" + name);
        if (file.exists()) {
            return new ImageIcon(file.getPath());
        }
        return new ImageIcon("icons/" + name);
    }
}
