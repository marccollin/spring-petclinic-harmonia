package org.springframework.samples.petclinic.system;

import java.util.List;

import dev.harmonia.api.Component;
import dev.harmonia.api.Parameter;

import org.springframework.samples.petclinic.owner.PetType;

/**
 * Labelled drop-down with validation feedback, replacing the Thymeleaf
 * {@code fragments/selectField} fragment. {@code selected} is the name of the current
 * option.
 */
@Component(name = "select-field", template = "components/select-field.html")
public record SelectField(@Parameter String label, @Parameter String name, @Parameter List<PetType> options,
		@Parameter String selected, @Parameter List<String> problems) {
}
