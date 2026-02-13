package org.pushapp.user;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import jakarta.annotation.Resource;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.pushapp.model.dto.UserDto;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.lang.reflect.Type;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class UserControllerTest {

    @Resource
    private WebApplicationContext context;
    private MockMvc mock;
    private ObjectMapper jsonMapper = new ObjectMapper();
    private Gson gson = new Gson();

    @BeforeEach
    public void setUp() {
        mock = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    public void testAll() throws Exception {
        testCreate();
        testUpdate();
        testDelete();
    }

    @SneakyThrows
    private void testCreate() {
        UserDto userDto = new UserDto("Mike");
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/mock/user/create");
        requestBuilder.contentType(MediaType.APPLICATION_JSON);
        String json = jsonMapper.writeValueAsString(userDto);
        requestBuilder.content(json.getBytes());
        mock.perform(requestBuilder).andExpect(MockMvcResultMatchers.status().isOk());
    }

    @SneakyThrows
    private void testUpdate() {

        MockHttpServletRequestBuilder requestBuilder2 =
                MockMvcRequestBuilders.get("/mock/user/findAll");
        MvcResult result = this.mock.perform(requestBuilder2).andReturn();
        String response2 = result.getResponse().getContentAsString();
        Type listType = new TypeToken<List<UserDto>>() {}.getType();
        List<UserDto> productDtoList = gson.fromJson(response2, listType);
        UserDto productDto2 = productDtoList.get(0);
        productDto2.setName("Piotr");
        Long productDto2Id = productDto2.getId();
        String json2 = gson.toJson(productDto2);
        MockHttpServletRequestBuilder requestBuilder3 =
                MockMvcRequestBuilders.post("/mock/user/edit");
        requestBuilder3.contentType(MediaType.APPLICATION_JSON);
        requestBuilder3.content(json2.getBytes());
        this.mock.perform(requestBuilder3).andExpect(MockMvcResultMatchers.status().isOk());

        MockHttpServletRequestBuilder requestBuilder4 =
                MockMvcRequestBuilders.get("/mock/user/findById/" + productDto2Id);
        MvcResult result2 = this.mock.perform(requestBuilder4).andReturn();
        String response3 = result2.getResponse().getContentAsString();
        UserDto userDto = gson.fromJson(response3, UserDto.class);
        assertEquals("Piotr", userDto.getName());
    }

    public void testDelete() throws Exception {

        MockHttpServletRequestBuilder requestBuilder2 = MockMvcRequestBuilders.get("/mock/user/findAll");
        MvcResult result = this.mock.perform(requestBuilder2).andReturn();
        String response2 = result.getResponse().getContentAsString();
        Type listType = new TypeToken<List<UserDto>>() {}.getType();
        List<UserDto> productDtoList = gson.fromJson(response2, listType);
        UserDto productDto2 = productDtoList.get(0);
        MockHttpServletRequestBuilder requestBuilder3 = MockMvcRequestBuilders.post("/mock/user/remove/"+productDto2.getId());
        requestBuilder3.contentType(MediaType.APPLICATION_JSON);
        this.mock.perform(requestBuilder3).andExpect(MockMvcResultMatchers.status().is(200));
    }
}
