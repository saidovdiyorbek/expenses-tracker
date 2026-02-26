package uz.zero.expensestracker

enum class Role {
    ROLE_USER,
    ROLE_ADMIN
}

enum class ErrorCode(val code: Int, val message: String) {
    USER_NOT_AUTHENTICATED(100, "USER_NOT_AUTHENTICATED"),
    USER_NOT_FOUND(101, "USER_NOT_FOUND"),
    INVALID_PASSWORD(102, "INVALID_PASSWORD"),
    USER_ALREADY_EXISTS(103, "USER_ALREADY_EXISTS"),
    PHONE_NUMBER_ALREADY_EXISTS(104, "PHONE_NUMBER_ALREADY_EXISTS"),

}
enum class Status {
    ACTIVE, INACTIVE
}
