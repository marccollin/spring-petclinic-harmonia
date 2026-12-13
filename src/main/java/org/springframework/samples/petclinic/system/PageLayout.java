package org.springframework.samples.petclinic.system;

import dev.harmonia.api.Component;
import dev.harmonia.api.Parameter;

/**
 * Harmonia component replacing the Thymeleaf {@code fragments/layout} fragment. The
 * {@code menu} parameter names the navigation entry to highlight.
 */
@Component(name = "page-layout", template = "components/page-layout.html")
public record PageLayout(@Parameter String menu) {
}
