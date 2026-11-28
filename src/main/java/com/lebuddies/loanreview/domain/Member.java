package com.lebuddies.loanreview.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    private String loginId;
    private String password;
    private String name;

    @Enumerated(EnumType.STRING)
    private Role role;

    public Member(String loginId, String password, String name, Role role) {
        this.loginId = loginId;
        this.name = name;
        this.password = password;
        this.role = role;
    }
}
