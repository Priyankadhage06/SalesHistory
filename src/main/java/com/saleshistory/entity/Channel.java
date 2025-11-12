package com.saleshistory.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Entity
@Table(name="channels")
public class Channel{
    @Id
    @NotNull
    @Column(name="channel_id")
    private int channelId;

    @NotNull
    @Column(name="channel_desc", length = 20)
    private String channelDescription;

    @NotNull
    @Column(name="channel_class", length = 20)
    private String channelClass;

    @NotNull
    @Column(name="channel_class_id")
    private int classId;

    @NotNull
    @Column(name="channel_total", length = 13)
    private String channelTotal;

    @NotNull
    @Column(name="channel_total_id")
    private int channelTotalId;


    @JsonIgnore
    @OneToMany(mappedBy = "channel",fetch = FetchType.EAGER)
    private List<Cost> costs;

    @JsonIgnore
    @OneToMany(mappedBy = "channel",fetch = FetchType.EAGER)
    private List<Sale> sales;


    public Channel(int channelId, String channelDescription, String channelClass, int classId, String channelTotal,
                   int channelTotalId, List<Cost> costs, List<Sale> sales) {
        super();
        this.channelId = channelId;
        this.channelDescription = channelDescription;
        this.channelClass = channelClass;
        this.classId = classId;
        this.channelTotal = channelTotal;
        this.channelTotalId = channelTotalId;
        this.costs = costs;
        this.sales = sales;
    }


    public Channel() {
        super();
    }


    public int getChannelId() {
        return channelId;
    }

    public void setChannelId(int channelId) {
        this.channelId = channelId;
    }


    public String getChannelDescription() {
        return channelDescription;
    }


    public void setChannelDescription(String channelDescription) {
        this.channelDescription = channelDescription;
    }


    public String getChannelClass() {
        return channelClass;
    }


    public void setChannelClass(String channelClass) {
        this.channelClass = channelClass;
    }


    public int getClassId() {
        return classId;
    }


    public void setClassId(int classId) {
        this.classId = classId;
    }


    public String getChannelTotal() {
        return channelTotal;
    }


    public void setChannelTotal(String channelTotal) {
        this.channelTotal = channelTotal;
    }


    public int getChannelTotalId() {
        return channelTotalId;
    }


    public void setChannelTotalId(int channelTotalId) {
        this.channelTotalId = channelTotalId;
    }


    public List<Cost> getCosts() {
        return costs;
    }


    public void setCosts(List<Cost> costs) {
        this.costs = costs;
    }


    public List<Sale> getSales() {
        return sales;
    }


    public void setSales(List<Sale> sales) {
        this.sales = sales;
    }

    @Override
    public String toString() {
        return "Channel [channelId=" + channelId + ", channelDescription=" + channelDescription + ", channelClass="
                + channelClass + ", classId=" + classId + ", channelTotal=" + channelTotal + ", channelTotalId="
                + channelTotalId + ", costs=" + costs + ", sales=" + sales + "]";
    }





}
