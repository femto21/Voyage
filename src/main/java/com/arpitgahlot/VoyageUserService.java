package com.arpitgahlot;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoyageUserService {

    private final VoyageUserRepository voyageUserRepository;

    public VoyageUserService(VoyageUserRepository voyageUserRepository) {
        this.voyageUserRepository = voyageUserRepository;
    }

    public List<VoyageUser> getAllVoyageUsers() {
        return voyageUserRepository.findAll();
    }

    public void insertVoyageUser(VoyageUser voyageUser) {
        voyageUserRepository.save(voyageUser);
    }

    public VoyageUser getVoyageUserById(Integer id) {
        return voyageUserRepository.findById(id).orElseThrow(() -> new IllegalStateException(
                id + " not found"));
    }
}
