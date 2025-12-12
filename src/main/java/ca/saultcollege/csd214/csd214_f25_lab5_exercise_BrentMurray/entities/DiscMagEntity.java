package ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.Date;
import java.util.Objects;

@Entity
@DiscriminatorValue("DISC_MAG")
public class DiscMagEntity extends MagazineEntity {

    @Column(name = "has_disc")
    private boolean hasDisc;

    public DiscMagEntity() {
        super();
    }

    public DiscMagEntity(String title, double price, int copies,
                         String isbn10, String description,
                         int orderQty, Date currentIssue, boolean hasDisc) {
        super(title, price, copies, isbn10, description, orderQty, currentIssue);
        this.hasDisc = hasDisc;
    }

    public boolean isHasDisc() {
        return hasDisc;
    }

    public void setHasDisc(boolean hasDisc) {
        this.hasDisc = hasDisc;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DiscMagEntity that)) return false;
        if (!super.equals(o)) return false;
        return isHasDisc() == that.isHasDisc();
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), isHasDisc());
    }

    @Override
    public String toString() {
        return "DiscMagEntity{" +
                "hasDisc=" + hasDisc +
                "} " + super.toString();
    }
}