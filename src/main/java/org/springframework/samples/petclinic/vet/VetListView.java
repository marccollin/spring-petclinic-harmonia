package org.springframework.samples.petclinic.vet;

import java.util.List;

import dev.harmonia.api.TemplateEntryPoint;

/**
 * Typed model of the vets page; lets Harmonia validate expressions at build time and
 * generate accessors for {@link Vet} instead of using reflection.
 */
@TemplateEntryPoint(template = "views/vets/vetList.html")
public record VetListView(List<Vet> listVets, Integer currentPage, Integer totalPages, List<Integer> pages) {
}
