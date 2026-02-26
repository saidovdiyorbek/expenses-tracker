package uz.zero.expensestracker

import jakarta.validation.Valid
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/auth")
class AuthController(
    private val service: UserService
) {

    @PostMapping("/login")
    fun login(@Valid @RequestBody request: LoginRequest): JwtResponse {
        return service.login(request)
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/register")
    fun register(@RequestBody @Valid request: UserCreateDto) = service.register(request)
}

@RestController
@RequestMapping("/api/v1/users")
class UserController(
    private val service: UserService
){

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/{id}")
    fun getOne(@PathVariable id: Long): UserResponse = service.getOne(id)

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    fun getAll(pageable: Pageable): Page<UserResponse> = service.getAll(pageable)

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    fun update(@Valid @RequestBody update: UserUpdateRequest,
               @PathVariable id: Long) = service.update(id, update)

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) = service.delete(id)


    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/update-status/{hash}")
    fun updateStatus(@PathVariable hash: String) = service.updateStatus(hash)
}

@RestController
@RequestMapping("/api/v1/categories")
class CategoryController(
    private val service: CategoryService
){


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    fun create(@Valid @RequestBody create: CreateCategoryDto) = service.create(create)


    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/{id}")
    fun getOne(@PathVariable id: Long): CategoryResponse = service.getOne(id)

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping
    fun getAll(pageable: Pageable): Page<CategoryResponse> = service.getAll(pageable)


    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    fun update(@Valid @RequestBody update: CategoryUpdateRequest,
               @PathVariable id: Long) = service.update(id, update)


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) = service.delete(id)

}