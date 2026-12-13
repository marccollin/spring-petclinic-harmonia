package org.springframework.samples.petclinic.owner;

import java.time.LocalDate;

import dev.harmonia.api.TemplateEntryPoint;

import org.springframework.samples.petclinic.system.FormErrors;

/** Typed model of the new visit form. */
@TemplateEntryPoint(template = "views/pets/createOrUpdateVisitForm.html")
public record VisitFormView(Owner owner, Pet pet, Visit visit, LocalDate minVisitDate, FormErrors errors) {
}
