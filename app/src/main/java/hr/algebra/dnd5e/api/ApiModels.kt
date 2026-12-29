package hr.algebra.dnd5e.api

data class LoginRequest(val email: String, val password: String)

data class RegisterRequest(val email: String, val password: String, val username: String)

data class RefreshRequest(val refreshToken: String)

data class TokenResponse(val accessToken: String, val refreshToken: String)

data class AccountResponse(val id: Int, val email: String, val username: String)