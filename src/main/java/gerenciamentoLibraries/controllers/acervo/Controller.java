package gerenciamentoLibraries.controllers.acervo;


import gerenciamentoLibraries.data.Repository;
import gerenciamentoLibraries.data.RepositoryUser;
import gerenciamentoLibraries.domain.Acervo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/acervo_bb")
public class Controller {

    @Autowired
    private Repository repository;

    @Autowired
    private RepositoryUser repositoryUser;

    @GetMapping
    public List<Acervo>listar(){
        return repository.findAll();
    }

    @PostMapping
    public Acervo save(@RequestBody Acervo acervo_bb){
        return repository.save(acervo_bb);

    }

}
