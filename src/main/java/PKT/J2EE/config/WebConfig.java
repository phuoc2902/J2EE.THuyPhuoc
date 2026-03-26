package PKT.J2EE.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		registry.addResourceHandler("/images/**")
				.addResourceLocations("file:uploads/");
	}

	@Override
	public void addViewControllers(ViewControllerRegistry registry) {
		// Serve index.html for root path and forward 404s to index.html for SPA routing
		registry.addViewController("/").setViewName("forward:/index.html");
		registry.addViewController("/{x:[\\w\\-]+}").setViewName("forward:/index.html");
		registry.addViewController("/{x:^(?!api$).*$}/**/{y:[\\w\\-]+}").setViewName("forward:/index.html");
	}
}
