package com.project.bookmyshow.controller;

import com.project.bookmyshow.dto.TheaterDto;
import com.project.bookmyshow.service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theaters")
public class TheaterController {

    @Autowired
    private TheaterService theaterService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<TheaterDto> create(@RequestBody TheaterDto dto){
        return new ResponseEntity<>(theaterService.createTheater(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TheaterDto>> getAll(){
        return ResponseEntity.ok(theaterService.getAllTheaters());


    }
    @GetMapping("/{id}")
    public ResponseEntity<TheaterDto> getById(@PathVariable Long id){
        return ResponseEntity.ok(theaterService.getTheaterById(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<TheaterDto> update(@PathVariable Long id, @RequestBody TheaterDto dto){
        return ResponseEntity.ok(theaterService.updateTheater(id,dto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping
    public ResponseEntity<String> delete(@PathVariable Long id){
        theaterService.deleteTheater(id);
        return ResponseEntity.ok("Theater deleted");
    }
}
