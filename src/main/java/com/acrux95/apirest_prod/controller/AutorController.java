package com.acrux95.apirest_prod.controller;

import com.acrux95.apirest_prod.dto.AutorDTO;
import com.acrux95.apirest_prod.entity.Autor;
import com.acrux95.apirest_prod.service.AutorService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/autores")
public class AutorController {

    private final AutorService autorService;
    private final ModelMapper modelMapper;

    public AutorController(AutorService autorService, ModelMapper modelMapper) {
        this.autorService = autorService;
        this.modelMapper = modelMapper;
    }

    //POST
    //http://localhost:8080/autores
    @PostMapping
    public ResponseEntity<AutorDTO> save(@RequestBody AutorDTO autorDTO) {

        // DTO a Autor
        Autor autor = modelMapper.map(autorDTO, Autor.class);

        //guardado en BDD
        return new ResponseEntity<>(modelMapper.map(autorService.save(autor), AutorDTO.class), HttpStatus.CREATED);
    }

    //GET
    //http://localhost:8080/autores
    @GetMapping
    public ResponseEntity<List<AutorDTO>> findAll() {
        List<AutorDTO> autorDTOS = autorService.findAll().stream().map(
                autor -> {
                    return modelMapper.map(autor, AutorDTO.class);
                }
        ).collect(Collectors.toList());
        if (autorDTOS.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(autorDTOS);
    }

    //GET by Id
    //http://localhost:8080/autores/1
    @GetMapping("/{id}")
    public ResponseEntity<AutorDTO> findById(@PathVariable Long id) {
        Optional<Autor> autorOptional = autorService.findById(id);

        return autorOptional.map(
                autorDB -> {
                    return ResponseEntity.ok(modelMapper.map(autorDB, AutorDTO.class));
                }
        ).orElseGet(
                () -> ResponseEntity.notFound().build());
    }

    //PUT
    //http://localhost:8080/autores
    @PutMapping
    public ResponseEntity<AutorDTO> update(@RequestBody AutorDTO autorDTO) {
            //DTO a Autor
            Autor autor = modelMapper.map(autorDTO, Autor.class);

            return autorService.update(autor).map(
                autorUpdated -> {
                    //Autor a DTO
                    return ResponseEntity.ok(modelMapper.map(autorUpdated, AutorDTO.class));
                }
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
