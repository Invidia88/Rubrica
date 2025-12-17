package it.turing.rubrica.ui;

import it.turing.rubrica.model.Persona;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class PersonaTableModel extends AbstractTableModel {

    private final String[] columns = {"Nome", "Cognome", "Telefono"};
    private List<Persona> persone = new ArrayList<>();

    public void setPersone(List<Persona> persone) {
        this.persone = new ArrayList<>(persone);
        fireTableDataChanged();
    }

    public Persona getPersonaAt(int row) {
        return persone.get(row);
    }

    @Override
    public int getRowCount() {
        return persone.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Persona p = persone.get(rowIndex);
        switch (columnIndex) {
            case 0: return p.getNome();
            case 1: return p.getCognome();
            case 2: return p.getTelefono();
            default: return "";
        }
    }
}