
package fr.javalearning.view;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import fr.javalearning.model.QCM;

public class QCMView extends JPanel {

    private JLabel labelEnonce;
    private JLabel labelResultat;

    private JPanel panelPropositions;

    private List<JCheckBox> cases;

    private JButton boutonValider;
    private JButton boutonIndice;

    public QCMView() {

        setLayout(new BorderLayout(10, 10));
        cases = new ArrayList<>();

        labelEnonce = new JLabel("Question");
        labelEnonce.setFont(new Font("Arial", Font.BOLD, 18));

        add(labelEnonce, BorderLayout.NORTH);
        panelPropositions = new JPanel();
        panelPropositions.setLayout(
            new BoxLayout(panelPropositions, BoxLayout.Y_AXIS)
        );

        add(panelPropositions, BorderLayout.CENTER);

        JPanel panelBas = new JPanel(new FlowLayout());

        boutonIndice = new JButton("Indice");
        boutonValider = new JButton("Valider");

        labelResultat = new JLabel(" ");

        panelBas.add(boutonIndice);
        panelBas.add(boutonValider);
        panelBas.add(labelResultat);

        add(panelBas, BorderLayout.SOUTH);
    }

    public void afficherQuestion(QCM qcm) {

        labelEnonce.setText(qcm.getEnonce());

        panelPropositions.removeAll();
        cases.clear();

        for (String proposition : qcm.getPropositions()) {

            JCheckBox choix = new JCheckBox(proposition);

            cases.add(choix);
            panelPropositions.add(choix);
        }

        labelResultat.setText(" ");

        revalidate();
        repaint();
    }

    public List<String> getReponsesSelectionnees() {

        List<String> reponses = new ArrayList<>();

        for (JCheckBox choix : cases) {

            if (choix.isSelected()) {
                reponses.add(choix.getText());
            }
        }

        return reponses;
    }

    public void afficherResultat(String message) {
        labelResultat.setText(message);
    }

    public void afficherIndice(String indice) {
        JOptionPane.showMessageDialog(this, indice, "Indice",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void afficherExplication(String explication) {
        JOptionPane.showMessageDialog(this, explication, "Explication",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public JButton getBoutonValider() {
        return boutonValider;
    }

    public JButton getBoutonIndice() {
        return boutonIndice;
    }
}
