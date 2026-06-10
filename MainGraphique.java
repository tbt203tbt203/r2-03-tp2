import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class MainGraphique extends JFrame {

    private Plateau plateau;
    private Position positionSelectionnee;
    private JPanel panneauPlateau;

    public MainGraphique() {
        plateau = new Plateau(true);
        positionSelectionnee = null;
        this.setTitle("Jeu d'echecs - Mode Cheat");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(600, 600);

        panneauPlateau = new JPanel(new GridLayout(8, 8));
        this.add(panneauPlateau);
        afficherPlateau();
        this.setVisible(true);
    }

    private void afficherPlateau() {
        panneauPlateau.removeAll();
        for (int j = 8; j >= 1; j--) {
            for (int i = 0; i < 8; i++) {
                char col = (char)('A' + i);
                Position pos = new Position(col + "" + j);
                JButton bouton = new JButton();
                if ((i + j) % 2 == 0)
                    bouton.setBackground(Color.WHITE);
                else
                    bouton.setBackground(Color.GRAY);

                Piece p = plateau.getCase(pos);
                if (p != null) {
                    ImageIcon icon = new ImageIcon("images/" + p.getType() + "_" + p.getCouleur() + ".png");
                    bouton.setIcon(icon);
                }

                final Position posFinal = pos;
                bouton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        gererClic(posFinal);
                    }
                });
                panneauPlateau.add(bouton);
            }
        }
        panneauPlateau.revalidate();
        panneauPlateau.repaint();
    }

    private void gererClic(Position pos) {
        if (positionSelectionnee == null) {
            if (plateau.getCase(pos) != null)
                positionSelectionnee = pos;
        } else {
            try {
                plateau.deplacer(positionSelectionnee, pos);
            } catch (Exception e) {
                System.out.println("Deplacement invalide");
            }
            positionSelectionnee = null;
            afficherPlateau();
        }
    }

    public static void main(String[] args) {
        new MainGraphique();
    }
}
