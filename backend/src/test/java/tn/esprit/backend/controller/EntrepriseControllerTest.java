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
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService service;

    @InjectMocks
    EntrepriseController controller;

    MockMvc mockMvc;
    Entreprise entreprise = Entreprise.builder().id(1L).nom("ESPRIT").build();
    String json = "{\"nom\":\"ESPRIT\"}";

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void all_returnsJsonList() throws Exception {
        when(service.getAllEntreprises()).thenReturn(List.of(entreprise));

        mockMvc.perform(get("/entreprise/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").value("ESPRIT"));
    }

    @Test
    void get_returnsOne() throws Exception {
        when(service.getEntrepriseById(1L)).thenReturn(entreprise);

        mockMvc.perform(get("/entreprise/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("ESPRIT"));
    }

    @Test
    void add_returnsSaved() throws Exception {
        when(service.addEntreprise(any(Entreprise.class))).thenReturn(entreprise);

        mockMvc.perform(post("/entreprise/add").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void update_returnsSaved() throws Exception {
        when(service.updateEntreprise(any(Entreprise.class))).thenReturn(entreprise);

        mockMvc.perform(put("/entreprise/update").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void delete_callsService() throws Exception {
        mockMvc.perform(delete("/entreprise/delete/1"))
                .andExpect(status().isOk());

        verify(service).deleteEntreprise(1L);
    }
}
