package com.example.cinema.service;

import com.example.cinema.model.SocietePub;
import com.example.cinema.repository.SocietePubRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SocietePubService {
    private final SocietePubRepository societePubRepository;

    public SocietePubService(SocietePubRepository societePubRepository) {
        this.societePubRepository = societePubRepository;
    }

    public List<SocietePub> findAll() {
        return societePubRepository.findAll();
    }

    public SocietePub findById(Long id) {
        return societePubRepository.findById(id).orElse(null);
    }

    public SocietePub findByNomSociete(String nomSociete) {
        return societePubRepository.findByNomSociete(nomSociete);
    }

    public SocietePub save(SocietePub societePub) {
        return societePubRepository.save(societePub);
    }

    public void deleteById(Long id) {
        societePubRepository.deleteById(id);
    }
}
