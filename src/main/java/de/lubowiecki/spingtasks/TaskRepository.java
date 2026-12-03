package de.lubowiecki.spingtasks;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // optional
public interface TaskRepository extends JpaRepository<Task, Long> {
}