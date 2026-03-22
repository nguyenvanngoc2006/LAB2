package JAVA6.LAB2.dao;

import JAVA6.LAB2.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserDAO extends JpaRepository<User, String> {}