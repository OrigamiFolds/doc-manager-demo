package draft.dev.docmanagerdemo.controller

import draft.dev.docmanagerdemo.util.JwtUtil
import draft.dev.docmanagerdemo.service.CustomUserDetailsService
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/auth")
class AuthController(
    private val authenticationManager: AuthenticationManager,
    private val userDetailsService: CustomUserDetailsService,
    private val jwtUtil: JwtUtil
) {

    @PostMapping("/login")
    fun login(
        @RequestParam username: String,
        @RequestParam password: String
    ): String {
        authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(username, password)
        )

        val user: UserDetails = userDetailsService.loadUserByUsername(username)
        return jwtUtil.generateToken(user.username)
    }

    @GetMapping("/secure")
    fun secureEndpoint(@RequestHeader("Authorization") authHeader: String): String {
        // Expect header: "Bearer <token>"
        val token = authHeader.removePrefix("Bearer ").trim()
        val username = jwtUtil.extractUsername(token)

        return if (jwtUtil.validateToken(token, username)) {
            "Access granted to special endpoint"
        } else {
            "Invalid token"
        }
    }



}