package org.springframework.samples.petclinic.system;

import dev.harmonia.api.Component;
import dev.harmonia.api.Parameter;

/** Success and error banners that hide themselves after a few seconds. */
@Component(name = "flash-alerts", template = "components/flash-alerts.html")
public record FlashAlerts(@Parameter String message, @Parameter String error) {
}
