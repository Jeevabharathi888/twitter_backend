package com.practice.practice.Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseDto {
    private String userName;
    private String sentMessage;
    private long timeAgoSeconds;


}
