package com.challenge.client.infraestructure.output.adapter.repository.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Person {

    @NonNull
    String firstName;

    @NonNull
    String lastName;

    @NonNull
    String identification;

    @NonNull
    String gender;

    @NonNull
    String phone;

    @NonNull
    String address;
}
