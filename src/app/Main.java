package app;

import javax.swing.SwingUtilities;
import view.MainFrame;
/**
 * Clase principal que contiene el método main()
 *
 * Inicializa la interfaz gráfica de manera segura
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}
