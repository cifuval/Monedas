package monedas.api.controlador;

import java.util.List;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import monedas.api.dominio.CambioMoneda;
import monedas.api.repositorios.CambioMonedarepositorio;

import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/Cambiomoneda")
public class CambioMonedacontrolador {

    @Autowired
    private CambioMonedarepositorio repositorio;

    @RequestMapping(value="/listar", method=RequestMethod.GET)
    public List<CambioMoneda> Listar() {
        return repositorio.findAll();
    }

    @RequestMapping(value= "/agregar", method=RequestMethod.POST)
    public CambioMoneda agregar(@RequestBody CambioMoneda cambioMoneda) {
        cambioMoneda.setId(0);
        return repositorio.save(cambioMoneda);
    }

    @RequestMapping(value= "/modificar", method=RequestMethod.PUT)
    public CambioMoneda modificar(@RequestBody CambioMoneda cambioMoneda) {
        if (repositorio.findById(cambioMoneda.getId()).isPresent()) {
            return repositorio.save(cambioMoneda);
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

    @RequestMapping(value = "/buscar", method = RequestMethod.GET)
    public List<CambioMoneda> buscarPorRango(
        @RequestParam int idMoneda,
        @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date fechaInicio,
        @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date fechaFin){
        return repositorio.findByMonedaIdAndFechaBetween(idMoneda, fechaInicio, fechaFin);
    }

}
