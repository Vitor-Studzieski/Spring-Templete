package application.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import application.model.Tarefa;
import application.repository.TarefaRepository;

@Controller
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaRepository tarefaRepository;

    @Autowired
    public TarefaController(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    @GetMapping("/list")
    public String list(Model ui) {
        ui.addAttribute("tarefas", tarefaRepository.findAll());
        return "list";
    }

    @PostMapping("/insert")
    public String add(@RequestParam("tarefa") String nomeTarefa) {
        Tarefa novaTarefa = new Tarefa();
        novaTarefa.setNome(nomeTarefa);
        tarefaRepository.save(novaTarefa);
        return "redirect:/tarefas/list";
    }

    @GetMapping("/update")
    public String update(@RequestParam("id") long id, Model ui) {
        Optional<Tarefa> resultado = tarefaRepository.findById(id);

        if (resultado.isEmpty()) {
            return "redirect:/tarefas/list";
        }
        ui.addAttribute("tarefa", resultado.get());
        return "update";
    }

    @PostMapping("/update")
    public String update(
            @RequestParam("id") long id,
            @RequestParam("tarefa") String nome) {
        
        Optional<Tarefa> resultado = tarefaRepository.findById(id);
        if (resultado.isPresent()) {
            resultado.get().setNome(nome);
            tarefaRepository.save(resultado.get());
        }
        
        return "redirect:/tarefas/list";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") long id, Model ui) {
        Optional<Tarefa> resultado = tarefaRepository.findById(id);

        if (resultado.isEmpty()) {
            return "redirect:/tarefas/list";
        }
        ui.addAttribute("tarefa", resultado.get());
        return "delete";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam("id") long id) {
        tarefaRepository.deleteById(id);
        return "redirect:/tarefas/list";
    }
}