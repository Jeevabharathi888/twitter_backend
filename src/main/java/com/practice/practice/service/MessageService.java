package com.practice.practice.service;

import com.practice.practice.Dto.ResponseDto;
import com.practice.practice.model.Twitter;
import com.practice.practice.repository.MessegeRepo;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {

    private final MessegeRepo repo;

    public MessageService(MessegeRepo repo) {
        this.repo = repo;
    }

    public void save(String userName, String message) {
        Twitter entity = new Twitter();
        entity.setUserName(userName);
        entity.setSentMessage(message);
        entity.setSentAt(LocalDateTime.now());
        repo.save(entity);
    }

    public List<ResponseDto> getMessages() {
        LocalDateTime now = LocalDateTime.now();

        return repo.findAllByOrderBySentAtAsc()
                .stream()
                .map(m -> new ResponseDto(
                        m.getUserName(),
                        m.getSentMessage(),
                        Duration.between(m.getSentAt(), now).getSeconds()
                ))
                .toList();
    }
}
