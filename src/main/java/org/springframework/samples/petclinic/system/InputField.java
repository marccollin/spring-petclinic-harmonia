package org.springframework.samples.petclinic.system;

import java.util.List;

import dev.harmonia.api.Component;
import dev.harmonia.api.Parameter;

/**
 * Labelled form input with validation feedback, replacing the Thymeleaf
 * {@code fragments/inputField} fragment. {@code problems} are the localized errors of the
 * field (see {@link FormErrors#of(String)}); {@code min} only applies to date inputs.
 */
@Component(name = "input-field", template = "components/input-field.html")
public record InputField(@Parameter String label, @Parameter String name, @Parameter String type,
		@Parameter(required = false) Object value, @Parameter List<String> problems,
		@Parameter(required = false) Object min) {
}
