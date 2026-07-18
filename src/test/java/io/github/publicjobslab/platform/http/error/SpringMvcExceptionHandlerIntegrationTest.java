package io.github.publicjobslab.platform.http.error;

import io.github.publicjobslab.platform.http.response.ApiErrorMessages;
import io.github.publicjobslab.platform.http.response.ApiErrorResponse;
import io.github.publicjobslab.platform.http.response.ApiResponseStatus;
import io.github.publicjobslab.platform.http.support.TestApplication;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest(classes = TestApplication.class)
@AutoConfigureMockMvc
class SpringMvcExceptionHandlerIntegrationTest {

    private static final String UNKNOWN_ROUTE = "/unknown";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void should_return_api_error_response_when_resource_is_not_found() throws Exception {
        ApiErrorResponse expectedResponse = new ApiErrorResponse(
            ApiResponseStatus.ERROR,
            ApiErrorMessages.RESOURCE_NOT_FOUND
        );

        MvcResult result = mockMvc.perform(get(UNKNOWN_ROUTE))
            .andExpect(status().isNotFound())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andReturn();

        ApiErrorResponse actualResponse = objectMapper.readValue(
            result.getResponse().getContentAsString(),
            ApiErrorResponse.class
        );

        assertEquals(expectedResponse, actualResponse);
    }
}