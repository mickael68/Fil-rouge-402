package batailleNavale.controllers;

import batailleNavale.models.Grille;
import batailleNavale.models.Forme;
import batailleNavale.services.GrilleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/grilles")
public class GrillesController {
    private final GrilleService service;

    public GrillesController(GrilleService service) {
        this.service = service;
    }

    @GetMapping
    public List<Grille> getAll() {
        return service.getAll();
    }

    @PostMapping
    public void add(@RequestBody Grille g) {
        service.add(g);
    }

    @GetMapping("/{index}")
    public Grille getOne(@PathVariable int index) {
        return service.getByIndex(index);
    }

    @PutMapping("/{index}")
    public void update(@PathVariable int index, @RequestBody Grille g) {
        service.update(index, g);
    }

    @DeleteMapping("/{index}")
    public void delete(@PathVariable int index) {
        service.delete(index);
    }

    @PostMapping("/{index}/formes")
    public void addForme(@PathVariable int index, @RequestBody Forme f) {
        service.addForme(index, f);
    }

    @GetMapping("/{index}/formes")
    public List<Forme> getFormes(@PathVariable int index) {
        return service.getFormes(index);
    }
}
