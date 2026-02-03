package org.example.springeldoria.domain;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "loot_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LootItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cursed", nullable = false)
    private Boolean cursed;

    @Column(name = "gold_value", nullable = false)
    private Integer goldValue;

    @Column(name = "name", nullable = false, length = 80)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "party_id", nullable = false)
    private Party party;

}
