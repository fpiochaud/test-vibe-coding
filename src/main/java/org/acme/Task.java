package org.acme;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import io.quarkus.hibernate.orm.panache.PanacheEntity;

@Entity
public class Task extends PanacheEntity {
    @NotBlank(message = "Title must not be blank")
    public String title;
    public String description;
    public boolean completed;
}
