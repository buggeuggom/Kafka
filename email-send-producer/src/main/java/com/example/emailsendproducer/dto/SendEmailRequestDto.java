package com.example.emailsendproducer.dto;


import lombok.Getter;

@Getter
public class SendEmailRequestDto {
    private String from;         // 발신자 이메일
    private String to;           // 수신자 이메일
    private String subject;      // 이메일 제목
    private String body;         // 이메일 본문
}
