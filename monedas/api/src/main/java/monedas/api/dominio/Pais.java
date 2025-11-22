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
@Table(name = "Pais")
public class Pais {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "Id")
    private int id;

    @Column(name = "Pais",length=50,unique=true)
    private String pais;

    @Column(name = "Codigoalfa2",length=5,unique=true)
    private String codigo2;

    @Column(name = "Codigoalfa3",length=5,unique=true)
    private String codigos3;

    @ManyToOne
    @JoinColumn(name = "Idmoneda", referencedColumnName = "Id",nullable=false)
    private Moneda moneda;

/*     @Column(name = "Mapa")
    private String mapa;

    @Column(name = "Bandera")
    private String bandera; */

    public Pais() {
    }

    public Pais(int id, String pais, String codigo2, String codigo3, String mapa,
            String bandera, Moneda moneda) {
        this.id = id;
        this.pais = pais;
        this.codigo2 = codigo2;
        this.codigos3 = codigo3;
/*         this.mapa = mapa;
        this.bandera = bandera; */
        this.moneda = moneda;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getCodigoAlfa2() {
        return codigo2;
    }

    public void setCodigoAlfa2(String codigo2) {
        this.codigo2 = codigo2;
    }

    public String getCodigoAlfa3() {
        return codigos3;
    }

    public void setCodigoAlfa3(String codigo3) {
        this.codigos3 = codigo3;
    }

/*     public String getMapa() {
        return mapa;
    }

    public void setMapa(String mapa) {
        this.mapa = mapa;
    }

    public String getBandera() {
        return bandera;
    }

    public void setBandera(String bandera) {
        this.bandera = bandera;
    } */

    public Moneda getMoneda() {
        return moneda;
    }

    public void setMoneda(Moneda moneda) {
        this.moneda = moneda;
    }
}
