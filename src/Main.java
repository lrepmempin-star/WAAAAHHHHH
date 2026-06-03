import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
                UIManager.put("defaultFont", new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            } catch (Exception ignored) {}
            DataManager.getInstance().loadData();
            LoginFrame frame = new LoginFrame();
            frame.setVisible(true);
        });
    }
}
