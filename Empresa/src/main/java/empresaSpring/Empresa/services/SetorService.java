package empresaSpring.Empresa.services;

import empresaSpring.Empresa.entities.Setor;
import empresaSpring.Empresa.repositories.SetorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SetorService {

@Autowired
private SetorRepository setorRepository;

public List<Setor> findAll(){ return setorRepository.findAll();}

    public Setor findById(Long id){
Optional<Setor> obj = setorRepository.findById(id);
return obj.get();
    }
    public Setor insert(Setor obj){
        return setorRepository.save(obj);
    }

}
