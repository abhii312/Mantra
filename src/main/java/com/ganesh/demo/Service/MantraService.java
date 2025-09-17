package com.ganesh.demo.Service;

import com.ganesh.demo.Entity.Mantra;

import java.util.List;

public interface MantraService {
    List<Mantra> getAllMantra();
    Mantra getMantraById(Long mantraId);
    Mantra saveMantra(Mantra mantra);
    Mantra updateMantraNameById(Mantra mantra,Long mantraId);

    void deleteMantraById(Mantra mantra, Long mantraId);

}
