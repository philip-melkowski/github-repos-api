package com.example.demo.DTO.GitHubClientDto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class GitHubBranchDto {
    private String name;
    private GitHubCommitDto commit;

    public String getSha() {
        return commit != null ? commit.getSha() : null;
    }

}
