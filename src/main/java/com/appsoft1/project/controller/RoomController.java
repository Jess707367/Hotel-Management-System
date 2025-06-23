package com.appsoft1.project.controller;

import com.appsoft1.project.model.Room;
import com.appsoft1.projects.service.RoomService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ModelAttribute;


@Controller
@RequestMapping("/room")
public class RoomController {
    
    @Autowired
    private RoomService roomService;

    @GetMapping("/add")
    public String showAddRoomForm() {
        return "RoomForm";
    }

    @PostMapping("/add")
    public String addRoom(@ModelAttribute Room room) {
        roomService.addRoom(room);
        return "RoomForm";
    }

    @GetMapping("/list")
    public String listRooms(Model model) {
        model.addAttribute("rList", roomService.getAllRoom());
        return "RoomList";
    }

    @GetMapping("/delete")
    public String deleteRoom(@RequestParam("id") long id) {
        roomService.deleteRoom(id);
        return "redirect:/room/list";
    }

    @GetMapping("/edit")
    public String showEditRoomForm(@RequestParam("id") long id, Model model) {
        model.addAttribute("rModel", roomService.getRoomById(id));
        return "RoomEditForm";
    }

    @PostMapping("/update")
    public String updateRoom(@ModelAttribute Room room) {
        roomService.updateRoom(room);
        return "redirect:/room/list";
    }
}
