package com.yamama.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Embeddable
public class AbsenceId implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // IMPORTANT: Utiliser exactement les noms de colonnes de la base de données
    @Column(name = "codMat")
    private String codMat;
    
    @Column(name = "nce")
    private String nce;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "datea")  // ← Pas "date_a" mais "datea"
    private Date dateA;
    
    public AbsenceId() {}
    
    public AbsenceId(String codMat, String nce, Date dateA) {
        this.codMat = codMat;
        this.nce = nce;
        this.dateA = dateA;
    }
    
    public String getCodMat() {
        return codMat;
    }
    
    public void setCodMat(String codMat) {
        this.codMat = codMat;
    }
    
    public String getNce() {
        return nce;
    }
    
    public void setNce(String nce) {
        this.nce = nce;
    }
    
    public Date getDateA() {
        return dateA;
    }
    
    public void setDateA(Date dateA) {
        this.dateA = dateA;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AbsenceId)) return false;
        AbsenceId that = (AbsenceId) o;
        return Objects.equals(codMat, that.codMat)
                && Objects.equals(nce, that.nce)
                && Objects.equals(dateA, that.dateA);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(codMat, nce, dateA);
    }
    
    @Override
    public String toString() {
        return "AbsenceId{" +
                "codMat='" + codMat + '\'' +
                ", nce='" + nce + '\'' +
                ", dateA=" + dateA +
                '}';
    }
}