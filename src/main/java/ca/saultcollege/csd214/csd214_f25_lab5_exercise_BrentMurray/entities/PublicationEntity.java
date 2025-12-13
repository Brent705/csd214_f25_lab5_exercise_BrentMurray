package ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import java.util.Objects;

@Entity
public abstract class PublicationEntity extends ProductEntity {

    @Column(name = "title")
    private String title;

    @Column(name = "price", nullable = false)
    private double price;

    @Column(name = "copies")
    private int copies;

    @Column(name = "isbn_10")
    private String isbn10;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "name")
    private String name;

    public PublicationEntity() {
        super();
    }

    public PublicationEntity(String title, double price, int copies,
                             String isbn10, String description) {
        super();
        this.title = title;
        this.price = price;
        this.copies = copies;
        this.isbn10 = isbn10;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getCopies() {
        return copies;
    }

    public void setCopies(int copies) {
        this.copies = copies;
    }

    public String getIsbn10() {
        return isbn10;
    }

    public void setIsbn10(String isbn10) {
        this.isbn10 = isbn10;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PublicationEntity that)) return false;
        if (!super.equals(o)) return false;
        return Double.compare(getPrice(), that.getPrice()) == 0 &&
                getCopies() == that.getCopies() &&
                Objects.equals(getTitle(), that.getTitle()) &&
                Objects.equals(getIsbn10(), that.getIsbn10()) &&
                Objects.equals(getDescription(), that.getDescription());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getTitle(), getPrice(),
                getCopies(), getIsbn10(), getDescription());
    }

    @Override
    public String toString() {
        return "PublicationEntity{" +
                "title='" + title + '\'' +
                ", price=" + price +
                ", copies=" + copies +
                ", isbn10='" + isbn10 + '\'' +
                ", description='" + description + '\'' +
                "} " + super.toString();
    }
}