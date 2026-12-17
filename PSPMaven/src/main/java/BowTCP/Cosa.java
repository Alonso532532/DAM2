package BowTCP;

import java.io.Serializable;

public class Cosa implements Serializable {
    String cosa;

    public Cosa(String cosa) {
        this.cosa = cosa;
    }

    @Override
    public String toString() {
        return "Cosa{" +
                "cosa='" + cosa + '\'' +
                '}';
    }
}
