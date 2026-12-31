package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService service;

    @InjectMocks
    ProjetController controller;

    MockMvc mockMvc;
    Projet projet = Projet.builder().id(1L).sujet("Pipeline CI/CD").build();
    String json = "{\"sujet\":\"Pipeline CI/CD\"}";

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void all_returnsJsonList() throws Exception {
        when(service.getAllProjets()).thenReturn(List.of(projet));

        mockMvc.perform(get("/projet/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].sujet").value("Pipeline CI/CD"));
    }

    @Test
    void get_returnsOne() throws Exception {
        when(service.getProjetById(1L)).thenReturn(projet);

        mockMvc.perform(get("/projet/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sujet").value("Pipeline CI/CD"));
    }

    @Test
    void add_returnsSaved() throws Exception {
        when(service.addProjet(any(Projet.class))).thenReturn(projet);

        mockMvc.perform(post("/projet/add").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void update_returnsSaved() throws Exception {
        when(service.updateProjet(any(Projet.class))).thenReturn(projet);

        mockMvc.perform(put("/projet/update").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void delete_callsService() throws Exception {
        mockMvc.perform(delete("/projet/delete/1"))
                .andExpect(status().isOk());

        verify(service).deleteProjet(1L);
    }
}
