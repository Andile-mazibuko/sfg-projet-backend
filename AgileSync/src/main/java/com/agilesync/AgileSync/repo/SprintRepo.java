package com.agilesync.AgileSync.repo;

import com.agilesync.AgileSync.model.Sprint;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SprintRepo extends JpaRepository<Sprint, Long> {
}
