package com.asimbal.first_java_crud;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:customer-statistics-tests")
@Transactional
class CustomerStatisticsTests {

    @Autowired
    private CustomerController controller;

    @Autowired
    private CustomerRepository repository;

    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void statisticsReturnsZeroForEmptyDatabase() throws Exception {
        assertStatistics(0);
    }

    @Test
    void statisticsReflectsCustomerCreationUpdateAndDeletion() throws Exception {
        mvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Alice\",\"email\":\"alice@example.com\"}"))
                .andExpect(status().isCreated());
        Customer second = repository.save(new Customer("Bob", "bob@example.com"));
        assertStatistics(2);

        mvc.perform(get("/api/customers/{id}", second.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Bob"));
        mvc.perform(put("/api/customers/{id}", second.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Bob Updated\",\"email\":\"bob@example.com\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Bob Updated"));
        assertStatistics(2);

        mvc.perform(delete("/api/customers/{id}", second.getId()))
                .andExpect(status().isNoContent());
        assertStatistics(1);
    }

    private void assertStatistics(int count) throws Exception {
        mvc.perform(get("/api/customers/statistics"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().json("{\"totalCustomers\":" + count
                        + ",\"contributorStudentId\":\"78453\"}"));
    }
}
