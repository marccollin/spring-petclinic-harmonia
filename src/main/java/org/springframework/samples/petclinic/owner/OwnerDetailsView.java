package org.springframework.samples.petclinic.owner;

import dev.harmonia.api.TemplateEntryPoint;

/**
 * Typed model of the owner details page; {@code message}/{@code error} are flash
 * attributes.
 */
@TemplateEntryPoint(template = "views/owners/ownerDetails.html")
public record OwnerDetailsView(Owner owner, String message, String error) {
}
