package org.academy.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.academy.enums.Role;

@AllArgsConstructor
@Data
public class Person {
    private Integer id;
    private String username;
    private String password;
    private String email;

    public Person(Integer id) {
        this.id = id;
    }

    private Role role = Role.USER;

    public Person(Integer id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

    public Person(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public Person(String email, String username, String password) {
        this.email = email;
        this.username = username;
        this.password = password;
    }
}
