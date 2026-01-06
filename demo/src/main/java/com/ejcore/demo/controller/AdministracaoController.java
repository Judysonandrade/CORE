package com.ejcore.demo.controller;

import com.ejcore.demo.model.*;
import com.ejcore.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdministracaoController {

    @Autowired
    private MembroRepository membroRepo;

    @Autowired
    private ProjetoRepository projetoRepo;

    @Autowired
    private ComercialRepository comercialRepo;

    @Autowired
    private TransacaoRepository transacaoRepo;


    // --- MÉTODOS PARA MEMBROS ---

    @PostMapping("/membros")
    public Membro cadastrarMembro(@RequestBody Membro m) {
        if (m == null) {
            throw new IllegalArgumentException("Membro não pode ser nulo");
        }
        return membroRepo.save(m);
    }

    @GetMapping("/membros")
    public List<Membro> listarMembros() {
        return membroRepo.findAll();
    }

    // --- MÉTODOS PARA PROJETOS ---

    @PostMapping("/projetos")
    public Projeto criarProjeto(@RequestBody Projeto p) {
        if (p == null) {
            throw new IllegalArgumentException("Projeto não pode ser nulo");
        }
        return projetoRepo.save(p);
    }

    @GetMapping("/projetos")
    public List<Projeto> listarProjetos() {
        return projetoRepo.findAll();
    }

    // -- METODOS PARA COMERCIAL ---
    @PostMapping("/comerciais")
    public Comercial criarComercial(@RequestBody Comercial c) {
        if (c == null) {
            throw new IllegalArgumentException("Comercial não pode ser nulo");
        }
        return comercialRepo.save(c);
    }
    @GetMapping("/comerciais")
    public List<Comercial> listarComerciais() {
        return comercialRepo.findAll();
    }

    // -- METODOS PARA TRANSACOES ---
    @PostMapping("/transacoes")
    public Transacao criarTransacao(@RequestBody Transacao t) {
        if (t == null) {
            throw new IllegalArgumentException("Transação não pode ser nulo");
        }
        return transacaoRepo.save(t);
    }
    @GetMapping("/transacoes")
    public List<Transacao> listarTransacoes() {
        return transacaoRepo.findAll();
    }
}