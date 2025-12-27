package soumitra.learning.mcp.mcp_clients.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.Arrays;

@RestController
public class MCPControllerClient {

    public static Logger logger= LoggerFactory.getLogger(MCPControllerClient.class);

    ChatClient chatClient;

//    intitalizing ChatClient using Builder pattern
    public MCPControllerClient(ChatClient.Builder chatClient, ToolCallbackProvider toolList) {

        Arrays.stream(toolList.getToolCallbacks()).forEach(toolCallback -> {
            logger.info("Registering tool callback: " + toolCallback.getToolDefinition());

        });
        this.chatClient = chatClient.build();
    }

    @GetMapping("call-mcp-server")
    public ResponseEntity callMCPServer(){
        logger.info("Inside callMCPServer method of MCPControllerClient");
        RestClient restClient = RestClient.builder()
                .baseUrl("http://localhost:8080") // MCP server URL
                .build();

String response= String.valueOf(restClient.get().uri("/current-list"));
        logger.info("Response from MCP server: " + response);
        return new ResponseEntity<>(response, org.springframework.http.HttpStatus.OK);
    }
}

