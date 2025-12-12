package ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.Objects;

@Entity
@DiscriminatorValue("BOOK")
public class BookEntity extends PublicationEntity {

    @Column(name = "author")
    private String author;

    public BookEntity() {
        super();
    }

    public BookEntity(String title, double price, int copies,
                      String isbn10, String description, String author) {
        super(title, price, copies, isbn10, description);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookEntity that)) return false;
        if (!super.equals(o)) return false;
        return Objects.equals(getAuthor(), that.getAuthor());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getAuthor());
    }

    @Override
    public String toString() {
        return "BookEntity{" +
                "author='" + author + '\'' +
                "} " + super.toString();
    }
}