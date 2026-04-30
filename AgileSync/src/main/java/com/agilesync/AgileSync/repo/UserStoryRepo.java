package com.agilesync.AgileSync.repo;

import com.agilesync.AgileSync.model.UserStory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserStoryRepo extends JpaRepository<UserStory,Long> {
}
