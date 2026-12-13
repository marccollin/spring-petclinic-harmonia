package org.springframework.samples.petclinic.owner;

import dev.harmonia.api.TemplateEntryPoint;

import org.springframework.samples.petclinic.system.FormErrors;

/** Typed model of the create/update owner form. */
@TemplateEntryPoint(template = "views/owners/createOrUpdateOwnerForm.html")
public record OwnerFormView(Owner owner, FormErrors errors) {
}
