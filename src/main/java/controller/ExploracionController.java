package com.itsqmet.controller;

import com.itsqmet.entity.Exploracion;
import com.itsqmet.repository.ExploracionRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/exploraciones")
@CrossOrigin(origins = "*")
public class ExploracionController {

    private final ExploracionRepository exploracionRepository;

    public ExploracionController(ExploracionRepository exploracionRepository) {
        this.exploracionRepository = exploracionRepository;
    }

    @PostMapping
    public Exploracion guardar(@RequestBody Exploracion exploracion) {
        return exploracionRepository.save(exploracion);
    }
}

