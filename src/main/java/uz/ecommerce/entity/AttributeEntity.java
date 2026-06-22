package uz.ecommerce.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "attributes")
public class AttributeEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    // ATTRIBUTE VALUES
    @OneToMany(mappedBy = "attribute",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<AttributeValueEntity> values = new ArrayList<>();
}
