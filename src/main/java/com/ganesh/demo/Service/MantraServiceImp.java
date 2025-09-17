package com.ganesh.demo.Service;

import java.util.List;

import com.ganesh.demo.Entity.Mantra;
import com.ganesh.demo.Repository.MantraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MantraServiceImp implements MantraService {

    @Autowired
    public MantraRepository mantraRepository;


    @Override
    public List<Mantra> getAllMantra(){
        return mantraRepository.findAll();
    }

    @Override
    public Mantra getMantraById(Long mantraId){
        return mantraRepository.findById(mantraId)
                .orElseThrow(()->new RuntimeException("Mantra not found with id: " +mantraId));
    }
    @Override
    public Mantra saveMantra(Mantra mantra){
        return mantraRepository.save(mantra);
    }

    @Override
    public Mantra updateMantraNameById(Mantra mantra, Long MantraId) {
        Mantra upName = mantraRepository.findById(MantraId).get();
        return mantraRepository.save(upName);
    }
    @Override
    public void deleteMantraById(Mantra mantra, Long MantraId){
         mantraRepository.deleteById(MantraId);
    }

}
