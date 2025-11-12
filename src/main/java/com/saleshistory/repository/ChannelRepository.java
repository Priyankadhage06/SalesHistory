package com.saleshistory.repository;

import com.saleshistory.entity.Channel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChannelRepository extends JpaRepository<Channel,Integer> {

    @Override
    void deleteById(Integer integer);

    Channel findByChannelId(Integer id);


}
