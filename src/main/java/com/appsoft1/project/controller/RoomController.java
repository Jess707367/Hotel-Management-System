package com.appsoft1.project.controller;

import com.appsoft1.project.model.Room;
import com.appsoft1.projects.service.RoomService; // Correct package

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/room")
public class RoomController {

    @Autowired
    private RoomService roomService;

    // Show add room form
    @GetMapping("/add")
    public String showAddRoomForm(Model model) {
        model.addAttribute("room", new Room());
        return "RoomForm"; // templates/RoomForm.html
    }

    // Handle add room
    @PostMapping("/add")
    public String addRoom(@ModelAttribute Room room) {
        roomService.addRoom(room);
        return "redirect:/room/list"; // Redirect to room list after adding
    }

    // List all rooms
    @GetMapping("/list")
    public String listRooms(Model model) {
        model.addAttribute("rList", roomService.getAllRoom());
        return "RoomList"; // templates/RoomList.html
    }

    // Delete room using request parameter
    @GetMapping("/delete")
    public String deleteRoom(@RequestParam("id") long id) {
        roomService.deleteRoom(id);
        return "redirect:/room/list";
    }

    // Show edit room form using request parameter
    @GetMapping("/edit")
    public String showEditRoomForm(@RequestParam("id") long id, Model model) {
        model.addAttribute("rModel", roomService.getRoomById(id));
        return "RoomEditForm"; // templates/RoomEditForm.html
    }

    // Handle update
    @PostMapping("/update")
    public String updateRoom(@ModelAttribute Room room) {
        roomService.updateRoom(room);
        return "redirect:/room/list";
    }
}
