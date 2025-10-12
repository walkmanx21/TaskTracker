package org.walkmanx21.tasktrackerbackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.walkmanx21.tasktrackerbackend.models.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

}
