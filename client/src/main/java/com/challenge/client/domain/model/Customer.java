package com.challenge.client.domain.model;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Customer {

    UUID id;

    @NonNull
    String firstName;

    @NonNull
    String lastName;

    @NonNull
    String identification;

    @NonNull
    Gender gender;

    @NonNull
    String phone;

    @NonNull
    String address;

    @NonNull
    String password;

    @Builder.Default
    boolean status = true;
}
