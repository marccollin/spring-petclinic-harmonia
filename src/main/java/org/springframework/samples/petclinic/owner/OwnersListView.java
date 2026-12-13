package org.springframework.samples.petclinic.owner;

import java.util.List;

import dev.harmonia.api.TemplateEntryPoint;

/** Typed model of the owners list page. */
@TemplateEntryPoint(template = "views/owners/ownersList.html")
public record OwnersListView(List<Owner> listOwners, Integer currentPage, Integer totalPages, List<Integer> pages) {
}
