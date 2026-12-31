package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl service;

    Entreprise entreprise = Entreprise.builder().id(1L).nom("ESPRIT").build();

    @Test
    void addEntreprise_savesAndReturnsIt() {
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        assertEquals(entreprise, service.addEntreprise(entreprise));
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void updateEntreprise_savesAndReturnsIt() {
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        assertEquals(entreprise, service.updateEntreprise(entreprise));
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void deleteEntreprise_deletesById() {
        service.deleteEntreprise(1L);

        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseById_returnsItWhenFound() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));

        assertEquals(entreprise, service.getEntrepriseById(1L));
    }

    @Test
    void getEntrepriseById_returnsNullWhenMissing() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises_returnsTheList() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(entreprise));

        assertEquals(List.of(entreprise), service.getAllEntreprises());
    }
}
