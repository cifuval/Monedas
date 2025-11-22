package monedas.api.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import monedas.api.dominio.Pais;
import monedas.api.repositorios.Paisrepositorio;

import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/paises")
public class Paiscontrolador {

    @Autowired
    private Paisrepositorio repositorio;

    @RequestMapping(value="/listar", method= RequestMethod.GET)
    public List<Pais> Listar() {
        return repositorio.findAll();
    }

    @RequestMapping(value= "/agregar", method=RequestMethod.POST)
    public Pais agregar(@RequestBody Pais pais) {
        pais.setId(0);
        return repositorio.save(pais);
    }

    @RequestMapping(value= "/modificar", method=RequestMethod.PUT)
    public Pais modificar(@RequestBody Pais pais) {
        if (repositorio.findById(pais.getId()).isPresent()) {
            return repositorio.save(pais);
        } else {
            return null;
        }
    }

    @RequestMapping(value= "/eliminar/{id}", method=RequestMethod.DELETE)
    public boolean  eliminar(@PathVariable int id) {
        if (repositorio.findById(id).isPresent()) {
            repositorio.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    

}