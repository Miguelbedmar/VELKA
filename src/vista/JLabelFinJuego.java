package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class JLabelFinJuego extends JLabel implements ActionListener {

    private JLabel titulo;
    private JButton volverMenu;
    private JButton salir;

    public JLabelFinJuego() {
        setLayout(null);
        setOpaque(true);
        setBackground(new Color(0, 0, 0, 200)); // Fondo negro semitransparente

        titulo = new JLabel("GRACIAS POR JUGAR A LA DEMO VELKA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 34));
        titulo.setForeground(Color.WHITE);
        titulo.setBounds(100, 140, 600, 50);
        add(titulo);

        volverMenu = new JButton("Volver al Menú");
        volverMenu.setFont(new Font("Arial", Font.BOLD, 18));
        volverMenu.setBounds(230, 250, 150, 40);
        volverMenu.addActionListener(this);
        add(volverMenu);

        salir = new JButton("Salir");
        salir.setFont(new Font("Arial", Font.BOLD, 18));
        salir.setBounds(410, 250, 150, 40);
        salir.addActionListener(this);
        add(salir);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == salir) {
            System.exit(0);
        } else if (e.getSource() == volverMenu) {
            JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
            if (frame != null) {
                frame.setContentPane(new JpanelMenu());
                frame.revalidate();
                frame.repaint();
            }
        }
    }
}