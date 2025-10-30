package empresaSpring.Empresa.controllers;

import empresaSpring.Empresa.entities.Colaborador;
import empresaSpring.Empresa.services.ColaboradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/colaboradores")
public class ColaboradorController {

    @Autowired
    private ColaboradorService colaboradorService;

    @GetMapping
    public ResponseEntity<List<Colaborador>> findAll(){
    List<Colaborador> list = colaboradorService.findAll();
    return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Colaborador> findById(@PathVariable Long id){
    Colaborador obj = colaboradorService.findById(id);
    return ResponseEntity.ok().body(obj);
    }

    @PostMapping
    public ResponseEntity<Colaborador> insert(@RequestBody Colaborador obj){
    obj = colaboradorService.insert(obj);
    return ResponseEntity.ok().body(obj);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Colaborador> update(@PathVariable Long id, @RequestBody Colaborador obj){
    obj = colaboradorService.update(id,obj);
    return ResponseEntity.ok().body(obj);
    }

    @DeleteMapping(value = "/{id}")
public ResponseEntity<Void> delete(@PathVariable Long id){
    colaboradorService.delete(id);
    return ResponseEntity.noContent().build();
    }



}
