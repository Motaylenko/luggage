package com.luggage;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface LuggageStorageRepository extends MongoRepository<LuggageStorage, String> {
}
