package com.visionquest.domain.exception

/**
 * Base domain exception
 */
sealed class DomainException(message: String) : Exception(message)

/**
 * Authentication related exceptions
 */
class AuthenticationException(message: String) : DomainException(message)

/**
 * Network related exceptions
 */
class NetworkException(message: String) : DomainException(message)

/**
 * Data access exceptions
 */
class DataException(message: String) : DomainException(message)

/**
 * Validation exceptions
 */
class ValidationException(message: String) : DomainException(message)

/**
 * Game specific exceptions
 */
class GameException(message: String) : DomainException(message)

/**
 * General unknown exception
 */
class UnknownException(message: String) : DomainException(message)
