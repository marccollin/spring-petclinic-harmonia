package org.springframework.samples.petclinic.system;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import dev.harmonia.api.TemplateCallable;

import org.springframework.context.MessageSource;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;

/**
 * Validation errors of a form, resolved to localized messages and exposed to Harmonia
 * templates as {@code errors}. Harmonia has no equivalent of Thymeleaf's {@code #fields},
 * so {@link ViewDefaultsInterceptor} builds this from the {@link BindingResult}s of the
 * model.
 */
public final class FormErrors {

	public static final FormErrors NONE = new FormErrors(Map.of(), List.of());

	private final Map<String, List<String>> byField;

	private final List<String> all;

	private FormErrors(Map<String, List<String>> byField, List<String> all) {
		this.byField = byField;
		this.all = all;
	}

	static FormErrors of(Iterable<BindingResult> results, MessageSource messages, Locale locale) {
		Map<String, List<String>> byField = new LinkedHashMap<>();
		List<String> all = new ArrayList<>();
		for (BindingResult result : results) {
			for (ObjectError error : result.getAllErrors()) {
				String message = messages.getMessage(error, locale);
				all.add(message);
				if (error instanceof FieldError fieldError) {
					byField.computeIfAbsent(fieldError.getField(), key -> new ArrayList<>()).add(message);
				}
			}
		}
		return new FormErrors(byField, all);
	}

	@TemplateCallable
	public boolean any() {
		return !this.all.isEmpty();
	}

	@TemplateCallable
	public List<String> all() {
		return this.all;
	}

	@TemplateCallable
	public boolean has(String field) {
		return this.byField.containsKey(field);
	}

	@TemplateCallable
	public List<String> of(String field) {
		return this.byField.getOrDefault(field, List.of());
	}

}
