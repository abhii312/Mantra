package com.ganesh.demo.Repository;


import com.ganesh.demo.Entity.Mantra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface MantraRepository extends JpaRepository<Mantra, Long> {
}
