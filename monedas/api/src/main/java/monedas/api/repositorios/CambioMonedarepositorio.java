package monedas.api.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import monedas.api.dominio.CambioMoneda;
import java.util.Date;
import java.util.List;

@Repository
public interface CambioMonedarepositorio extends JpaRepository<CambioMoneda, Integer> {

    List<CambioMoneda> findByMonedaIdAndFechaBetween(
        int monedaId,
        Date fechaInicio,
        Date fechaFin
    );

}
