package com.alexzavalla.forohub.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.alexzavalla.forohub.model.Topico;
import com.alexzavalla.forohub.repository.TopicoRepository;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

 private final TopicoRepository repository;

 public TopicoController(TopicoRepository repository){
  this.repository = repository;
 }

 @GetMapping
 public List<Topico> listar(){
  return repository.findAll();
 }

 @PostMapping
 public Topico crear(@RequestBody Topico topico){
  return repository.save(topico);
 }

 @DeleteMapping("/{id}")
 public void eliminar(@PathVariable Long id){
  repository.deleteById(id);
 }

}