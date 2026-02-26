package uz.zero.expensestracker

import jakarta.transaction.Transactional
import org.slf4j.LoggerFactory
import org.springframework.boot.CommandLineRunner
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component

@Component
class UserLoader(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) : CommandLineRunner{
    private val logger = LoggerFactory.getLogger(this::class.java)
    @Transactional
    override fun run(vararg args: String?) {
        createAdminUser()
    }

    private fun createAdminUser(){
        try {
            val phoneNumber = "+998990026385"
            if (userRepository.findByPhoneNumber(phoneNumber) != null) return
            logger.info("Creating admin user...")
            val firstName = "Eshmat"
            val lastName = "Toshmatov"

            val adminUser = User(
                firstName,
                lastName,
                phoneNumber,
                password = passwordEncoder.encode("admin123"),
                Role.ROLE_ADMIN
            )
            userRepository.save(adminUser)
        }catch (ex: Exception){
            logger.warn("Couldn't create admin user. Stacktrace: ${ex.stackTraceToString()}")
        }
    }
}