package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl service;

    Projet projet = Projet.builder().id(1L).sujet("Pipeline CI/CD").build();

    @Test
    void addProjet_savesAndReturnsIt() {
        when(projetRepository.save(projet)).thenReturn(projet);

        assertEquals(projet, service.addProjet(projet));
        verify(projetRepository).save(projet);
    }

    @Test
    void updateProjet_savesAndReturnsIt() {
        when(projetRepository.save(projet)).thenReturn(projet);

        assertEquals(projet, service.updateProjet(projet));
        verify(projetRepository).save(projet);
    }

    @Test
    void deleteProjet_deletesById() {
        service.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById_returnsItWhenFound() {
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        assertEquals(projet, service.getProjetById(1L));
    }

    @Test
    void getProjetById_returnsNullWhenMissing() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getProjetById(99L));
    }

    @Test
    void getAllProjets_returnsTheList() {
        when(projetRepository.findAll()).thenReturn(List.of(projet));

        assertEquals(List.of(projet), service.getAllProjets());
    }
}
