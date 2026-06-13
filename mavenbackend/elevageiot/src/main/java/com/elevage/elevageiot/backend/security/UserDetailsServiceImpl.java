package com.elevage.elevageiot.backend.security;

//import com.elevage.elevageiot.backend.model.Eleveur;
import com.elevage.elevageiot.backend.model.User;
import com.elevage.elevageiot.backend.repository.UserRepository;


//import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Utilisateur non trouvé")
                );
        
        // 🔐 BLOQUER un éleveur non validé
        //if (user instanceof Eleveur && !((Eleveur) user).isActive()) {
            //throw new DisabledException("Compte en attente de validation par un administrateur");
        //}        

        return new CustomUserDetails(user);
    }
}
