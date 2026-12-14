package org.springframework.samples.petclinic.system;

import java.util.List;

import dev.harmonia.api.Component;
import dev.harmonia.api.Parameter;

/**
 * A striped table (same slots as {@link DataTable}) followed by its {@link Pagination}
 * bar, used by the vets and owners lists. Slots are the same as {@code data-table}:
 * {@code head} and the default one.
 */
@Component(name = "paged-table", template = "components/paged-table.html")
public record PagedTable(@Parameter(required = false) String id, @Parameter String basePath,
		@Parameter Integer currentPage, @Parameter Integer totalPages, @Parameter List<Integer> pages) {
}
