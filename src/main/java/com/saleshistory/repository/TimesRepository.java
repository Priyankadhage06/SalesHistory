package com.saleshistory.repository;

import com.saleshistory.entity.Channel;
import com.saleshistory.entity.Times;
import org.springframework.data.jpa.repository.JpaRepository;

import java.sql.Time;

public interface TimesRepository extends JpaRepository<Times,Integer> {
}
