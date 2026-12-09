package ru.fit231.lab5.web

import jakarta.validation.Valid
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import ru.fit231.lab5.application.AuthService

data class RegisterRequest(
    @field:NotBlank @field:Email @field:Size(max = 255) val email: String?,
    @field:NotBlank @field:Size(min = 6, max = 72) val password: String?,
    @field:NotBlank val name: String?
)

data class LoginRequest(
    @field:NotBlank @field:Email @field:Size(max = 255) val email: String?,
    @field:NotBlank val password: String?
)

@RestController
@RequestMapping("/auth")
class AuthController(private val auth: AuthService) {
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    fun register(@Valid @RequestBody request: RegisterRequest) =
        auth.register(requireNotNull(request.email), requireNotNull(request.password), requireNotNull(request.name))

    @PostMapping("/login")
    fun login(@Valid @RequestBody request: LoginRequest) =
        auth.login(requireNotNull(request.email), requireNotNull(request.password))
}
