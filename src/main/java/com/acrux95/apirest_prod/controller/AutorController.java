package com.acrux95.apirest_prod.controller;

import com.acrux95.apirest_prod.entity.Autor;
import com.acrux95.apirest_prod.service.AutorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/autores")
public class AutorController {

    private AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    //POST
    //http://localhost:8080/autores
    @PostMapping
    public ResponseEntity<Autor> save(@RequestBody Autor autor) {
        return new ResponseEntity<>(autorService.save(autor), HttpStatus.CREATED);
    }

    //GET
    //http://localhost:8080/autores
    @GetMapping
    public ResponseEntity<List<Autor>> findAll() {
        return ResponseEntity.ok(autorService.findAll());
    }

    //GET by Id
    //http://localhost:8080/autores/1
    @GetMapping("/{id}")
    public ResponseEntity<Autor> findById(@PathVariable Long id) {
        Optional<Autor> autorOptional = autorService.findById(id);
        return autorOptional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    //PUT
    //http://localhost:8080/autores
    @PutMapping
    public ResponseEntity<Autor> update(@RequestBody Autor autor) {
        return autorService.update(autor).map(
                ResponseEntity::ok
        ).orElseGet(
                () -> ResponseEntity.notFound().build()
        );
    }

    //DELETE
    //http://localhost:8080/autores/id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        if(autorService.deleteById(id))
            return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }
}
