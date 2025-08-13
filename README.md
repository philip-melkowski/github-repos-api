GitHub Repositories API
Overview
This is a Spring Boot REST API that retrieves a list of GitHub repositories for a given user, excluding forks, and includes branch information for each repository. The API uses the GitHub API to fetch data and returns repository details in JSON format, including repository name, owner login, and branch details (name and last commit SHA).
Requirements

Java 17 or higher
Maven 3.6+
Internet connection (to access the GitHub API)
(Optional) GitHub Personal Access Token to avoid rate limits

Installation

Clone the repository:git clone https://github.com/melkowskiphilip/github-repos-api


Navigate to the project directory:cd your-repo


Install dependencies using Maven:mvn install



Running the Application

Start the Spring Boot application:mvn spring-boot:run


The API will be available at http://localhost:8080.

API Endpoint

GET /api/{login}
Retrieves a list of non-fork repositories for the specified GitHub user.
Example request:curl http://localhost:8080/api/octocat


Example response:[
{
"name": "Hello-World",
"ownerLogin": "octocat",
"branches": [
{
"name": "main",
"sha": "7fd1a60b01f91b314f59955a4e4d4e80d8edf11d"
},
...
]
},
...
]





Running Tests

Run the integration tests using Maven:mvn test


Alternatively, in IntelliJ IDEA:
Open src/test/java/com/example/demo/GitHubApiIntegrationTest.java.
Right-click on the testGitHubReposAndBranchesHappyPath method or the class and select Run.



The test verifies:

HTTP status 200 OK.
Presence of the "Hello-World" repository with correct name and ownerLogin.
At least one branch (e.g., "main" or "master") with a non-empty SHA.
All repositories are non-forks.

Notes

The application uses the GitHub API, which has a rate limit for unauthenticated requests (60 per hour). To avoid rate limits, configure a GitHub Personal Access Token in GitHubService:restTemplate.getInterceptors().add((request, body, execution) -> {
request.getHeaders().set("Authorization", "Bearer your_token");
return execution.execute(request, body);
});


The fork field in RepoDto is annotated with @JsonIgnore and is used only for internal testing, not exposed in the API response.

Project Structure
src/main/java/com/example/demo/config/RestTemplateConfig.java: RestTemplate Bean
src/main/java/com/example/demo/controller/RepoController.java: REST controller handling the /api/{login} endpoint.
src/main/java/com/example/demo/service/GitHubService.java: Service fetching data from GitHub API.
src/main/java/com/example/demo/DTO/ - DTOs for retrieving data from the GitHub API and sending data to the client
src/main/java/com/example/demo/exception - handling of the 404 error in case of non-existing user
src/main/java/com/example/demo/client/GitHubClient.java - using GitHub's API
src/test/java/com/example/demo/GitHubApiIntegrationTest.java: Integration test for the happy path.

