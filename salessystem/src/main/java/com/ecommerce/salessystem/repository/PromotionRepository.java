package com.ecommerce.salessystem.repository;

import com.ecommerce.salessystem.model.Promotion;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PromotionRepository extends MongoRepository<Promotion, String> {

    List<Promotion> findByTargetUserIdsContains(String userId);

    List<Promotion> findByType(String mostBoughtType);
}