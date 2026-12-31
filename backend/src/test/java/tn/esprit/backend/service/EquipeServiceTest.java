package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceTest {

    @Mock
    EquipeRepository equipeRepository;

    @Mock
    EntrepriseRepository entrepriseRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl service;

    Equipe equipe = Equipe.builder().id(1L).nom("DevOps").build();

    @Test
    void addEquipe_savesAndReturnsIt() {
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals(equipe, service.addEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void updateEquipe_savesAndReturnsIt() {
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals(equipe, service.updateEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void deleteEquipe_deletesById() {
        service.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeById_returnsItWhenFound() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));

        assertEquals(equipe, service.getEquipeById(1L));
    }

    @Test
    void getEquipeById_returnsNullWhenMissing() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getEquipeById(99L));
    }

    @Test
    void getAllEquipes_returnsTheList() {
        when(equipeRepository.findAll()).thenReturn(List.of(equipe));

        assertEquals(List.of(equipe), service.getAllEquipes());
    }

    @Test
    void getEquipesByEntreprise_returnsItsEquipes() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(equipe));

        assertEquals(List.of(equipe), service.getEquipesByEntreprise(5L));
    }

    @Test
    void assignEquipeToEntreprise_linksThem() {
        Entreprise entreprise = Entreprise.builder().id(5L).nom("ESPRIT").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = service.assignEquipeToEntreprise(1L, 5L);

        assertEquals(entreprise, result.getEntreprise());
    }

    @Test
    void assignEquipeToProjet_addsTheProjet() {
        Projet projet = Projet.builder().id(7L).sujet("Pipeline CI/CD").build();
        equipe.setProjets(new ArrayList<>());
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = service.assignEquipeToProjet(1L, 7L);

        assertTrue(result.getProjets().contains(projet));
    }
}
