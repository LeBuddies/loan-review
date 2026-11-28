package com.lebuddies.loanreview.dto;

import com.lebuddies.loanreview.domain.Role;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class MemberCreateRequest {
    private String loginId;
    private String password;
    private String name;
    private Role role;
}
