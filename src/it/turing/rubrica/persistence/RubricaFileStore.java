package it.turing.rubrica.persistence;

import it.turing.rubrica.model.Persona;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RubricaFileStore {
    private final File file;

    public RubricaFileStore(File file) {
        this.file = file;
    }

    public List<Persona> load() {
        List<Persona> persone = new ArrayList<>();
        if (!file.exists()) return persone;

        try (Scanner scanner = new Scanner(file, "UTF-8")) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(";");
                if (parts.length != 5) continue;

                int eta;
                try {
                    eta = Integer.parseInt(parts[4]);
                } catch (NumberFormatException e) {
                    continue;
                }

                persone.add(new Persona(parts[0], parts[1], parts[2], parts[3], eta));
            }
        } catch (FileNotFoundException e) {
            // ok: rubrica vuota
        }

        return persone;
    }

    public void saveAll(List<Persona> persone) {
        try (PrintStream out = new PrintStream(file, StandardCharsets.UTF_8)) {
            for (Persona p : persone) {
                out.printf("%s;%s;%s;%s;%d%n",
                        safe(p.getNome()),
                        safe(p.getCognome()),
                        safe(p.getIndirizzo()),
                        safe(p.getTelefono()),
                        p.getEta());
            }
        } catch (Exception e) {
            throw new RuntimeException("Errore salvataggio file: " + file.getAbsolutePath(), e);
        }
    }

    private String safe(String s) {
        return s == null ? "" : s.replace(";", ",");
    }
}