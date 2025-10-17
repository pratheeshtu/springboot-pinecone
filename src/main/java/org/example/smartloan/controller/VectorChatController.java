package org.example.smartloan.controller;

import org.example.smartloan.service.VectorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/ai")
public class VectorChatController {
    @Autowired
    private VectorService vectorService;

   @PostMapping("/pinechat")
    public Map<String, String> chat(@RequestBody String userQuery) {
        String response = vectorService.searchSimilar(userQuery);
        Map<String, String> result = new HashMap<>();
        result.put("response", response);
        return result;
    }
    @PostMapping("/pinechat-store")
    public Map<String, String> pineStore(@RequestBody String userQuery) {
        vectorService.saveText(userQuery);
        Map<String, String> result = new HashMap<>();
        result.put("response", "Added to Pinecone Vector Store");
        return result;
    }

}
