package Hackaton.animaux;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Démarre toute l'application : la base doit être lancée avant les tests
@SpringBootTest
@AutoConfigureMockMvc
public class AnimalControllerTest {

    // Envoie de fausses requêtes HTTP à l'API, sans navigateur
    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAnimals_withoutFilter_returns200() throws Exception {
        mockMvc.perform(get("/animals"))
                .andExpect(status().isOk());
    }

    @Test
    void getAnimals_withNameAnyCase_returns200() throws Exception {
        mockMvc.perform(get("/animals").param("name", "NALA"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Nala"));
    }

    @Test
    void getAnimals_unknownName_returns404() throws Exception {
        mockMvc.perform(get("/animals").param("name", "dragon"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getAnimalsWithSpecies_returns200WithFullSpecies() throws Exception {
        mockMvc.perform(get("/animals/with-species"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].species.name").exists());
    }
}
