package org.crp.flowable.springboot.sample.config;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Serves the single page application (crp-flowable-ui) for its client side routes.
 * The React router uses "/", "/app" and "/login"; a full browser reload of "/app" or
 * "/login" has to return index.html so the app boots and renders the requested route,
 * instead of a 404 from the static resource handler.
 */
@Controller
public class SpaForwardController {

	@GetMapping({"/app", "/login"})
	public String forwardToIndex() {
		return "forward:/index.html";
	}
}
