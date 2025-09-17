import ui.MessagingGUI;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            MessagingGUI gui = new MessagingGUI();
            gui.setVisible(true);
        });
    }
}
