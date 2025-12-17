package it.turing.rubrica.ui;

import it.turing.rubrica.model.Persona;

import javax.swing.*;
import java.awt.*;

public class EditorPersonaDialog extends JDialog {

    private final JTextField nomeField = new JTextField(20);
    private final JTextField cognomeField = new JTextField(20);
    private final JTextField indirizzoField = new JTextField(20);
    private final JTextField telefonoField = new JTextField(20);
    private final JTextField etaField = new JTextField(5);

    private Persona result = null;

    public EditorPersonaDialog(Frame owner, String title, Persona initial) {
        super(owner, title, true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        form.add(new JLabel("Nome"));
        form.add(nomeField);

        form.add(new JLabel("Cognome"));
        form.add(cognomeField);

        form.add(new JLabel("Indirizzo"));
        form.add(indirizzoField);

        form.add(new JLabel("Telefono"));
        form.add(telefonoField);

        form.add(new JLabel("Età"));
        form.add(etaField);

        if (initial != null) {
            nomeField.setText(initial.getNome());
            cognomeField.setText(initial.getCognome());
            indirizzoField.setText(initial.getIndirizzo());
            telefonoField.setText(initial.getTelefono());
            etaField.setText(String.valueOf(initial.getEta()));
        }

        JButton salva = new JButton("Salva");
        JButton annulla = new JButton("Annulla");

        salva.addActionListener(e -> onSave());
        annulla.addActionListener(e -> {
            result = null;
            dispose();
        });

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(salva);
        buttons.add(annulla);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(form, BorderLayout.CENTER);
        getContentPane().add(buttons, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(owner);
    }

    private void onSave() {
        String nome = nomeField.getText().trim();
        String cognome = cognomeField.getText().trim();
        String indirizzo = indirizzoField.getText().trim();
        String telefono = telefonoField.getText().trim();
        String etaStr = etaField.getText().trim();

        if (nome.isEmpty() || cognome.isEmpty() || telefono.isEmpty() || etaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Compila almeno Nome, Cognome, Telefono ed Età.");
            return;
        }

        int eta;
        try {
            eta = Integer.parseInt(etaStr);
            if (eta < 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Età non valida (numero intero >= 0).");
            return;
        }

        result = new Persona(nome, cognome, indirizzo, telefono, eta);
        dispose();
    }

    public Persona getResult() {
        return result;
    }
}