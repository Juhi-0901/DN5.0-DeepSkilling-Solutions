package com.deepskilling.springtest;

/*
 * =====================================================================
 * Exercise 3: MockMvc Controller Test
 * =====================================================================
 *
 * @WebMvcTest(UserController.class)
 * class UserControllerTest {
 *     @Autowired MockMvc mockMvc;
 *     @MockBean  UserService userService;
 *
 *     @Test
 *     void getUserReturnsOk() throws Exception {
 *         when(userService.getUserById(1L)).thenReturn(new User(1L, "Raktim"));
 *         mockMvc.perform(get("/users/1"))
 *                .andExpect(status().isOk())
 *                .andExpect(jsonPath("$.name").value("Raktim"));
 *     }
 * }
 *
 * =====================================================================
 * Exercise 4: Integration Test (@SpringBootTest)
 * =====================================================================
 *
 * @SpringBootTest
 * @AutoConfigureMockMvc
 * class UserIntegrationTest {
 *     @Autowired MockMvc mockMvc;
 *
 *     @Test
 *     void endToEndCreatesAndFetches() throws Exception {
 *         mockMvc.perform(post("/users")
 *                     .contentType(MediaType.APPLICATION_JSON)
 *                     .content("{\"name\":\"Raktim\"}"))
 *                .andExpect(status().isOk());
 *
 *         mockMvc.perform(get("/users/1"))
 *                .andExpect(status().isOk())
 *                .andExpect(jsonPath("$.name").value("Raktim"));
 *     }
 * }
 *
 * =====================================================================
 * Exercise 5: POST endpoint test
 * =====================================================================
 *
 * mockMvc.perform(post("/users")
 *     .contentType(MediaType.APPLICATION_JSON)
 *     .content("{\"id\":1,\"name\":\"New User\"}"))
 *     .andExpect(status().isOk())
 *     .andExpect(jsonPath("$.name").value("New User"));
 *
 * =====================================================================
 * Exercise 7: Custom repository query
 * =====================================================================
 *
 * @DataJpaTest
 * class UserRepositoryTest {
 *     @Autowired UserRepository repo;
 *     @Test
 *     void findByName() {
 *         repo.save(new User(null, "Raktim"));
 *         assertThat(repo.findByName("Raktim")).hasSize(1);
 *     }
 * }
 *
 * =====================================================================
 * Exercise 8: @ControllerAdvice test
 * =====================================================================
 *
 * mockMvc.perform(get("/users/999"))
 *     .andExpect(status().isNotFound())
 *     .andExpect(content().string("User not found"));
 *
 * =====================================================================
 * Exercise 9: @ParameterizedTest with multiple inputs
 * =====================================================================
 *
 * @ParameterizedTest
 * @CsvSource({"1,Raktim", "2,Juhi", "3,Nipun"})
 * void addAndFetch(long id, String name) {
 *     userService.saveUser(new User(id, name));
 *     assertEquals(name, userService.getUserById(id).getName());
 * }
 */
public class MockMvcAndIntegrationExamples {
    // placeholder - real code lives in Boot-project modules under Week 3.
}
