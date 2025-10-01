package com.acrux95.apirest_prod.controller;

import com.acrux95.apirest_prod.dto.AutorDTO;
import com.acrux95.apirest_prod.entity.Autor;
import com.acrux95.apirest_prod.service.AutorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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
    public ResponseEntity<AutorDTO> save(@RequestBody AutorDTO autorDTO) {

        // DTO a Autor
        Autor autor = new Autor();
        autor.setNombre(autorDTO.getNombre());
        autor.setApellido(autorDTO.getApellido());
        autor.setTelefono(autorDTO.getTelefono());

        //guardado en BDD
        Autor autorSaved = autorService.save(autor);

        //Autor a AutorDTO
        AutorDTO autorDTOSaved = new AutorDTO();
        autorDTOSaved.setId(autorSaved.getId());
        autorDTOSaved.setNombre(autorSaved.getNombre());
        autorDTOSaved.setApellido(autorSaved.getApellido());
        autorDTOSaved.setTelefono(autorSaved.getTelefono());

        return new ResponseEntity<>(autorDTOSaved, HttpStatus.CREATED);
    }

    //GET
    //http://localhost:8080/autores
    @GetMapping
    public ResponseEntity<List<AutorDTO>> findAll() {
        List<AutorDTO> autorDTOS = autorService.findAll().stream().map(
                autor -> {
                    AutorDTO autorDTO = new AutorDTO();
                    autorDTO.setId(autor.getId());
                    autorDTO.setNombre(autor.getNombre());
                    autorDTO.setApellido(autor.getApellido());
                    autorDTO.setTelefono(autor.getTelefono());
                    return autorDTO;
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
                    AutorDTO autorDTO = new AutorDTO();
                    autorDTO.setId(autorDB.getId());
                    autorDTO.setNombre(autorDB.getNombre());
                    autorDTO.setApellido(autorDB.getApellido());
                    autorDTO.setTelefono(autorDB.getTelefono());
                    return ResponseEntity.ok(autorDTO);
                }
        ).orElseGet(
                () -> ResponseEntity.notFound().build());
    }

    //PUT
    //http://localhost:8080/autores
    @PutMapping
    public ResponseEntity<AutorDTO> update(@RequestBody AutorDTO autorDTO) {
            //DTO a Autor
            Autor autor = new Autor();
            autor.setId(autorDTO.getId());
            autor.setNombre(autorDTO.getNombre());
            autor.setApellido(autorDTO.getApellido());
            autor.setTelefono(autorDTO.getTelefono());

            return autorService.update(autor).map(
                autorUpdated -> {
                    //Autor a DTO
                    AutorDTO autorDTOUpdated = new AutorDTO();
                    autorDTOUpdated.setId(autorUpdated.getId());
                    autorDTOUpdated.setNombre(autorUpdated.getNombre());
                    autorDTOUpdated.setApellido(autorUpdated.getApellido());
                    autorDTOUpdated.setTelefono(autorUpdated.getTelefono());
                    return ResponseEntity.ok(autorDTOUpdated);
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
