package com.lebuddies.loanreview.repository;

import com.lebuddies.loanreview.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
