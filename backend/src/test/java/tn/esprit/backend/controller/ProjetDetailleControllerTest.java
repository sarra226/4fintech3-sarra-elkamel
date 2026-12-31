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
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService service;

    @InjectMocks
    ProjetDetailleController controller;

    MockMvc mockMvc;
    ProjetDetaille projetDetaille = ProjetDetaille.builder().id(1L).description("Backend Spring").build();
    String json = "{\"description\":\"Backend Spring\"}";

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void all_returnsJsonList() throws Exception {
        when(service.getAllProjetsDetailles()).thenReturn(List.of(projetDetaille));

        mockMvc.perform(get("/projet-detaille/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].description").value("Backend Spring"));
    }

    @Test
    void get_returnsOne() throws Exception {
        when(service.getProjetDetailleById(1L)).thenReturn(projetDetaille);

        mockMvc.perform(get("/projet-detaille/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Backend Spring"));
    }

    @Test
    void add_returnsSaved() throws Exception {
        when(service.addProjetDetaille(any(ProjetDetaille.class))).thenReturn(projetDetaille);

        mockMvc.perform(post("/projet-detaille/add").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void update_returnsSaved() throws Exception {
        when(service.updateProjetDetaille(any(ProjetDetaille.class))).thenReturn(projetDetaille);

        mockMvc.perform(put("/projet-detaille/update").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void delete_callsService() throws Exception {
        mockMvc.perform(delete("/projet-detaille/delete/1"))
                .andExpect(status().isOk());

        verify(service).deleteProjetDetaille(1L);
    }

    @Test
    void byProjet_returnsJsonList() throws Exception {
        when(service.getProjetDetaillesByProjet(7L)).thenReturn(List.of(projetDetaille));

        mockMvc.perform(get("/projet-detaille/by-projet/7"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].description").value("Backend Spring"));
    }

    @Test
    void assignProjet_returnsDetail() throws Exception {
        when(service.assignProjetDetailleToProjet(1L, 7L)).thenReturn(projetDetaille);

        mockMvc.perform(put("/projet-detaille/assign-projet/1/7"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Backend Spring"));
    }
}
