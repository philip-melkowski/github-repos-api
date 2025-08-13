package com.example.demo.service;

import com.example.demo.DTO.ClientDto.BranchDto;
import com.example.demo.DTO.ClientDto.RepoDto;
import com.example.demo.DTO.GitHubClientDto.GitHubBranchDto;
import com.example.demo.DTO.GitHubClientDto.GitHubRepoDto;
import com.example.demo.exception.UserNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GitHubService {

    private final RestTemplate restTemplate;

    public GitHubService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<RepoDto> getRepos(String ownerLogin) {

        try {
            GitHubRepoDto[] gitRepos = restTemplate.getForObject("https://api.github.com/users/{ownerLogin}/repos", GitHubRepoDto[].class, ownerLogin);

            if(gitRepos == null)
                throw new RuntimeException("Error during getting repos!");

            return Arrays.stream(gitRepos).filter(
                    repo ->
                            !repo.isFork() // sprawedza, czy repo jest forkiem. odrzuca forki.
            )
                    .map(
                            repo ->
                                    new RepoDto(repo.getName(), repo.getOwnerLogin())
                    )
                    .collect(Collectors.toList());

        }
        // jeśli api zwraca null to brak takiego uzytkownika - zwracamy blad
        catch(HttpClientErrorException.NotFound e)
        {
            throw new UserNotFoundException("User not found!");
        }

    }

    public List<BranchDto> getBranches(String ownerLogin, String repoName) {


            GitHubBranchDto[] gitBranches = restTemplate.getForObject("https://api.github.com/repos/{ownerLogin}/{repoName}/branches", GitHubBranchDto[].class, ownerLogin, repoName);

            if(gitBranches == null)
                throw new RuntimeException("Error during getting branches!");

            return Arrays.stream(gitBranches).map(
                    branch ->
                            new BranchDto(branch.getName(), branch.getSha())
                    ).collect(Collectors.toList());

    }


}
