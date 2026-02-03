package org.example.springeldoria.repository;

import org.example.springeldoria.domain.PartyMember;
import org.example.springeldoria.domain.PartyMemberRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PartyMemberRepository extends JpaRepository<PartyMember, Long> {

}
