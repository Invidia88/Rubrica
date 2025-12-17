package it.turing.rubrica.service;

import it.turing.rubrica.model.Persona;
import it.turing.rubrica.persistence.RubricaFileStore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RubricaService {
    private final RubricaFileStore store;
    private final List<Persona> persone;

    public RubricaService(RubricaFileStore store) {
        this.store = store;
        this.persone = new ArrayList<>(store.load());
    }

    public List<Persona> getAll() {
        return Collections.unmodifiableList(persone);
    }

    public void add(Persona p) {
        persone.add(p);
        store.saveAll(persone);
    }

    public void update(int index, Persona updated) {
        persone.set(index, updated);
        store.saveAll(persone);
    }

    public void delete(int index) {
        persone.remove(index);
        store.saveAll(persone);
    }
}