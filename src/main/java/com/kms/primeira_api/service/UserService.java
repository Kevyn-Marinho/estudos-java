package com.kms.primeira_api.service;

import com.kms.primeira_api.domain.User;
import com.kms.primeira_api.dto.PagedData;
import com.kms.primeira_api.infrastructure.mapper.UserEntityMapper;
import com.kms.primeira_api.infrastructure.repositories.UserRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserEntityMapper userMapper;

    public UserService(UserRepository userRepository, UserEntityMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Transactional()
    public void addUser(User user) {
        var entity = userMapper.toEntity(user);
        userRepository.save(entity);
    }

    @Transactional
    public void deleteById(String id) {
        userRepository.deleteById(id);
    }

    public PagedData<User> getAllUsers(Pageable pagination){
        var entities = userRepository.findAll(pagination);

        return new PagedData<>(
        pagination.getPageNumber(),
        pagination.getPageSize(),
        entities.getTotalElements(),
        entities.map(userMapper::toDto).getContent()
        );
    }
}
