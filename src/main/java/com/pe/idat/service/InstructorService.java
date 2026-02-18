package com.pe.idat.service;

import com.pe.idat.model.Instructor;

import java.util.Collection;

public interface InstructorService {
    public abstract Collection<Instructor> findAll();
}
