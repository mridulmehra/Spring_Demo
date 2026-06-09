package org.example.springbootjpa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    // save, findById, findAll, deleteById — all available for FREE
}
