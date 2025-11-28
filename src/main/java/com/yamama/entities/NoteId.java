package com.yamama.entities;


import java.io.Serializable;
import jakarta.persistence.Embeddable;

@Embeddable
public class NoteId implements Serializable {

    private static final long serialVersionUID = 1L;
    private String codMat;
    private String nce;

    public NoteId() {}

    public NoteId(String codMat, String nce) {
        this.codMat = codMat;
        this.nce = nce;
    }

    // AJOUTEZ LES GETTERS ET SETTERS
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

    // AJOUTEZ equals() et hashCode()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NoteId)) return false;
        NoteId that = (NoteId) o;
        return java.util.Objects.equals(codMat, that.codMat)
                && java.util.Objects.equals(nce, that.nce);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(codMat, nce);
    }
}