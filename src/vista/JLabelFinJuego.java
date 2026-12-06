package vista;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class JLabelFinJuego extends JLabel implements ActionListener {
    private JLabel lblMuertes;
    private JLabel titulo;
    private JButton volverMenu;
    private JButton salir;

    public JLabelFinJuego() {
        setLayout(null);
        setOpaque(false);
        setBackground(new Color(0, 0, 0, 200)); // Fondo negro semitransparente

        titulo = new JLabel("GRACIAS POR JUGAR A LA DEMO VELKA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 34));
        titulo.setForeground(Color.WHITE);
        add(titulo);

        lblMuertes = new JLabel("MUERTES : ", SwingConstants.CENTER);
        lblMuertes.setFont(new Font("Arial", Font.BOLD, 14));
        lblMuertes.setForeground(Color.WHITE);
        lblMuertes.setBounds(500, 250, 150, 30);
        lblMuertes.setForeground(new Color(255, 215, 0));
        add(lblMuertes);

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

    public void setMuertes(int muerte) {
        lblMuertes.setText("MUERTES" + " " + muerte);
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        super.setBounds(x, y, width, height);
        if (titulo != null && volverMenu != null && salir != null && lblMuertes != null) {
            lblMuertes.setBounds((width - 800) / 2, (height / 3)-10, 800, 30);
            titulo.setBounds((width - 800) / 2, (height / 3) + 35, 800, 50);
            volverMenu.setBounds((width / 2) - 220, (height / 3) + 115, 210, 45);
            salir.setBounds((width / 2) + 20, (height / 3) + 115, 200, 45);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(new Color(0, 0, 0, 200));
        g.fillRect(0, 0, getWidth(), getHeight());
        super.paintComponent(g);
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