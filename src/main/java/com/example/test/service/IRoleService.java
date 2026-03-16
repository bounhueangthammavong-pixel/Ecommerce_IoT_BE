package com.example.test.service;

import com.example.test.model.Role;

import java.util.List;

public interface IRoleService {

    public List<Role> getAll();

    public Role getByName(String name);
}
