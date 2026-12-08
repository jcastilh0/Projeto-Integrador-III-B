package com.jcastilh0.task_manager_project.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jcastilh0.task_manager_project.entities.ProjectEntity;
import com.jcastilh0.task_manager_project.entities.UserEntity;

public interface ProjectRepository extends JpaRepository<ProjectEntity, Long>{
    List<ProjectEntity> findByMembers(UserEntity user);
}
