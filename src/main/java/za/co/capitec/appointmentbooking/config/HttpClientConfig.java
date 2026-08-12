package za.co.capitec.appointmentbooking.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

/**
 * Outbound HTTP support. Inject the {@link RestClient} directly, or use it to back
 * declarative {@code @HttpExchange} interfaces via {@code HttpServiceProxyFactory}.
 */
@Configuration
public class HttpClientConfig {

	@Bean
	RestClient restClient(RestClient.Builder builder) {
		return builder.build();
	}
}
