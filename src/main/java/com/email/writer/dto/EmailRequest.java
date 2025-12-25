package com.email.writer.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Data
public class EmailRequest {
    private String emailContent;
    private String tone;
}
