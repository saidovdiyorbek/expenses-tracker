package uz.zero.expensestracker

import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val service: UserService
) {

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): JwtResponse {
        return service.login(request)
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/register")
    fun register(@RequestBody request: UserCreateDto) = service.register(request)
}