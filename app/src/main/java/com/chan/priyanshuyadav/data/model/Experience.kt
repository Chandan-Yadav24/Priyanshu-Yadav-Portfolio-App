package com.chan.priyanshuyadav.data.model

data class Experience(
    val role: String,
    val company: String,
    val location: String,
    val period: String,
    val details: List<String>
)