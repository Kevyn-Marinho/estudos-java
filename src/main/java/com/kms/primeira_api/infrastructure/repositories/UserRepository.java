package com.kms.primeira_api.infrastructure.repositories;

import com.kms.primeira_api.infrastructure.entities.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public interface UserRepository extends MongoRepository<UserEntity, String> {
}
