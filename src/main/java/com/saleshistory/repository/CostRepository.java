package com.saleshistory.repository;

import com.saleshistory.entity.Channel;
import com.saleshistory.entity.Cost;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CostRepository extends JpaRepository<Cost,Integer> {
}
