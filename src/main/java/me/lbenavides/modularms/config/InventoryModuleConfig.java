package me.lbenavides.modularms.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("inventory")
@ComponentScan(basePackages = "me.lbenavides.modularms.inventory")
public class InventoryModuleConfig {
}
