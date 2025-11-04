package com.omniserve.commondblib.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class UserProfile {
        @Id
        private String userId;
}
