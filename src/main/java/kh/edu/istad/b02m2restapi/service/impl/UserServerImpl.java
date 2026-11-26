package kh.edu.istad.b02m2restapi.service.impl;


import kh.edu.istad.b02m2restapi.Repository.UserRepository;
import kh.edu.istad.b02m2restapi.dto.UserResponse;
import kh.edu.istad.b02m2restapi.map.UserMapper;
import kh.edu.istad.b02m2restapi.model.User;
import kh.edu.istad.b02m2restapi.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServerImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        return userRepository.findAll(pageable)
                .map(userMapper::mapUserToResponse);
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToResponse)
                .toList();
    }

    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapUserToResponse)
                .orElse(null);
    }
}
