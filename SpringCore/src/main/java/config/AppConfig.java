package config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = { "javaBeans" })
/**
 * OR
 * @ComponentScan(basePackageClasses = {Car.class})
 **/
public class AppConfig {

}