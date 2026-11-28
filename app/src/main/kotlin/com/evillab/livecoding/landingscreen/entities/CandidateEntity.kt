package com.evillab.livecoding.landingscreen.entities

data class CandidateEntity(
    val id: String,
    val name: String,
    val description: String? = null,
    val recruiterId: String,
    val requestId: String
)