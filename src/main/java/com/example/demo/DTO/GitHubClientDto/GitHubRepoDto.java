package com.example.demo.DTO.GitHubClientDto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class GitHubRepoDto {
    private String name;
    private GitHubOwnerDto owner;
    private boolean fork;


    public String getOwnerLogin() {
        return owner != null ? owner.getLogin() : null;
    }


}
