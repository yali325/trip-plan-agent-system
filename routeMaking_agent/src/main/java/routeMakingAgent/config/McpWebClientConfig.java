package routeMakingAgent.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseCookie;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Configuration
public class McpWebClientConfig {
    private final Map<String, List<String>> cookies = new ConcurrentHashMap<>();

    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder()
                .filter(addStoredCookies())
                .filter(storeResponseCookies());
    }

    private ExchangeFilterFunction addStoredCookies() {
        return ExchangeFilterFunction.ofRequestProcessor(request -> {
            ClientRequest.Builder builder = ClientRequest.from(request);
            cookies.forEach((name, values) -> values.forEach(value -> builder.cookie(name, value)));
            return Mono.just(builder.build());
        });
    }

    private ExchangeFilterFunction storeResponseCookies() {
        return ExchangeFilterFunction.ofResponseProcessor(response -> {
            response.cookies().forEach((name, responseCookies) -> cookies.put(
                    name,
                    responseCookies.stream().map(ResponseCookie::getValue).toList()
            ));
            return Mono.just(response);
        });
    }
}
