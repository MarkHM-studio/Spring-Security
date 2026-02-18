package com.pe.idat.repository;

import com.pe.idat.model.Instructor;
import org.springframework.data.repository.CrudRepository;

public interface InstructorRepository extends CrudRepository<Instructor, Long> {
    //CrudRepository vs JpaRepository
}
