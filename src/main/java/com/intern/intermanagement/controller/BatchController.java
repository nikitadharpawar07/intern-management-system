package com.intern.intermanagement.controller;

import com.intern.intermanagement.model.Batch;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/batches")
public class BatchController {

    List<Batch> batchList = new ArrayList<>();

    @PostMapping
    public String addBatch(@RequestBody Batch batch) {
        batchList.add(batch);
        return "Batch Added Successfully";
    }

    @GetMapping
    public List<Batch> getAllBatches() {
        return batchList;
    }
}