package com.ccms.demo.model;

import lombok.Getter;

@Getter
public enum Role {
    COURT_ADMINISTRATOR,
    JUDGE,
    ATTORNEY,
    CLERK_OF_COURT,
    MAGISTRATE_JUDGE,
    COURT_REPORTER,
    PRO_SE_LITIGANT,
    PUBLIC
}