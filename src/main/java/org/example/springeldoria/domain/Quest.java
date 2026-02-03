package org.example.springeldoria.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

import java.util.List;

@Entity
@Table(name = "quests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Quest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reward_gold", nullable = false)
    private Integer rewardGold;

    @Column(name = "deadline", nullable = true)
    private LocalDate deadline;

    @Column(name = "title", length = 80)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty")
    private QuestDifficulty difficulty;

    @OneToMany(mappedBy = "quest", fetch = FetchType.LAZY)
    private List<Party> parties;
}
