package com.lifesync.trustsystem.Repository;

import com.lifesync.trustsystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface UserRepository extends JpaRepository<User, Long> {
}