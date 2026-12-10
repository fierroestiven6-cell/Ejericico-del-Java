package com.com.sena.sistema_gestion_academica;

import com.com.sena.sistema_gestion_academica.repository.AprendizRepository;
import com.com.sena.sistema_gestion_academica.repository.ProgramaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SistemaGestionAcademicaApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AprendizRepository aprendizRepository;

    @Autowired
    private ProgramaRepository programaRepository;

    @BeforeEach
    void limpiarDatos() {
        aprendizRepository.deleteAll();
        programaRepository.deleteAll();
    }

    @Test
    void healthEndpointResponde() throws Exception {
        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void raizYIndexSirvenLaMismaAplicacion() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(forwardedUrl("/index.html"));

        mockMvc.perform(get("/index.html"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_HTML))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("<title>")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("/css/styles.css")));
    }

    @Test
    void crudAprendizCompleto() throws Exception {
        String crear = """
                {"documento":"1001","nombres":"Ana","apellidos":"Ruiz",
                 "correo":"ana@example.com","telefono":"+573001234567",
                 "fechaNacimiento":"2004-05-10","ciudad":"Bogota","estado":"activo"}
                """;

        mockMvc.perform(post("/api/aprendices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(crear))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.documento").value("1001"))
                .andExpect(jsonPath("$.telefono").value("+573001234567"));

        Long id = aprendizRepository.findByDocumento("1001").orElseThrow().getId();

        mockMvc.perform(get("/api/aprendices"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombres").value("Ana"));
        mockMvc.perform(get("/api/aprendices/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.apellidos").value("Ruiz"));

        String actualizar = """
                {"documento":"1001","nombres":"Ana Maria","apellidos":"Ruiz",
                 "correo":"ana@example.com","telefono":"+573001234567",
                 "fechaNacimiento":"2004-05-10","ciudad":"Bogota","estado":"activo"}
                """;
        mockMvc.perform(put("/api/aprendices/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(actualizar))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombres").value("Ana Maria"));

        mockMvc.perform(delete("/api/aprendices/{id}", id))
                .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/aprendices/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    void buscaAprendicesPorNombreApellidoDocumento() throws Exception {
        String aprendiz = """
                {"documento":"ABC123","nombres":"Carlos","apellidos":"Martinez",
                 "correo":"carlos@example.com","estado":"activo"}
                """;
        mockMvc.perform(post("/api/aprendices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(aprendiz))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/api/aprendices/buscar").param("texto", "martinez"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombres").value("Carlos"));
        mockMvc.perform(get("/api/aprendices/buscar").param("texto", "ABC"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].documento").value("ABC123"));
    }

    @Test
    void validaAprendizInvalido() throws Exception {
        mockMvc.perform(post("/api/aprendices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"documento\":\"\",\"nombres\":\"\",\"apellidos\":\"\",\"correo\":\"mal\",\"estado\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.validationErrors").exists());
    }

    @Test
    void rechazaDocumentoDuplicado() throws Exception {
        String aprendiz = """
                {"documento":"DUPLICADO","nombres":"Uno","apellidos":"Dos",
                 "correo":"uno@example.com","estado":"activo"}
                """;
        mockMvc.perform(post("/api/aprendices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(aprendiz))
                .andExpect(status().isCreated());
        mockMvc.perform(post("/api/aprendices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(aprendiz))
                .andExpect(status().isConflict());
    }

    @Test
    void crudProgramaCompleto() throws Exception {
        String crear = """
                {"nombre":"Analisis y Desarrollo de Software","codigo":"ADSO",
                 "nivel":"Tecnólogo","duracion":24,"estado":"activo"}
                """;
        mockMvc.perform(post("/api/programas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(crear))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.codigo").value("ADSO"));

        Long id = programaRepository.findByCodigo("ADSO").orElseThrow().getId();
        mockMvc.perform(get("/api/programas/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.duracion").value(24));

        mockMvc.perform(put("/api/programas/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(crear))
                .andExpect(status().isOk());
        mockMvc.perform(delete("/api/programas/{id}", id))
                .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/programas/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    void rechazaCodigoDuplicadoYDuracionInvalida() throws Exception {
        String programa = """
                {"nombre":"Uno","codigo":"P1","nivel":"Técnico","duracion":12,"estado":"activo"}
                """;
        mockMvc.perform(post("/api/programas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(programa))
                .andExpect(status().isCreated());
        mockMvc.perform(post("/api/programas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(programa))
                .andExpect(status().isConflict());

        mockMvc.perform(post("/api/programas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"Dos\",\"codigo\":\"P2\",\"nivel\":\"Tecnólogo\",\"duracion\":0,\"estado\":\"activo\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void aceptaTelefonoE164YFormatoLocalExistente() throws Exception {
        mockMvc.perform(post("/api/aprendices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"documento\":\"TEL1\",\"nombres\":\"Uno\",\"apellidos\":\"Local\",\"correo\":\"uno@example.com\",\"telefono\":\"3001234567\",\"estado\":\"activo\"}"))
                .andExpect(status().isCreated());
        mockMvc.perform(post("/api/aprendices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"documento\":\"TEL2\",\"nombres\":\"Dos\",\"apellidos\":\"Internacional\",\"correo\":\"dos@example.com\",\"telefono\":\"+573001234567\",\"estado\":\"activo\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/api/aprendices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"documento\":\"TEL3\",\"nombres\":\"Tres\",\"apellidos\":\"Error\",\"correo\":\"tres@example.com\",\"telefono\":\"call-me\",\"estado\":\"activo\"}"))
                .andExpect(status().isBadRequest());
    }
}
