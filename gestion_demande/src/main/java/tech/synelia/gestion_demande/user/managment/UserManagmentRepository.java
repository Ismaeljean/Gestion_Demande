package tech.synelia.gestion_demande.user.managment;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import tech.synelia.gestion_demande.dao.entity.User;

@Repository
public interface UserManagmentRepository extends JpaRepository<User, Integer>{
	
	@Query("select e from User e where e.email = :email and e.password = :password and e.isDeleted = :isDeleted")
	User findByEmailAndPassword(@Param("email")String login, @Param("password")String password, @Param("isDeleted")Boolean isDeleted);

}