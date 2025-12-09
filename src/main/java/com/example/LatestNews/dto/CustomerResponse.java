package com.example.LatestNews.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

import javax.xml.crypto.Data;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CustomerResponse {
    String name;
    String email;
    Data creteat;
}
