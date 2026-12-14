package org.springframework.samples.petclinic.system;

import dev.harmonia.api.Component;
import dev.harmonia.api.Parameter;

/** A table row made of a header label and a value (default slot). */
@Component(name = "detail-row", template = "components/detail-row.html")
public record DetailRow(@Parameter String label) {
}
