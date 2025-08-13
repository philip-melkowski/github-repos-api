package com.example.demo.controller;

import com.example.demo.DTO.ClientDto.BranchDto;
import com.example.demo.DTO.ClientDto.RepoDto;
import com.example.demo.service.GitHubService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RepoController {

    private final GitHubService gitHubService;

    public RepoController(GitHubService gitHubService) {
        this.gitHubService = gitHubService;
    }

    @GetMapping("/{owner}")
    public ResponseEntity<List<RepoDto>> getData(@PathVariable String owner) {
        List<RepoDto> repos = gitHubService.getRepos(owner);
        for(RepoDto repo : repos) {
            List<BranchDto> branches = gitHubService.getBranches(owner, repo.getName());
            repo.setBranches(branches);
        }

        return ResponseEntity.ok(repos);
    }
}
