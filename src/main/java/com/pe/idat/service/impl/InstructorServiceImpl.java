package com.pe.idat.service.impl;

import com.pe.idat.model.Instructor;
import com.pe.idat.repository.InstructorRepository;
import com.pe.idat.service.InstructorService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class InstructorServiceImpl implements InstructorService {

    @Autowired //Define inyección de dependecia (hasta ahora entiendo que reemplaza el Required
    private InstructorRepository instructorRepository;

    @Override //VS @Autorride
    @Transactional
    public Collection<Instructor> findAll(){
        return (Collection<Instructor>) instructorRepository.findAll();
    }
}
