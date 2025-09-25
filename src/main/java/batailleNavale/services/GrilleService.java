package batailleNavale.services;

import batailleNavale.models.Grille;
import batailleNavale.models.Forme;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GrilleService {
    private final List<Grille> grilles = new ArrayList<>();

    public List<Grille> getAll() {
        return grilles;
    }

    public void add(Grille g) {
        grilles.add(g);
    }

    public Grille getByIndex(int index) {
        return grilles.get(index);
    }

    public void update(int index, Grille g) {
        grilles.set(index, g);
    }

    public void delete(int index) {
        grilles.remove(index);
    }

    public void addForme(int index, Forme f) {
        grilles.get(index).ajouterForme(f);
    }

    public List<Forme> getFormes(int index) {
        return grilles.get(index).getFormes();
    }
}
