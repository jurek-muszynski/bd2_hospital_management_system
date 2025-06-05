package bd2.backend.location;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = Location.class
)
@Entity
@Table(name = "location")
public class Location {

    @Id
    @SequenceGenerator(
            name = "location_sequence",
            sequenceName = "location_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "location_sequence"
    )
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    public Location() {}

    public Location(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }
    // no setter for id

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
