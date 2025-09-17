package com.ganesh.demo.Controller;

import com.ganesh.demo.Entity.Mantra;
import com.ganesh.demo.Service.MantraService;
import com.ganesh.demo.Service.MantraServiceImp;
//import org.hibernate.mapping.List;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mantras")
public class MantraController {

    @Autowired
    private MantraService mantraService;

    @GetMapping("/all")
    public List<Mantra> getAllmantras(){
        return mantraService.getAllMantra();
    }
    @GetMapping("/mantra/")
    public Mantra getMantraById(@RequestParam Long mantraId){
        return mantraService.getMantraById(mantraId);
    }


    @PostMapping("/save")
    public ResponseEntity<Mantra> saveMantra(@RequestBody Mantra mantra){
        Mantra savedMantra=mantraService.saveMantra(mantra);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedMantra);


    }




}
