package com.cloudtech.biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class LivroControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(new LivroController()).build();
    }

    @Test
    void deveRetornarHome() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sistema").value("Biblioteca CloudTech Solutions"));
    }

    @Test
    void deveListarLivros() throws Exception {
        mockMvc.perform(get("/livros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titulo").value("Clean Code"));
    }

    @Test
    void deveBuscarLivroPorId() throws Exception {
        mockMvc.perform(get("/livros/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.editora").value("Alta Books"));
    }

    @Test
    void deveCadastrarLivro() throws Exception {
        String json = """
                {
                  "titulo": "DDD",
                  "autor": "Eric Evans",
                  "editora": "Alta Books",
                  "ano": 2016,
                  "categoria": "Arquitetura",
                  "status": "DISPONIVEL"
                }
                """;

        mockMvc.perform(post("/livros/cadastrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.titulo").value("DDD"));
    }

    @Test
    void deveAlterarLivro() throws Exception {
        String json = """
                {
                  "status": "EMPRESTADO"
                }
                """;

        mockMvc.perform(put("/livros/alterar/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("EMPRESTADO"));
    }

    @Test
    void deveRetornarDocumentacao() throws Exception {
        mockMvc.perform(get("/documentacao"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.api").value("Biblioteca REST API"));
    }
}