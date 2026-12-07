package com.glop.users.out.randomuser.adapter;

import com.glop.users.domain.port.out.UserImagePortOut;
import com.glop.users.out.randomuser.payload.UserImageResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Avatar fourni par randomuser.me. Le {@code seed} = userId rend l'image stable
 * pour un même utilisateur ; en cas d'erreur le profil est renvoyé sans image.
 */
@Slf4j
@Component
public class UserImagePortOutAdapter implements UserImagePortOut {
    private static final Duration TIMEOUT = Duration.ofSeconds(2);

    private final RestClient restClient;

    public UserImagePortOutAdapter(RestClient.Builder builder, @Value("${app.random-user-url}") String randomUserUrl) {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(TIMEOUT);
        requestFactory.setReadTimeout(TIMEOUT);
        this.restClient = builder.baseUrl(randomUserUrl).requestFactory(requestFactory).build();
    }

    @Override
    public URL getUserImageUrl(UUID userId) {
        try {
            UserImageResponse response = restClient.get()
                    .uri(uri -> uri.queryParam("seed", userId).queryParam("inc", "picture").build())
                    .retrieve()
                    .body(UserImageResponse.class);
            return Optional.ofNullable(response)
                    .map(UserImageResponse::getResults)
                    .filter(results -> !results.isEmpty())
                    .map(List::getFirst)
                    .map(UserImageResponse.Result::getPicture)
                    .map(UserImageResponse.Result.PictureResponse::getMedium)
                    .orElse(null);
        } catch (RestClientException e) {
            log.warn("Avatar indisponible pour l'utilisateur {} : {}", userId, e.getMessage());
            return null;
        }
    }
}
