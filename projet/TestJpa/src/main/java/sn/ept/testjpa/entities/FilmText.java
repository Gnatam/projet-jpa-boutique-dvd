package sn.ept.testjpa.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "film_text", catalog = "stock")
public class FilmText {

    @Id
    @Column(name = "film_id", nullable = false)
    private Integer filmId;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Column(name = "description", columnDefinition = "text")
    private String description;

    public Integer getFilmId() { return filmId; }
    public void setFilmId(Integer filmId) { this.filmId = filmId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

}
