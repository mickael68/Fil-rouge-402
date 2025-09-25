package batailleNavale.controllers;

import batailleNavale.models.Forme;

import batailleNavale.services.FormeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/formes")
public class FormesController {

    private final FormeService service;

    public FormesController(FormeService service) {
        this.service = service;
    }

    // -------------------- GET ALL --------------------
    @GetMapping
    public List<Forme> getAll() {
        return service.getAll();
    }

    // -------------------- GET BY INDEX --------------------
    @GetMapping("/{index}")
    public ResponseEntity<Forme> getOne(@PathVariable("index") int index) {
        Forme f = service.getByIndex(index);
        if (f == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(f);
    }

    // -------------------- POST --------------------
    @PostMapping
    public ResponseEntity<Forme> add(@RequestBody Forme f) {
        service.add(f);
        return ResponseEntity.status(HttpStatus.CREATED).body(f);
    }

    // -------------------- PUT --------------------
    @PutMapping("/{index}")
    public void update(@PathVariable("index") int index, @RequestBody Forme f) {
        service.update(index, f);
    }

    // -------------------- DELETE --------------------
    @DeleteMapping("/{index}")
    public void delete(@PathVariable("index") int index) {
        service.delete(index);
    }

}
