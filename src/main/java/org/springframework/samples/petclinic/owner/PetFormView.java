package org.springframework.samples.petclinic.owner;

import java.util.List;

import dev.harmonia.api.TemplateEntryPoint;

import org.springframework.samples.petclinic.system.FormErrors;

/** Typed model of the create/update pet form. */
@TemplateEntryPoint(template = "views/pets/createOrUpdatePetForm.html")
public record PetFormView(Owner owner, Pet pet, List<PetType> types, FormErrors errors) {
}
