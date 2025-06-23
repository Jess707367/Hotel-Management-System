package com.appsoft1.projects.service;

import java.util.List;

import com.appsoft1.project.model.Room;

public interface RoomService {

	void addRoom(Room r);

	void deleteRoom(long r);

	void updateRoom(Room r);

	Room getRoomById(long id);

	List<Room> getAllRoom();

}
