package com.ah.hexago.domain.models;

import lombok.*;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    private int id;

    @NonNull
    private String name;

    private String contactEmail;
}
