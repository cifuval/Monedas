package monedas.api.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import monedas.api.dominio.Moneda;
import monedas.api.repositorios.Monedarepositorio;

import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/moneda")
public class Monedacontrolador {

    @Autowired
    private Monedarepositorio repositorio;

    @RequestMapping(value="/listar", method=RequestMethod.GET)
    public List<Moneda> Listar() {
        return repositorio.findAll();
    }

    @RequestMapping(value="/agregar", method=RequestMethod.POST)
    public Moneda agregar(@RequestBody Moneda moneda) {
        moneda.setId(0);
        return repositorio.save(moneda);
    }

    @RequestMapping(value= "/modificar", method=RequestMethod.PUT)
    public Moneda modificar(@RequestBody Moneda moneda) {
        if (repositorio.findById(moneda.getId()).isPresent()) {
            return repositorio.save(moneda);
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