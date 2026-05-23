package com.example.cinema.service;

import com.example.cinema.model.Publicite;
import com.example.cinema.repository.PubliciteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PubliciteService {
    private final PubliciteRepository publiciteRepository;

    public PubliciteService(PubliciteRepository publiciteRepository) {
        this.publiciteRepository = publiciteRepository;
    }

    public List<Publicite> findAll() {
        return publiciteRepository.findAll();
    }

    public Publicite findById(Long id) {
        return publiciteRepository.findById(id).orElse(null);
    }

    public List<Publicite> findBySocietePubId(Long idSocietePub) {
        return publiciteRepository.findBySocietePub_IdSocietePub(idSocietePub);
    }

    public Publicite save(Publicite publicite) {
        return publiciteRepository.save(publicite);
    }

    public void deleteById(Long id) {
        publiciteRepository.deleteById(id);
    }
}
