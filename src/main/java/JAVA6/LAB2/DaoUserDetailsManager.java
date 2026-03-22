package JAVA6.LAB2;

import JAVA6.LAB2.dao.UserDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class DaoUserDetailsManager implements UserDetailsService {
    @Autowired
    UserDAO dao;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        JAVA6.LAB2.entity.User user = dao.findById(username)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy user"));

        String password = user.getPassword();
        String[] roles = user.getUserRoles().stream()
                .map(ur -> ur.getRole().getId().substring(5)) // Bỏ chữ ROLE_
                .toList().toArray(String[]::new);

        return User.withUsername(username).password(password).roles(roles).build();
    }
}