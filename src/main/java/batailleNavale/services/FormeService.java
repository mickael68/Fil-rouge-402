package batailleNavale.services;

import batailleNavale.models.Forme;
import batailleNavale.models.Grille;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FormeService {

    private final List<Forme> formes = new ArrayList<>();

    public List<Forme> getAll() {
        return formes;
    }

    public Forme getByIndex(int index) {
        if (index < 0 || index >= formes.size()) {
            throw new IllegalArgumentException("Index invalide : " + index);
        }
        return formes.get(index);
    }

    public void add(Forme f) {
        formes.add(f);
    }

    public void update(int index, Forme f) {
        formes.set(index, f);
    }

    public void delete(int index) {
        Forme f = formes.get(index); // formes = List<Forme>
        formes.remove(f);
    }

}
