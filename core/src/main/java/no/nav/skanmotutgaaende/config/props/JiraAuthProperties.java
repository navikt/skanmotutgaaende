package no.nav.skanmotutgaaende.config.props;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties("jira.cloud")
public record JiraAuthProperties(
		@NotBlank String accessToken
) {
	@Override
	public String toString() {
		return "accessToken=****";
	}
}
