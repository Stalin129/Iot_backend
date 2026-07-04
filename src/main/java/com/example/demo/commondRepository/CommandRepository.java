package com.example.demo.commondRepository;

import com.example.demo.commandEntity.Command;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandRepository extends JpaRepository<Command, Long> {
}
