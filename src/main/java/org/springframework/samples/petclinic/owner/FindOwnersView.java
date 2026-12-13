package org.springframework.samples.petclinic.owner;

import dev.harmonia.api.TemplateEntryPoint;

import org.springframework.samples.petclinic.system.FormErrors;

/** Typed model of the owner search page. */
@TemplateEntryPoint(template = "views/owners/findOwners.html")
public record FindOwnersView(Owner owner, FormErrors errors) {
}
