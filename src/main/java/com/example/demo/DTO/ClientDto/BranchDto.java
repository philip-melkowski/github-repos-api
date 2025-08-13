package com.example.demo.DTO.ClientDto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BranchDto {
    private String name;
    private String sha;

    public BranchDto(String name, String sha) {
        this.name = name;
        this.sha = sha;
    }


}
