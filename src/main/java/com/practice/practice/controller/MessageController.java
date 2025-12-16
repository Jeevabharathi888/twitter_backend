package com.practice.practice.controller;

import com.practice.practice.Dto.RequestDto;
import com.practice.practice.Dto.ResponseDto;
import com.practice.practice.service.MessageService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(
        origins = "*",
        allowedHeaders = "*",
        methods = {RequestMethod.GET, RequestMethod.POST}
)
public class MessageController {

    private final MessageService service;

    public MessageController(MessageService service) {
        this.service = service;
    }

    @GetMapping("/messages")
    public List<ResponseDto> messages() {
        return service.getMessages();
    }

    @PostMapping("/send")
    public void send(@RequestBody RequestDto dto) {
        service.save(dto.getUserName(), dto.getSentMessage());
    }
}
