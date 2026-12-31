package com.cts.controller;

import com.cts.model.Student;
import com.cts.repository.StudentRepository;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StudentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        studentRepository.clear();
    }

    private Student createStudent(String name, Integer age, String email) {
        return new Student(null, name, age, email);
    }

    private Student saveStudent(String name, Integer age, String email) throws Exception {
        Student student = createStudent(name, age, email);
        String response = mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();
        return objectMapper.readValue(response, Student.class);
    }

    @Test
    @DisplayName("RULE-001: valid student name with 3-30 characters is accepted")
    void rule001_validNameAccepted() throws Exception {
        Student student = createStudent("Ann", 20, "ann@example.com");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name", is("Ann")));

        org.junit.jupiter.api.Assertions.assertEquals(1, studentRepository.findAll().size());
    }

    @Test
    @DisplayName("RULE-001: missing student name is rejected and storage remains unchanged")
    void rule001_missingNameRejected() throws Exception {
        Student student = createStudent(null, 20, "missingname@example.com");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isBadRequest());

        org.junit.jupiter.api.Assertions.assertEquals(0, studentRepository.findAll().size());
    }

    @Test
    @DisplayName("RULE-001: student name shorter than 3 characters is rejected and storage remains unchanged")
    void rule001_nameTooShortRejected() throws Exception {
        Student student = createStudent("Al", 20, "short@example.com");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isBadRequest());

        org.junit.jupiter.api.Assertions.assertEquals(0, studentRepository.findAll().size());
    }

    @Test
    @DisplayName("RULE-001: student name longer than 30 characters is rejected and storage remains unchanged")
    void rule001_nameTooLongRejected() throws Exception {
        Student student = createStudent("ABCDEFGHIJKLMNOPQRSTUVWXYZABCDE", 20, "long@example.com");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isBadRequest());

        org.junit.jupiter.api.Assertions.assertEquals(0, studentRepository.findAll().size());
    }

    @Test
    @DisplayName("RULE-002: minimum age boundary 18 is accepted")
    void rule002_minAgeAccepted() throws Exception {
        Student student = createStudent("Min Age", 18, "minage@example.com");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.age", is(18)));
    }

    @Test
    @DisplayName("RULE-002: maximum age boundary 60 is accepted")
    void rule002_maxAgeAccepted() throws Exception {
        Student student = createStudent("Max Age", 60, "maxage@example.com");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.age", is(60)));
    }

    @Test
    @DisplayName("RULE-002: age 17 (just below minimum) is rejected and storage remains unchanged")
    void rule002_ageBelowMinRejected() throws Exception {
        Student student = createStudent("Too Young", 17, "young@example.com");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isBadRequest());

        org.junit.jupiter.api.Assertions.assertEquals(0, studentRepository.findAll().size());
    }

    @Test
    @DisplayName("RULE-002: age 61 (just above maximum) is rejected and storage remains unchanged")
    void rule002_ageAboveMaxRejected() throws Exception {
        Student student = createStudent("Too Old", 61, "old@example.com");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isBadRequest());

        org.junit.jupiter.api.Assertions.assertEquals(0, studentRepository.findAll().size());
    }

    @Test
    @DisplayName("RULE-003: missing email is rejected and storage remains unchanged")
    void rule003_missingEmailRejected() throws Exception {
        Student student = createStudent("No Email", 25, null);

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isBadRequest());

        org.junit.jupiter.api.Assertions.assertEquals(0, studentRepository.findAll().size());
    }

    @Test
    @DisplayName("RULE-003: invalid email format is rejected and storage remains unchanged")
    void rule003_invalidEmailRejected() throws Exception {
        Student student = createStudent("Bad Email", 25, "not-an-email");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isBadRequest());

        org.junit.jupiter.api.Assertions.assertEquals(0, studentRepository.findAll().size());
    }

    @Test
    @DisplayName("RULE-004: duplicate email is rejected with 409 and storage remains unchanged")
    void rule004_duplicateEmailRejected() throws Exception {
        saveStudent("First Student", 22, "same@example.com");
        Student duplicate = createStudent("Second Student", 23, "same@example.com");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(duplicate)))
                .andExpect(status().isConflict());

        org.junit.jupiter.api.Assertions.assertEquals(1, studentRepository.findAll().size());
    }

    @Test
    @DisplayName("RULE-004: duplicate email comparison is case-insensitive and storage remains unchanged")
    void rule004_duplicateEmailCaseInsensitiveRejected() throws Exception {
        saveStudent("First Student", 22, "same@example.com");
        Student duplicate = createStudent("Second Student", 23, "SAME@EXAMPLE.COM");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(duplicate)))
                .andExpect(status().isConflict());

        org.junit.jupiter.api.Assertions.assertEquals(1, studentRepository.findAll().size());
    }

    @Test
    @DisplayName("RULE-005: student ID is automatically generated and unique")
    void rule005_idGeneratedAndUnique() throws Exception {
        Student first = saveStudent("First", 20, "first@example.com");
        Student second = saveStudent("Second", 21, "second@example.com");

        org.junit.jupiter.api.Assertions.assertNotNull(first.getId());
        org.junit.jupiter.api.Assertions.assertNotNull(second.getId());
        org.junit.jupiter.api.Assertions.assertNotEquals(first.getId(), second.getId());
    }

    @Test
    @DisplayName("RULE-006: GET /students/{id} returns 404 when student does not exist")
    void rule006_getMissingIdReturns404() throws Exception {
        mockMvc.perform(get("/students/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("RULE-006: DELETE /students/{id} returns 404 when student does not exist and storage remains unchanged")
    void rule006_deleteMissingIdReturns404() throws Exception {
        saveStudent("Existing", 30, "existing@example.com");

        mockMvc.perform(delete("/students/999"))
                .andExpect(status().isNotFound());

        org.junit.jupiter.api.Assertions.assertEquals(1, studentRepository.findAll().size());
    }

    @Test
    @DisplayName("RULE-007: rejected invalid request does not change existing student records")
    void rule007_rejectedRequestDoesNotChangeRecords() throws Exception {
        Student existing = saveStudent("Existing", 30, "existing@example.com");
        Student invalid = createStudent("A", 17, "bad-email");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest());

        org.junit.jupiter.api.Assertions.assertEquals(1, studentRepository.findAll().size());
        Student stored = studentRepository.findAll().get(0);
        org.junit.jupiter.api.Assertions.assertEquals(existing.getId(), stored.getId());
        org.junit.jupiter.api.Assertions.assertEquals("Existing", stored.getName());
        org.junit.jupiter.api.Assertions.assertEquals(30, stored.getAge());
        org.junit.jupiter.api.Assertions.assertEquals("existing@example.com", stored.getEmail());
    }

    @Test
    @DisplayName("SPEC endpoints/status: POST /students creates student and returns 201")
    void spec_postCreatesStudent() throws Exception {
        Student student = createStudent("Alice", 25, "alice@example.com");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.name", is("Alice")))
                .andExpect(jsonPath("$.age", is(25)))
                .andExpect(jsonPath("$.email", is("alice@example.com")));
    }

    @Test
    @DisplayName("SPEC endpoints/status: GET /students returns all students with 200")
    void spec_getAllStudents() throws Exception {
        saveStudent("Alice", 25, "alice@example.com");
        saveStudent("Bob", 30, "bob@example.com");

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @DisplayName("SPEC endpoints/status: GET /students/{id} returns student with 200")
    void spec_getStudentById() throws Exception {
        Student saved = saveStudent("Alice", 25, "alice@example.com");

        mockMvc.perform(get("/students/" + saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(saved.getId().intValue())))
                .andExpect(jsonPath("$.email", is("alice@example.com")));
    }

    @Test
    @DisplayName("SPEC endpoints/status: DELETE /students/{id} deletes student and returns 204")
    void spec_deleteStudent() throws Exception {
        Student saved = saveStudent("Alice", 25, "alice@example.com");

        mockMvc.perform(delete("/students/" + saved.getId()))
                .andExpect(status().isNoContent());

        org.junit.jupiter.api.Assertions.assertEquals(0, studentRepository.findAll().size());
    }
}
