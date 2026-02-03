package org.example.springeldoria.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

import java.util.List;

@Entity
@Table(name = "parties")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Party {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "completed", nullable = false)
    private Boolean completed;

    @Column(name = "started_at", nullable = false)
    private LocalDate startedAt;

    @OneToMany(mappedBy = "party", fetch = FetchType.LAZY)
    private List<PartyMember> partyMembers;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "quest_id", nullable = false)
    private Quest quest;

    @OneToMany(mappedBy = "party", fetch = FetchType.LAZY)
    private List<LootItem> lootItems;
}
