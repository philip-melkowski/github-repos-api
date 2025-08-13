package com.example.demo;

import com.example.demo.DTO.ClientDto.BranchDto;
import com.example.demo.DTO.ClientDto.RepoDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class GitHubApiIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;
    private static final String LOGIN = "octocat";


    @Test
    public void testGitHubReposAndBranchesHappyPath() {

        //when - wywołanie endpointu
        ResponseEntity<RepoDto[]> response = restTemplate.exchange("/api/{LOGIN}",
                HttpMethod.GET, null, RepoDto[].class, LOGIN);

        // then - sprawdzenie logiki biznesowej
        assertEquals(response.getStatusCode(), HttpStatus.OK); // czy 200 status


        RepoDto[] reposArray = response.getBody();

        assertNotNull(reposArray); // odpowiedź nie jest null

        List<RepoDto> repos = Arrays.asList(reposArray);

        // sprawdzenie konkretnego repo - octocat 'Hello-world'

        RepoDto repo = repos.stream()
                .filter(r -> r.getName().equals("Hello-World"))
                .findFirst()
                .orElse(null);

        assertNotNull(repo); // czy repo istnieje
        assertEquals(repo.getName(), "Hello-World"); // czy zgadza sie nazwa
        assertEquals(repo.getOwnerLogin(), "octocat"); // czy zgadza sie login

        // sprawdzanie branchow - sa 3: master, test, octocat-patch-1
        List<BranchDto> branches = repo.getBranches();
        assertNotNull(branches); // czy zwrocilo branche
        BranchDto masterBranch = branches.stream()
                .filter(branch -> "main".equals(branch.getName()) || "master".equals(branch.getName())) // Obsługa main/master
                .findFirst()
                .orElse(null);
        assertNotNull(masterBranch);
        assertThat(masterBranch.getName()).isIn("main", "master"); // Branch main lub master
        assertThat(masterBranch.getSha()).isNotNull().isNotEmpty(); // SHA niepuste

        for(RepoDto rep: repos)
        {
            assertFalse(rep.isFork()); // sprawdzenie, czy repo jest forkiem
        }






    }



}
