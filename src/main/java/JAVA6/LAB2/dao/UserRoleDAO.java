package JAVA6.LAB2.dao;

import JAVA6.LAB2.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRoleDAO extends JpaRepository<UserRole, Long> {}