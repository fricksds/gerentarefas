package com.estudo.gerentarefa.controller;

import com.estudo.gerentarefa.dto.TarefaDTO;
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
    public List<String> criarTarefa(@RequestBody TarefaDTO dto) {

        return service.criarTarefa(dto);
    }


}
