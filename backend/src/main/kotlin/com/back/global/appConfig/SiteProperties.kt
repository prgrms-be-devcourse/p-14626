package com.back.global.appConfig

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "custom.site")
class SiteProperties (
    val domain: String,
    val backUrl: String,
    val frontUrl: String,

    )