package com.jidnyasatoday.backend.controller;

import com.jidnyasatoday.backend.model.Progress;
import com.jidnyasatoday.backend.service.ProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/progress")
public class ProgressController {

    @Autowired
    private ProgressService service;

    @GetMapping("/{studentId}")
    public List<Progress> get(@PathVariable Long studentId) {
        return service.getByStudent(studentId);
    }
}