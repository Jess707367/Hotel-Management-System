package com.appsoft1.project.Repository;

import com.appsoft1.project.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    // No extra methods needed for basic CRUD operations
}
