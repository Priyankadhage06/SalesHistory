package com.saleshistory.controller;

import com.saleshistory.entity.Channel;
import com.saleshistory.serviceImpl.ChannelsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/channels")
public class ChannelController {

    @Autowired
    private ChannelsServiceImpl channelsService;

    @GetMapping
    public List<Channel> getAllChannels(){
        return channelsService.getAll();
    }

    @PostMapping
    public String addChannel(@RequestBody Channel channel){
        channelsService.saveChannel(channel);
        return "Channel Added !!";
    }

    @PutMapping
    public String updateChannel(@RequestBody Channel channel){
        channelsService.updateChannel(channel);
        return "Channel Updated !!";
    }


@DeleteMapping("/{id}")
public ResponseEntity<String> deleteChannel(@PathVariable(value = "id") Integer id) {
    Channel c = channelsService.getById(id);
    if (c == null) {
        return new ResponseEntity<>("Channel not found with id : " + id, HttpStatus.NOT_FOUND);
    } else {
        channelsService.deleteChannel(id);
        return new ResponseEntity<>("Channel Deleted !!", HttpStatus.OK);
    }
}
}
