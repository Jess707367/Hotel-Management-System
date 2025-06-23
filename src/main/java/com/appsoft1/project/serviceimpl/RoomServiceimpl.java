package com.appsoft1.project.serviceimpl;

import com.appsoft1.project.Repository.RoomRepository;
import com.appsoft1.project.model.Room;
import com.appsoft1.projects.service.RoomService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RoomServiceimpl implements RoomService {
	@Autowired
	private RoomRepository RoomRepo;
	@Override
	public void addRoom(Room r) {
		RoomRepo.save(r);
	}

	@Override
	public void deleteRoom(long id) {
		RoomRepo.deleteById(id);
		
	}

	@Override
	public void updateRoom(Room r) {
		RoomRepo.save(r);
		
	}

	@Override
	public Room getRoomById(long id) {
		
		return RoomRepo.findById((long) id).get();
	}

	@Override
	public List<Room> getAllRoom() {
		return RoomRepo.findAll();
		
}
}   