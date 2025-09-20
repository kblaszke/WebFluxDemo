package pl.blaszak.WebFluxDemo

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class WebFluxDemoConfiguration {

    @Bean
    fun contentService() = ContentService()
}