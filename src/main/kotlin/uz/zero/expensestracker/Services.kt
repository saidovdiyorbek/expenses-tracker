package uz.zero.expensestracker

import jakarta.transaction.Transactional
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import uz.zero.expensestracker.security.JwtService

interface UserService{
    fun login(request: LoginRequest): JwtResponse
    fun register(create: UserCreateDto)
    fun getOne(id: Long): UserResponse
    fun update(id: Long, update: UserUpdateRequest)
    fun delete(id: Long)
    fun updateStatus(hash: String)
    fun getAll(pageable: Pageable): Page<UserResponse>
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
    @Transactional
    override fun register(create: UserCreateDto) {
        try{
            repository.findByPhoneNumber(create.phoneNumber)?.let {
                throw UserAlreadyExistsException()
            }

            repository.save(
                User(
                    create.firstName!!,
                    create.lastName!!,
                    create.phoneNumber,
                    passwordEncoder.encode(create.password),
                    Role.ROLE_USER
                )
            )
        }catch (e: Exception){
            println(e.message)
        }
    }

    override fun getOne(id: Long): UserResponse {
        repository.findByIdAndDeletedFalse(id)?.let { user ->
            return UserResponse(
                id = user.id!!,
                phoneNumber = user.phoneNumber,
                firstName = user.firstName,
                lastName = user.lastName,
            )
        }
        throw UserNotFoundException()
    }
    @Transactional
    override fun update(id: Long, update: UserUpdateRequest) {
        repository.findByIdAndDeletedFalse(id)?.let { user ->
            update.run {
                this.phoneNumber?.let { phone ->
                    repository.existsByPhoneNumber(phone).takeIf { it }?.let {throw PhoneNumberAlreadyExistsException() }
                    user.phoneNumber = phone
                }
                this.firstName?.let { firstName ->
                    user.firstName = firstName
                }
                this.lastName?.let { lastName ->
                    user.lastName = lastName
                }
                repository.save(user)
                return
            }
        }
        throw UserNotFoundException()
    }

    @Transactional
    override fun delete(id: Long) {
        repository.findByIdAndDeletedFalse(id)?.let { user ->
            repository.trash(id)
            return
        }
        throw UserNotFoundException()
    }

    override fun updateStatus(hash: String) {
        TODO("Not yet implemented")
    }

    override fun getAll(pageable: Pageable): Page<UserResponse> {
        return repository.findAll(pageable).map { user ->
            UserResponse(
                id = user.id!!,
                phoneNumber = user.phoneNumber,
                firstName = user.firstName,
                lastName = user.lastName,
            )
        }
    }
}

@Service
class CustomUserService(
    private val repository: UserRepository
) : UserDetailsService {
    override fun loadUserByUsername(phoneNumber: String): UserDetails {
        return repository.findByPhoneNumberAndDeletedFalse(phoneNumber)?.let {
            UserDetailsResponse(
                id = it.id!!,
                phoneNumber = it.phoneNumber,
                firstName = it.firstName,
                lastName = it.lastName,
                role = it.role,
                mypassword = it.password
            )
        }  ?: throw UserNotFoundException()
    }
}

//CategoryService
interface CategoryService {
    fun create(create: CreateCategoryDto)
    fun getOne(id: Long): CategoryResponse
    fun update(id: Long, update: CategoryUpdateRequest)
    fun delete(id: Long)
    fun getAll(pageable: Pageable): Page<CategoryResponse>
}

@Service
class CategoryServiceImpl(
    private val repository: CategoryRepository
) : CategoryService {
    override fun create(create: CreateCategoryDto) {
        repository.existsCategoryByNameAndDeletedFalse(create.name).takeIf { it == true}?.let {
            throw CategoryAlreadyExistsException()
        }
        repository.save(
            Category(
                create.name,
                create.description,
            )
        )
    }

    override fun getOne(id: Long): CategoryResponse {
        repository.findByIdAndDeletedFalse(id)?.let { category ->
            return CategoryResponse(
                id = category.id!!,
                name = category.name,
                description = category.description,
            )
        }
        throw CategoryNotFoundException()
    }

    override fun update(id: Long, update: CategoryUpdateRequest) {
        repository.findByIdAndDeletedFalse(id)?.let { category ->
            update.run {
                this.name?.let { name ->
                    repository.existsCategoryByNameAndDeletedFalse(name).takeIf { it }?.let {
                        throw CategoryAlreadyExistsException()
                    }
                    category.name = name
                }
                this.description?.let { description ->
                    category.description = description
                }
            }
            repository.save(category)
            return
        }
        throw CategoryNotFoundException()
    }

    override fun delete(id: Long) {
        repository.findByIdAndDeletedFalse(id)?.let { category ->
            repository.trash(id)
            return
        }
        throw CategoryNotFoundException()
    }

    override fun getAll(pageable: Pageable): Page<CategoryResponse> {
        return repository.findAll(pageable).map { category ->
            CategoryResponse(
                id = category.id!!,
                name = category.name,
                description = category.description,
            )
        }
    }
}