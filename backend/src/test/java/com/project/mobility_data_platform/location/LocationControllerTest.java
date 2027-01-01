package com.project.mobility_data_platform.location;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(LocationController.class)
class LocationControllerTest {

    @Autowired MockMvc mvc;
    @MockitoBean LocationService service;

    @Test
    void invalidInputReturns400() throws Exception {
        mvc.perform(post("/api/v1/locations")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"\",\"latitude\":200,\"longitude\":0}"))
           .andExpect(status().isBadRequest());
    }
}