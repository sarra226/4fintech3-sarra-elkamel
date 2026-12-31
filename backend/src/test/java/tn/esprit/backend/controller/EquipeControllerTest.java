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
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService service;

    @InjectMocks
    EquipeController controller;

    MockMvc mockMvc;
    Equipe equipe = Equipe.builder().id(1L).nom("DevOps").build();
    String json = "{\"nom\":\"DevOps\"}";

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void all_returnsJsonList() throws Exception {
        when(service.getAllEquipes()).thenReturn(List.of(equipe));

        mockMvc.perform(get("/equipe/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").value("DevOps"));
    }

    @Test
    void get_returnsOne() throws Exception {
        when(service.getEquipeById(1L)).thenReturn(equipe);

        mockMvc.perform(get("/equipe/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("DevOps"));
    }

    @Test
    void add_returnsSaved() throws Exception {
        when(service.addEquipe(any(Equipe.class))).thenReturn(equipe);

        mockMvc.perform(post("/equipe/add").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void update_returnsSaved() throws Exception {
        when(service.updateEquipe(any(Equipe.class))).thenReturn(equipe);

        mockMvc.perform(put("/equipe/update").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void delete_callsService() throws Exception {
        mockMvc.perform(delete("/equipe/delete/1"))
                .andExpect(status().isOk());

        verify(service).deleteEquipe(1L);
    }

    @Test
    void byEntreprise_returnsJsonList() throws Exception {
        when(service.getEquipesByEntreprise(5L)).thenReturn(List.of(equipe));

        mockMvc.perform(get("/equipe/by-entreprise/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").value("DevOps"));
    }

    @Test
    void assignEntreprise_returnsEquipe() throws Exception {
        when(service.assignEquipeToEntreprise(1L, 5L)).thenReturn(equipe);

        mockMvc.perform(put("/equipe/assign-entreprise/1/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("DevOps"));
    }

    @Test
    void assignProjet_returnsEquipe() throws Exception {
        when(service.assignEquipeToProjet(1L, 7L)).thenReturn(equipe);

        mockMvc.perform(put("/equipe/assign-projet/1/7"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("DevOps"));
    }
}
