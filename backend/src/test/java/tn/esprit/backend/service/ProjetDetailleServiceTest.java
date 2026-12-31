package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl service;

    ProjetDetaille projetDetaille = ProjetDetaille.builder().id(1L).description("Backend Spring").build();

    @Test
    void addProjetDetaille_savesAndReturnsIt() {
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);

        assertEquals(projetDetaille, service.addProjetDetaille(projetDetaille));
        verify(projetDetailleRepository).save(projetDetaille);
    }

    @Test
    void updateProjetDetaille_savesAndReturnsIt() {
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);

        assertEquals(projetDetaille, service.updateProjetDetaille(projetDetaille));
        verify(projetDetailleRepository).save(projetDetaille);
    }

    @Test
    void deleteProjetDetaille_deletesById() {
        service.deleteProjetDetaille(1L);

        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleById_returnsItWhenFound() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));

        assertEquals(projetDetaille, service.getProjetDetailleById(1L));
    }

    @Test
    void getProjetDetailleById_returnsNullWhenMissing() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetailles_returnsTheList() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(projetDetaille));

        assertEquals(List.of(projetDetaille), service.getAllProjetsDetailles());
    }

    @Test
    void getProjetDetaillesByProjet_returnsItsDetails() {
        when(projetDetailleRepository.findByProjetId(7L)).thenReturn(List.of(projetDetaille));

        assertEquals(List.of(projetDetaille), service.getProjetDetaillesByProjet(7L));
    }

    @Test
    void assignProjetDetailleToProjet_linksThem() {
        Projet projet = Projet.builder().id(7L).sujet("Pipeline CI/CD").build();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);

        ProjetDetaille result = service.assignProjetDetailleToProjet(1L, 7L);

        assertEquals(projet, result.getProjet());
    }
}
