package it.turing.rubrica.ui;

import it.turing.rubrica.model.Persona;
import it.turing.rubrica.service.RubricaService;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private final RubricaService service;
    private final PersonaTableModel tableModel = new PersonaTableModel();
    private final JTable table = new JTable(tableModel);

    public MainFrame(RubricaService service) {
        super("Rubrica");
        this.service = service;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 400);
        setLocationRelativeTo(null);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);
        refreshTable();

        JScrollPane scrollPane = new JScrollPane(table);

        JButton nuovo = new JButton("Nuovo", loadIcon("new.png"));
        JButton modifica = new JButton("Modifica", loadIcon("edit.png"));
        JButton elimina = new JButton("Elimina", loadIcon("delete.png"));

        nuovo.addActionListener(e -> onNuovo());
        modifica.addActionListener(e -> onModifica());
        elimina.addActionListener(e -> onElimina());

        nuovo.setToolTipText("Aggiungi una nuova persona");
        modifica.setToolTipText("Modifica la persona selezionata");
        elimina.setToolTipText("Elimina la persona selezionata");

        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false); // evita che l’utente la stacchi
        toolBar.add(Box.createHorizontalGlue());
        toolBar.add(nuovo);
        toolBar.add(modifica);
        toolBar.add(elimina);
        toolBar.add(Box.createHorizontalGlue());

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(toolBar, BorderLayout.NORTH);
        getContentPane().add(scrollPane, BorderLayout.CENTER);
    }
    

    private void refreshTable() {
        tableModel.setPersone(service.getAll());
    }

    private Integer getSelectedRowIndexOrNull() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) return null;
        return table.convertRowIndexToModel(viewRow);
    }

    private void onNuovo() {
        EditorPersonaDialog dialog = new EditorPersonaDialog(this, "Nuova Persona", null);
        dialog.setVisible(true);

        Persona p = dialog.getResult();
        if (p != null) {
            service.add(p);
            refreshTable();
        }
    }

    private void onModifica() {
        Integer row = getSelectedRowIndexOrNull();
        if (row == null) {
            JOptionPane.showMessageDialog(this, "Per modificare è necessario prima selezionare una persona.");
            return;
        }

        Persona current = tableModel.getPersonaAt(row);
        EditorPersonaDialog dialog = new EditorPersonaDialog(this, "Modifica Persona", current);
        dialog.setVisible(true);

        Persona updated = dialog.getResult();
        if (updated != null) {
            service.update(row, updated);
            refreshTable();
        }
    }

    private void onElimina() {
        Integer row = getSelectedRowIndexOrNull();
        if (row == null) {
            JOptionPane.showMessageDialog(this, "Per eliminare è necessario prima selezionare una persona.");
            return;
        }

        Persona current = tableModel.getPersonaAt(row);
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Eliminare la persona " + current.getNome() + " " + current.getCognome() + "?",
                "Conferma eliminazione",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            service.delete(row);
            refreshTable();
        }
    }

    private ImageIcon loadIcon(String name) {
        return new ImageIcon(
            getClass().getResource("/it/turing/rubrica/resources/icons/" + name)
        );
    }
}