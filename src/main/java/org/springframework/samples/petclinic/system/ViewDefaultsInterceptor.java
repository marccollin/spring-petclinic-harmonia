package org.springframework.samples.petclinic.system;

import java.util.List;
import java.util.Locale;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.context.MessageSource;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.support.RequestContextUtils;

/**
 * Harmonia resolves every variable strictly, so this declares the model attributes that
 * views may reference but controllers only set sometimes: {@code errors}
 * ({@link FormErrors}, built from the model's binding results) and the {@code message}
 * and {@code error} flash attributes.
 */
class ViewDefaultsInterceptor implements HandlerInterceptor {

	private final MessageSource messages;

	ViewDefaultsInterceptor(MessageSource messages) {
		this.messages = messages;
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) {
		if (modelAndView == null || !modelAndView.hasView() || modelAndView.getViewName() == null
				|| modelAndView.getViewName().startsWith("redirect:")) {
			return;
		}
		List<BindingResult> results = modelAndView.getModel()
			.values()
			.stream()
			.filter(BindingResult.class::isInstance)
			.map(BindingResult.class::cast)
			.toList();
		Locale locale = RequestContextUtils.getLocale(request);
		modelAndView.addObject("errors",
				results.isEmpty() ? FormErrors.NONE : FormErrors.of(results, messages, locale));
		modelAndView.getModel().putIfAbsent("message", "");
		modelAndView.getModel().putIfAbsent("error", "");
	}

}
