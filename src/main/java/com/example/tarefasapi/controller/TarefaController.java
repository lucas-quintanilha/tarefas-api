package com.example.tarefasapi.controller;

import com.example.tarefasapi.model.Tarefa;
import com.example.tarefasapi.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tarefas")
@CrossOrigin(origins = "*")
public class TarefaController {
    
    @Autowired
    private TarefaRepository tarefaRepository;
    
    @PostMapping
    public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa tarefa) {
        try {
            System.out.println("Criando tarefa: " + tarefa.getNome());
            Tarefa novaTarefa = tarefaRepository.save(tarefa);
            return new ResponseEntity<>(novaTarefa, HttpStatus.CREATED);
        } catch (Exception e) {
            System.out.println("Erro ao criar tarefa: " + e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Tarefa>> listarTodasTarefas() {
        try {
            List<Tarefa> tarefas = tarefaRepository.findAll();
            System.out.println("Encontradas " + tarefas.size() + " tarefas");
            return new ResponseEntity<>(tarefas, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("Erro ao listar tarefas: " + e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarTarefaPorId(@PathVariable("id") Long id) {
        try {
            System.out.println("Buscando tarefa com ID: " + id);
            Optional<Tarefa> tarefaData = tarefaRepository.findById(id);
            
            if (tarefaData.isPresent()) {
                Tarefa tarefa = tarefaData.get();
                System.out.println("Tarefa encontrada: " + tarefa.getNome());
                return new ResponseEntity<>(tarefa, HttpStatus.OK);
            } else {
                System.out.println("Tarefa não encontrada para ID: " + id);
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            System.out.println("Erro ao buscar tarefa por ID " + id + ": " + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable("id") Long id, @RequestBody Tarefa tarefaAtualizada) {
        try {
            System.out.println("Atualizando tarefa ID: " + id);
            Optional<Tarefa> tarefaData = tarefaRepository.findById(id);
            
            if (tarefaData.isPresent()) {
                Tarefa tarefa = tarefaData.get();
                tarefa.setNome(tarefaAtualizada.getNome());
                tarefa.setDataEntrega(tarefaAtualizada.getDataEntrega());
                tarefa.setResponsavel(tarefaAtualizada.getResponsavel());
                
                Tarefa tarefaSalva = tarefaRepository.save(tarefa);
                System.out.println("Tarefa atualizada: " + tarefaSalva.getNome());
                return new ResponseEntity<>(tarefaSalva, HttpStatus.OK);
            } else {
                System.out.println("Tarefa não encontrada para atualização: " + id);
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            System.out.println("Erro ao atualizar tarefa: " + e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deletarTarefa(@PathVariable("id") Long id) {
        try {
            System.out.println("Deletando tarefa ID: " + id);
            if (tarefaRepository.existsById(id)) {
                tarefaRepository.deleteById(id);
                System.out.println("Tarefa deletada com sucesso: " + id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } else {
                System.out.println("Tarefa não encontrada para deletar: " + id);
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            System.out.println("Erro ao deletar tarefa: " + e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}