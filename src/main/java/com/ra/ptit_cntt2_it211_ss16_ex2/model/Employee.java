package com.ra.ptit_cntt2_it211_ss16_ex2.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Employee {
        private Long id;
        private String fullName;
        private double salary;
}
