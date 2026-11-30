package tn.esprit.wajedguermessi4emiot3.Domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"agence", "maintenances", "equipements", "reservations"})
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idVehicule;
    String immatriculation;
    String marque;
    String modele;

    @Enumerated(EnumType.STRING)
    CategorieVehicule categorie;
    BigDecimal tarifJournalier;

    @Enumerated(EnumType.STRING)
    StatutVehicule statut;

    @JsonIgnore
    @ManyToOne
    Agence agence;

    @JsonIgnore
    @OneToMany(mappedBy = "vehicule")
    List<Maintenance> maintenances = new ArrayList<>();

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "vehicule_equipement",
            joinColumns = @JoinColumn(name = "vehicule_id"),
            inverseJoinColumns = @JoinColumn(name = "equipement_id")
    )
    List<Equipement> equipements = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "vehicule")
    List<Reservation> reservations = new ArrayList<>();
}
