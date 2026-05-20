package com.intern.intermanagement.controller;

import com.intern.intermanagement.model.Intern;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/interns")
public class InternController {

    List<Intern> internList = new ArrayList<>();

    @PostMapping
    public String addIntern(@RequestBody Intern intern) {
        internList.add(intern);
        return "Intern Added Successfully";
    }

    @GetMapping
    public List<Intern> getAllInterns() {
        return internList;
    }
}