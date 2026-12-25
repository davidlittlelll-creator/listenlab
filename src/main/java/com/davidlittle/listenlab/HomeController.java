package com.davidlittle.listenlab;

import java.util.Map;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.core.ParameterizedTypeReference;

@RestController
public class HomeController {
    private final RestClient restClient = RestClient.create();

    @GetMapping("/")
    public String home() {
        return "listenlab is running!";
    }

    @GetMapping("/me")
    public Map<String, Object> me(@AuthenticationPrincipal OAuth2User user) {
        return user.getAttributes();
    }
    @GetMapping("/playlists")
    public Map<String, Object> playlists(@RegisteredOAuth2AuthorizedClient("spotify")
                                             OAuth2AuthorizedClient authorizedClient) {
        String accessToken = authorizedClient.getAccessToken().getTokenValue();

        return restClient.get()
                .uri("https://api.spotify.com/v1/me/playlists")
                .headers(headers -> headers.setBearerAuth(accessToken))
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }
}
