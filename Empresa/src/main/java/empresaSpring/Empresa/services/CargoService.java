package empresaSpring.Empresa.services;

import empresaSpring.Empresa.entities.Cargo;
import empresaSpring.Empresa.entities.Colaborador;
import empresaSpring.Empresa.repositories.CargoRepository;
import empresaSpring.Empresa.repositories.ColaboradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CargoService {

    @Autowired
    private CargoRepository cargoRepository;

    public List<Cargo> findAll() {return cargoRepository.findAll();}

    public Cargo insert(Cargo obj) { return cargoRepository.save(obj);
    }

}
