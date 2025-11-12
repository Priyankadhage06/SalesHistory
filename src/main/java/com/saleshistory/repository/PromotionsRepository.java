package com.saleshistory.repository;

import com.saleshistory.entity.Channel;
import com.saleshistory.entity.Promotions;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromotionsRepository extends JpaRepository<Promotions,Integer> {
}
