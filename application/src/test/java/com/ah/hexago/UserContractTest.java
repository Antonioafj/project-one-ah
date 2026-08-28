package com.ah.hexago;

import com.ah.hexago.domain.models.User;
import com.ah.hexago.helper.JasonValidator;
import com.github.fge.jsonschema.core.exceptions.ProcessingException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

import static com.ah.hexago.helper.JasonValidator.validateJson;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertTrue;


@SpringBootTest(
        classes = HexagonalApplication.class,
        webEnvironment =  SpringBootTest.WebEnvironment.DEFINED_PORT)
public class UserContractTest {

    private String rootURL = "http://localhost:";

    @Value("${local.server.port}")
    private String port;

    @Autowired
    private TestRestTemplate restTemplate;

    private JasonValidator validator = new JasonValidator();


    @Test
    public void GET_users_whenThereAreNoSavedUsers_returnsAnEmptyListOfUsers() throws IOException, ProcessingException {
        ResponseEntity<String> response = restTemplate.getForEntity(buildURL("/users").toString(), String.class);

        assertThat(response.getStatusCode(), equalTo(HttpStatus.OK));

        String responseData = response.getBody();

        URL schemaUrl = getClass().getClassLoader().getResource("json/GetUsers.json");
    }


    @Test
    public void GET_users_whenThereAreSavedUsers_returnsAListOfUsers() throws MalformedURLException {
        saveUser("User name a");
        saveUser("User name b");
        saveUser("User name c");

        ResponseEntity<String> response = restTemplate.getForEntity(buildURL("/users").toString(), String.class);

        assertThat(response.getStatusCode(), equalTo(HttpStatus.OK));

        String responseDate = response.getBody();


        URL schemaURL = getClass().getClassLoader().getResource("json/GetUsers.json");

    }

    @Test
    public void GET_users_giveAnUserIDThatIsNotStored_returnsNoUser() throws MalformedURLException {
        ResponseEntity<String> response = restTemplate.getForEntity(buildURL("/users/9999").toString(), String.class);

        assertThat(response.getStatusCode(), equalTo(HttpStatus.NOT_FOUND));

        String responseData =response.getBody();

        assertThat(responseData.toString(), equalTo("{\"message\":\"User with id 9999 was not found\"}"));

    }

    @Test
    public void GET_users_givenAnUserIDThatIsStored_returnsASingleUser() throws IOException, ProcessingException {
        int userId = saveUser("User name a");
        ResponseEntity<String> response = restTemplate.getForEntity(buildURL("/users/" + userId ).toString() , String.class);

        assertThat(response.getStatusCode(), equalTo(HttpStatus.OK));

        String responseData = response.getBody();

        URL schemaUrl = getClass().getClassLoader().getResource("json/GetUser.json");

        assertTrue(validateJson(schemaUrl, responseData));
    }



    @Test
    public void POST_users_givenAUserWithAnInvalidName_returnsBadRequest() throws MalformedURLException {
        User newUser = User.builder().name("Bad 456 Name").build();
        ResponseEntity<String> response = restTemplate.postForEntity(buildURL("/users").toString(), newUser, String.class);

        assertThat(response.getStatusCode(), equalTo(HttpStatus.BAD_REQUEST));

    }

    @Test
    public void POST_users_addAValidUser_returnsCreated() throws MalformedURLException {
        User newUser = User.builder().name("Name").build();
        ResponseEntity<String> response = restTemplate.postForEntity(buildURL("/users").toString(), newUser, String.class);

        assertThat(response.getStatusCode(), equalTo(HttpStatus.CREATED));
        assertTrue(response.getBody().toString().contains("{\"id\":"));

    }

    @Test
    public void POST_users_addAnInvalidUser_returnsBadRequest() throws MalformedURLException {
        String newUser = "{\"contactEmail\": \"something@something.com\"}";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(newUser, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(buildURL("/users").toString(), entity, String.class);

        assertThat(response.getStatusCode(), equalTo(HttpStatus.BAD_REQUEST));
    }

    @Test
    public void POST_users_givenNotAUser_returnsBadRequest() throws MalformedURLException {
        ResponseEntity<String> response = restTemplate.postForEntity(buildURL("/users").toString(), "something that is not user", String.class);

        assertThat(response.getStatusCode(), equalTo(HttpStatus.UNSUPPORTED_MEDIA_TYPE));
    }



    private int saveUser(String userName) throws MalformedURLException {
        User newUser = User.builder().name(userName).build();
        ResponseEntity<String> response = restTemplate.postForEntity(buildURL("/users").toString(), newUser, String.class);

        return Integer.valueOf(response.getBody().toString().split(":")[1].replaceAll("}", "").trim()).intValue();
    }

    private URL buildURL() throws MalformedURLException {
        return  new URL(rootURL + port);
    }

    private URL buildURL(String path) throws MalformedURLException {
        return new URL(rootURL + port + path);
    }
}
