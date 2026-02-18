package com.pe.idat.controller;

import com.pe.idat.model.Instructor;
import com.pe.idat.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping() //Puedes colocal una ruta madre
public class InstructorController {

    @Autowired //Define que es una inyección de dependencia VS @RequiredArgContructor
    private InstructorService instructorService;

    @GetMapping("/listar_public")
    public ResponseEntity<?> listarPUBLIC(){
        Collection<Instructor> itemsInstructor = instructorService.findAll();
        if(itemsInstructor.isEmpty()){
            return  new ResponseEntity<>(itemsInstructor, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(itemsInstructor, HttpStatus.OK);
    }

    @GetMapping("/listar_admin")
    public ResponseEntity<?> listarADMIN(){
        Collection<Instructor> itemsInstructor = instructorService.findAll();
        if(itemsInstructor.isEmpty()){
            return  new ResponseEntity<>(itemsInstructor, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(itemsInstructor, HttpStatus.OK);
    }

    @GetMapping("/listar_user")
    public ResponseEntity<?> listarUSER(){
        Collection<Instructor> itemsInstructor = instructorService.findAll();
        if(itemsInstructor.isEmpty()){
            return  new ResponseEntity<>(itemsInstructor, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(itemsInstructor, HttpStatus.OK);
    }
}
