package com.example.model;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ErrorResponse
{
    private int status;
    private String message;
    private LocalDateTime timestamp;

    public ErrorResponse(int status, String message)
    {
        this.status=status;
        this.message=message;
        this.timestamp=LocalDateTime.now();
    }


}

