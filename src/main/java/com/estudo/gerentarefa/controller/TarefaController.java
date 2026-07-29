package com.estudo.gerentarefa.controller;

import com.estudo.gerentarefa.dto.TarefaRequestDTO;
import com.estudo.gerentarefa.dto.TarefaResponseDTO;
import com.estudo.gerentarefa.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefa")
public class TarefaController {

    @Autowired
    private TarefaService service;

    @PostMapping("/criar")
    public List<String> criarTarefa(@RequestBody TarefaRequestDTO dto) {
        return service.criarTarefa(dto);
    }

    @GetMapping("/listar")
    public List<TarefaResponseDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{idTarefa}")
    public TarefaResponseDTO recuperarPorId(@PathVariable Long idTarefa) {
        return service.recuperarPorId(idTarefa);
    }
}