package monedas.api.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import monedas.api.dominio.Moneda;


@Repository
public interface Monedarepositorio extends JpaRepository<Moneda, Integer> {

}
