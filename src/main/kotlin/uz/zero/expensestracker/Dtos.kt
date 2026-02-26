package uz.zero.expensestracker

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size
import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.userdetails.UserDetails

data class UserDetailsResponse(
    val id: Long,
    val phoneNumber: String,
    val firstName: String,
    val lastName: String?,
    val role: Role,
    val mypassword: String,
) : UserDetails{
    override fun getAuthorities(): Collection<GrantedAuthority?> {
        return listOf(SimpleGrantedAuthority(role.name))
    }

    override fun getPassword(): String {
        return mypassword
    }

    override fun getUsername(): String {
        return phoneNumber
    }

}

data class BaseMessage(val code: Int?, val message: String? = null){
    companion object{
        var OK = BaseMessage(code = 0, message = "OK")
    }
}

data class LoginRequest(
    @field:NotBlank(message = "Phone number is required")
    @field:Pattern(
        regexp = "^\\+998(90|91|93|94|95|97|98|99|33|50|88)\\d{7}$",
        message = "phone.number.regex"
    )
    val phoneNumber: String,
    @field:NotBlank(message = "password.required")
    val password: String,
)
data class JwtResponse(val token: String)

data class UserCreateDto(
    @field:NotBlank(message = "employee.firstName.required")
    @field:Size(min = 4, max = 50, message = "employee.lastName.min.max")
    val firstName: String? = null,
    @field:NotBlank(message = "employee.lastName.required")
    @field:Size(min = 4, max = 50, message = "employee.lastName.min.max")
    val lastName: String? = null,
    @field:Pattern(
        regexp = "^\\+998(90|91|93|94|95|97|98|99|33|50|88)\\d{7}$",
        message = "phone.number.regex"
    )
    val phoneNumber: String,
    @field:NotBlank(message = "employee.password.required")
    @field:Size(min = 6, max = 30, message = "employee.password.min.max")
    val password: String,
)

data class UserResponse(
    val id: Long,
    val phoneNumber: String,
    val firstName: String,
    val lastName: String,
)
data class UserUpdateRequest(
    val phoneNumber: String? = null,
    val firstName: String? = null,
    val lastName: String? = null,
)

data class CreateCategoryDto(
    @field:NotBlank(message = "Category name is required")
    @field:Size(min = 4, max = 50, message = "Category name.min.max")
    val name: String,
    val description: String? = null,
)

data class CategoryResponse(
    val id: Long,
    val name: String,
    val description: String? = null,
)

data class CategoryUpdateRequest(
    @field:NotBlank(message = "Category name is required")
    @field:Size(min = 4, max = 50, message = "Category name.min.max")
    val name: String? = null,
    val description: String? = null,
)