package com.challenge.client.infraestructure.output.adapter.repository.entity;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table("customer")
public class CustomerEntity extends Person {

    @Id
    UUID id;

    @NonNull
    String password;

    @Builder.Default
    boolean status = true;
}
