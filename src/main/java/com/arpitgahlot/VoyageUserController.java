package com.arpitgahlot;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/users")
public class VoyageUserController {

    private final VoyageUserService voyageUserService;

    public VoyageUserController(VoyageUserService voyageUserService) {
        this.voyageUserService = voyageUserService;
    }

    @GetMapping
    public List<VoyageUser> getUsers(){
       return voyageUserService.getAllVoyageUsers();
    }

    @GetMapping("{id}")
    public VoyageUser getUserById(@PathVariable Integer id){
        return voyageUserService.getVoyageUserById(id);
    }

    @PostMapping
    public void addNewUser(@RequestBody VoyageUser voyageUser) {
        voyageUserService.insertVoyageUser(voyageUser);
    }
}
