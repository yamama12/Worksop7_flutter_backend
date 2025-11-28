package com.yamama.entities;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class ClassMatId implements Serializable {
    private String codMat;
    private Long codClass;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ClassMatId)) return false;
        ClassMatId that = (ClassMatId) o;
        return Objects.equals(codMat, that.codMat) &&
                Objects.equals(codClass, that.codClass);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codMat, codClass);
    }
}