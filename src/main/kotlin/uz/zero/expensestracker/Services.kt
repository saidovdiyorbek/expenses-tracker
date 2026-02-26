package uz.zero.expensestracker

import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import uz.zero.expensestracker.security.JwtService

interface UserService{
    fun login(request: LoginRequest): JwtResponse
    fun register(create: UserCreateDto)
}

@Service
class UserServiceImpl(
    private val repository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService,
) : UserService {
    override fun login(request: LoginRequest): JwtResponse {
        val user = repository.findByPhoneNumberAndDeletedFalse(request.phoneNumber)
            ?: throw UserNotFoundException()

        if (!passwordEncoder.matches(request.password, user.password))
            throw InvalidPasswordException()

        val token = jwtService.generateToken(user.phoneNumber, user.role.name)

        return JwtResponse(token)
    }

    override fun register(create: UserCreateDto) {
        repository.findByPhoneNumber(create.phoneNumber)?.let {
                throw UserAlreadyExistsException()
        }

        repository.save(User(
            create.firstName,
            create.lastName,
            create.phoneNumber,
            passwordEncoder.encode(create.password),
            Role.ROLE_USER
        ))
    }
}