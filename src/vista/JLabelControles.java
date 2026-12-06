package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
import java.io.IOException;

public class JLabelControles extends JLabel implements ActionListener {


    private Image fondoMenu;
    private JButton volver;

    public JLabelControles() {
        setLayout(null);
        fondoMenu = new ImageIcon(getClass().getResource("/recursos/FONDOMENU.png")).getImage();
        JLabel titulo = new JLabel("CONTROLES", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 38));
        titulo.setForeground(Color.WHITE);
        titulo.setBounds(200, 60, 400, 50);
        add(titulo);

        mostrarControles("MOVERSE:", "A / D  ||  ⭠  / ⭢", 170);
        mostrarControles("SALTAR:", "ESPACIO  ||  C", 250);
        mostrarControles("AGARRARSE (TORRE):", "Z", 330);
        mostrarControles("SUBIR / BAJAR TORRE:", "W / S  || ⭡ /  ⭣", 410);


        volver = new JButton("VOLVER AL MENU");
        volver.setFont(new Font("Arial", Font.BOLD, 20));
        volver.setBounds(275, 560, 250, 50);
        volver.addActionListener(this);
        add(volver);
    }

    private void mostrarControles(String control, String tecla, int y) {
        JLabel lblControl = new JLabel(control);
        lblControl.setFont(new Font("Arial", Font.BOLD, 20));
        lblControl.setForeground(new Color(255, 215, 0));
        lblControl.setBounds(130, y, 260, 40);
        add(lblControl);

        JLabel lblTecla = new JLabel(tecla);
        lblTecla.setFont(new Font("Arial", Font.PLAIN, 20));
        lblTecla.setForeground(Color.WHITE);
        lblTecla.setBounds(390, y, 320, 40);
        add(lblTecla);
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Dimension dimension = this.getSize();

        if (fondoMenu != null) {
            g.drawImage(fondoMenu, 0, 0, dimension.width, dimension.height, this);
        }

        g.setColor(new Color(0, 0, 0, 185));
        g.fillRoundRect(90, 140, 620, 350, 25, 25);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {

        if (actionEvent.getSource() == volver) {
            JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
            if (frame != null) {
                for (KeyListener kl : frame.getKeyListeners()) {
                    frame.removeKeyListener(kl);
                }
                frame.setSize(800, 800);
                frame.setContentPane(new JpanelMenu());
                frame.revalidate();
            }
        }
    }

}
