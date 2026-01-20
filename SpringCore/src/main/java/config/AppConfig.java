package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import javaBeans.Demo;


@Configuration
@ComponentScan(basePackages = { "javaBeans" })
/**
 * OR
 * @ComponentScan(basePackageClasses = {Car.class})
 **/
public class AppConfig {

	@Bean
	@Scope("singleton")
	public Demo getDemo() {
		return new Demo();
	}
}