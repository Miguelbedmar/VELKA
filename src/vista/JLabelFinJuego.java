package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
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
        titulo.setBounds(500, 200, 800, 50);
        add(titulo);

        volverMenu = new JButton("VOLVER AL MENU");
        volverMenu.setFont(new Font("Arial", Font.BOLD, 18));
        volverMenu.setBounds(680, 300, 210, 45);
        volverMenu.addActionListener(this);
        add(volverMenu);

        salir = new JButton("SALIR");
        salir.setFont(new Font("Arial", Font.BOLD, 18));
        salir.setBounds(920, 300, 200, 45);
        salir.addActionListener(this);
        add(salir);
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        super.setBounds(x, y, width, height);
        if (titulo != null && volverMenu != null && salir != null) {
            titulo.setBounds((width - 800) / 2, height / 3, 800, 50);
            volverMenu.setBounds((width / 2) - 220, (height / 3) + 90, 210, 45);
            salir.setBounds((width / 2) + 20, (height / 3) + 90, 200, 45);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == salir) {
            System.exit(0);
        } else if (e.getSource() == volverMenu) {
            JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
            if (frame != null) {
                for (KeyListener kl : frame.getKeyListeners()) {
                    frame.removeKeyListener(kl);
                }
                frame.setSize(800, 800);
                frame.setContentPane(new JpanelMenu());
                frame.revalidate();
                frame.repaint();
            }
        }
    }
}