package com.saleshistory.serviceDao;

import com.saleshistory.entity.Channel;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChannelServiceDao {

    public List<Channel> getAll();

    public Channel saveChannel(Channel channel);
    public Channel updateChannel(Channel channel);
    public void deleteChannel(Integer id);
    public Channel getById(Integer id);

	public Channel getChannelById(Integer id);
}
