import controller.SistemaController;
import view.TelaPrincipal;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            SistemaController controller = new SistemaController();
            TelaPrincipal tela = new TelaPrincipal(controller);
            tela.setVisible(true);
        });
    }
}