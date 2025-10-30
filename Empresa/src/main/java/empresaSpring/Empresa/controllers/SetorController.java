package empresaSpring.Empresa.controllers;

import empresaSpring.Empresa.entities.Setor;
import empresaSpring.Empresa.services.SetorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/setores")
public class SetorController {

    @Autowired
    private SetorService setorService;

    @GetMapping
    public ResponseEntity<List<Setor>> findAll(){
        List<Setor> list = setorService.findAll();
        return ResponseEntity.ok().body(list);
    }



}
