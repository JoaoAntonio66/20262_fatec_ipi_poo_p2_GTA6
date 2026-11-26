package br.com.fatec;

import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Carro implements Comparable<Carro> {
    private String modelo;
    private int potencia;

    public int getTempoDeVolta() {
        return 30 + 6000 / potencia;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Carro outro)) {
            return false;
        }
        return Objects.equals(this.modelo, outro.modelo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.modelo);
    }

    @Override
    public int compareTo(Carro outro) {
        int cmpPotencia = Integer.compare(outro.potencia, this.potencia);
        if (cmpPotencia != 0) {
            return cmpPotencia;
        }
        return this.modelo.compareTo(outro.modelo);
    }

    @Override
    public String toString() {
        return modelo + " (" + potencia + " cv)";
    }
}