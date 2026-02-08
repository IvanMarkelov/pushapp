package org.pushapp.model.dto.skill;

import java.io.Serializable;

public class UserDto implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String name;

    public UserDto(String name) {
        this.name = name;
    }
}
