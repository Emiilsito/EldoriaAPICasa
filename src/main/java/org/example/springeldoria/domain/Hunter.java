package org.example.springeldoria.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

import java.util.List;

@Entity
@Table(name = "hunters")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"partyMembers"})
public class Hunter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "active", nullable = false)
    private Boolean active;

    @Column(name = "created_at", nullable = false)
    private LocalDate createdAt;

    @Column(name = "nickname", nullable = false, length = 40)
    private String nickname;

    @Enumerated(EnumType.STRING)
    @Column(name = "hunter_rank", nullable = false)
    private HunterRank hunterRank;

    @OneToMany(mappedBy = "hunter", fetch = FetchType.LAZY)
    private List<PartyMember> partyMembers;
}
