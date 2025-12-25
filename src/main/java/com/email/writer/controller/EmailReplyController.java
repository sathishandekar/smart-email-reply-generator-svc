package com.email.writer.controller;

import com.email.writer.EmailWriterSbApplication;
import com.email.writer.dto.EmailRequest;
import com.email.writer.service.EmailWriterService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class EmailReplyController {

    private final EmailWriterService emailWriter;

    @PostMapping(value = "/send")
    public ResponseEntity<String> generateEmailReply(@RequestBody EmailRequest emailRequest){
        String response = emailWriter.generateEmailResponse(emailRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/home")
    public String home(){
        return "welcome to springboot";
    }

}
