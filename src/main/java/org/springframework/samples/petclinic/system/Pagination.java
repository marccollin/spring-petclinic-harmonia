package org.springframework.samples.petclinic.system;

import java.util.List;
import java.util.stream.IntStream;

import dev.harmonia.api.Component;
import dev.harmonia.api.Parameter;

/**
 * Reusable pagination bar (vets, owners). {@code basePath} is the URL prefix that ends
 * right before the page number, e.g. {@code /vets.html?page=}. The component renders
 * independently of any page, so it can also be returned as a partial update.
 */
@Component(name = "pagination", template = "components/pagination.html")
public record Pagination(@Parameter String basePath, @Parameter Integer currentPage, @Parameter Integer totalPages,
		@Parameter List<Integer> pages) {

	/** Page numbers 1..totalPages, precomputed because templates have no sequences. */
	public static List<Integer> pageNumbers(int totalPages) {
		return IntStream.rangeClosed(1, totalPages).boxed().toList();
	}

}
