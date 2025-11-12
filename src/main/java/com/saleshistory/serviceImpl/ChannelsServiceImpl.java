package com.saleshistory.serviceImpl;

import com.saleshistory.entity.Channel;
import com.saleshistory.repository.ChannelRepository;
import com.saleshistory.serviceDao.ChannelServiceDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChannelsServiceImpl implements ChannelServiceDao {

    @Autowired
    private ChannelRepository channelRepository;

    public ChannelsServiceImpl(ChannelRepository channelRepository) {
        this.channelRepository = channelRepository;
    }

    @Override
    public List<Channel> getAll() {
        return channelRepository.findAll();
    }

    @Override
    public Channel saveChannel(Channel channel) {
        return channelRepository.save(channel);
    }

    @Override
    public Channel updateChannel(Channel channel) {
        return channelRepository.save(channel);
    }

    @Override
    public void deleteChannel(Integer id) {
        channelRepository.deleteById(id);
    }

    @Override
    public Channel getById(Integer id) {
        return channelRepository.findByChannelId(id);
    }

	@Override
	public Channel getChannelById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}
}
