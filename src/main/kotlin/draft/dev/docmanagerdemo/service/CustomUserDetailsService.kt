package draft.dev.docmanagerdemo.service

import draft.dev.docmanagerdemo.repository.UserRepository
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service

@Service
class CustomUserDetailsService(
    private val repo: UserRepository
) : UserDetailsService {

    override fun loadUserByUsername(username: String): UserDetails {


        val user = repo.findByUsername(username)
            ?: throw UsernameNotFoundException("User not found")



        return org.springframework.security.core.userdetails.User
            .withUsername(user.username)
            .password(user.password)
            .roles(user.role)
            .build()
    }
}