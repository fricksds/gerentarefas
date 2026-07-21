package com.estudo.gerentarefa.validator;

import com.estudo.gerentarefa.dto.TarefaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class TarefaValidator {

    public List<String> validaTerra(TarefaDTO dto) {
    List<String> mensagemError = new ArrayList<>();

    if(dto.getTitulo() == null){
        mensagemError.add("Titulo Obrigatorio");
    }else if(dto.getTitulo().length()>100){
        mensagemError.add("Título inválido. Permitido no máximo 100 caracteres");
    }

    if(dto.getDescricao() != null && dto.getDescricao().length()>500){
        mensagemError.add("Descrição inválida. Permitido no máximo 500 caracteres");
    }

    if(dto.getDataTarefa() == null){
        mensagemError.add("Data da tarefa obrigatória");
    }else if (dto.getDataTarefa().isBefore(LocalDateTime.now())){
        mensagemError.add("Data inválida, ela deve estar no futuro");
    }

    return mensagemError;
    }
}
