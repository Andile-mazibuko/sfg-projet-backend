package com.agilesync.AgileSync.repo;

import com.agilesync.AgileSync.model.Document;
import com.agilesync.AgileSync.model.Sprint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SprintRepo extends JpaRepository<Sprint, Long> {
    List<Sprint> findByDoc(Document doc);
}
