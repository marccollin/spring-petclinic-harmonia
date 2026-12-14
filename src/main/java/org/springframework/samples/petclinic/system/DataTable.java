package org.springframework.samples.petclinic.system;

import dev.harmonia.api.Component;
import dev.harmonia.api.Parameter;

/**
 * Striped table: the {@code head} slot holds the header cells, the default slot the rows.
 */
@Component(name = "data-table", template = "components/data-table.html")
public record DataTable(@Parameter(required = false) String id) {
}
