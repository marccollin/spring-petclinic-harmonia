package org.springframework.samples.petclinic.system;

import java.util.ServiceLoader;

import dev.harmonia.api.registry.ComponentRegistry;
import dev.harmonia.api.registry.ComponentRegistryProvider;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Exposes the registry generated at build time from the Harmonia templates. Lives in the
 * {@code system} package, with the other cross-cutting configuration.
 */
@Configuration(proxyBeanMethods = false)
class HarmoniaConfiguration {

	@Bean
	ComponentRegistry generatedApplicationRegistry() {
		return ServiceLoader.load(ComponentRegistryProvider.class)
			.findFirst()
			.orElseThrow(() -> new IllegalStateException("No generated Harmonia registry found"))
			.registry();
	}

}
