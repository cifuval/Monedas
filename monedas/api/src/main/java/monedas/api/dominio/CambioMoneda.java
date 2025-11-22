package monedas.api.dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "Cambiomoneda")
public class CambioMoneda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private int id;

    @Column(name = "Fecha", nullable = false)
    private java.util.Date fecha;

    @Column(name = "Cambio" , nullable = false)
    private float cambio;

    @ManyToOne
    @JoinColumn(name = "Idmoneda", referencedColumnName = "Id",nullable=false)
    private Moneda moneda;


    public CambioMoneda() {
    }

    public CambioMoneda( int id, java.util.Date fecha, float cambio, Moneda moneda) {
        this.id = id;
        this.fecha = fecha;
        this.cambio = cambio;
        this.moneda = moneda;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public java.util.Date getFecha() {
        return fecha;
    }

    public void setFecha(java.util.Date fecha) {
        this.fecha = fecha;
    }

    public float getCambio() {
        return cambio;
    }

    public void setCambio(float cambio) {
        this.cambio = cambio;
    }

    public Moneda getMoneda() {
        return moneda;
    }

    public void setMoneda(Moneda moneda) {
        this.moneda = moneda;
    }

}
