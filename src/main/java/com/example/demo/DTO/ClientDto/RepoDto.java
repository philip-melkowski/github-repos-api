package com.example.demo.DTO.ClientDto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class RepoDto {

    private String name;
    private String ownerLogin;
    @JsonIgnore
    private boolean fork; // potrzebne do testu
    private List<BranchDto> branches;

    public RepoDto(String name, String ownerLogin) {
        this.name = name;
        this.ownerLogin = ownerLogin;
    }


}
