package com.saleshistory.ui;
import com.saleshistory.entity.Channel;
import com.saleshistory.serviceDao.ChannelServiceDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

 

import java.util.List;


@Controller
public class ChannelsUI {

 

    @Autowired
    private ChannelServiceDao channelService;

 

    @GetMapping("/test")
    public String listChannels(Model model) {
        List<Channel> channels = channelService.getAll();
        model.addAttribute("channels", channels);
        return "list";
    }

 

    @GetMapping("/test/add")
    public String addChannelForm(Model model) {
        model.addAttribute("channel", new Channel());
        return "add";
    }

 

    @PostMapping("/test/save")
    public String saveChannel(@ModelAttribute("channel") Channel channel) {
        channelService.saveChannel(channel);
        return "redirect:/test";
    }

 

    @GetMapping("/test/edit/{id}")
    public String editChannelForm(@PathVariable("id") Integer id, Model model) {
      Channel channel = channelService.getChannelById(id);
     model.addAttribute("channel", channel);
        return "edit";
    }

 

    @PostMapping("/test/update")
    public String updateChannel(@ModelAttribute("channel") Channel channel) {
        channelService.updateChannel(channel);
        return "redirect:/test";
    }

 

    @GetMapping("/test/delete/{id}")
    public String deleteChannel(@PathVariable("id") Integer id) {
        channelService.deleteChannel(id);
        return "redirect:/test";
    }
}