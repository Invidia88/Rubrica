package it.turing.rubrica;

import it.turing.rubrica.persistence.RubricaFileStore;
import it.turing.rubrica.service.RubricaService;
import it.turing.rubrica.ui.MainFrame;

import javax.swing.*;
import java.io.File;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RubricaService service = new RubricaService(
                    new RubricaFileStore(new File("informazioni.txt"))
            );
            MainFrame frame = new MainFrame(service);
            frame.setVisible(true);
        });
    }
}