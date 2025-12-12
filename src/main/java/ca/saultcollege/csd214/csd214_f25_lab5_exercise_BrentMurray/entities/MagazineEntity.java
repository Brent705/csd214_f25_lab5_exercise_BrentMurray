package ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.Date;
import java.util.Objects;

@Entity
@DiscriminatorValue("MAGAZINE")
public class MagazineEntity extends PublicationEntity {

    @Column(name = "order_qty")
    private int orderQty;

    @Column(name = "current_issue")
    private Date currentIssue;

    public MagazineEntity() {
        super();
    }

    public MagazineEntity(String title, double price, int copies,
                          String isbn10, String description,
                          int orderQty, Date currentIssue) {
        super(title, price, copies, isbn10, description);
        this.orderQty = orderQty;
        this.currentIssue = currentIssue;
    }

    public int getOrderQty() {
        return orderQty;
    }

    public void setOrderQty(int orderQty) {
        this.orderQty = orderQty;
    }

    public Date getCurrentIssue() {
        return currentIssue;
    }

    public void setCurrentIssue(Date currentIssue) {
        this.currentIssue = currentIssue;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MagazineEntity that)) return false;
        if (!super.equals(o)) return false;
        return getOrderQty() == that.getOrderQty() &&
                Objects.equals(getCurrentIssue(), that.getCurrentIssue());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getOrderQty(), getCurrentIssue());
    }

    @Override
    public String toString() {
        return "MagazineEntity{" +
                "orderQty=" + orderQty +
                ", currentIssue=" + currentIssue +
                "} " + super.toString();
    }
}