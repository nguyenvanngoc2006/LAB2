package JAVA6.LAB2.dao;

import JAVA6.LAB2.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RoleDAO extends JpaRepository<Role, String> {}