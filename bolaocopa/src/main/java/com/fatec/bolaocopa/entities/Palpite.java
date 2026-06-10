package com.fatec.bolaocopa.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "TBL_PALPITE")
public class Palpite implements java.io.Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String participante;
    private String timeA;
    private String timeB;
    private Integer golsTimeA;
    private Integer golsTimeB;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getParticipante() {
        return participante;
    }
    public void setParticipante(String participante) {
        this.participante = participante;
    }
    public String getTimeA() {
        return timeA;
    }
    public void setTimeA(String timeA) {
        this.timeA = timeA;
    }
    public String getTimeB() {
        return timeB;
    }
    public void setTimeB(String timeB) {
        this.timeB = timeB;
    }
    public Integer getGolsTimeA() {
        return golsTimeA;
    }
    public void setGolsTimeA(Integer golsTimeA) {
        this.golsTimeA = golsTimeA;
    }
    public Integer getGolsTimeB() {
        return golsTimeB;
    }
    public void setGolsTimeB(Integer golsTimeB) {
        this.golsTimeB = golsTimeB;
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Palpite other = (Palpite) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }
 
}
