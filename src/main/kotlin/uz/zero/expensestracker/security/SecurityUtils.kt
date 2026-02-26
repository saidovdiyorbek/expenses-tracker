package uz.zero.expensestracker.security

import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import uz.zero.expensestracker.Role
import uz.zero.expensestracker.UserDetailsResponse
import uz.zero.expensestracker.UserNotAuthenticatedException

@Component
class SecurityUtils {

    fun getCurrentUser(): UserDetailsResponse? {
        val authentication = SecurityContextHolder.getContext().authentication
        return authentication.principal as UserDetailsResponse?
    }

    fun getCurrentUserId(): Long{
        return getCurrentUser()?.id
            ?: throw UserNotAuthenticatedException()
    }

    fun getCurrentUserName(): String {
        return getCurrentUser()?.username
            ?: throw UserNotAuthenticatedException()
    }

    fun getCurrentUserRole(): Role {
        return getCurrentUser()?.role
            ?: throw RuntimeException("User not authenticated")
    }

    fun isAdmin(): Boolean {
        return getCurrentUser()?.role == Role.ROLE_ADMIN
    }

    /*fun isUserActive(): Boolean {
        return getCurrentUser()?. == Status.ACTIVE
    }*/
}