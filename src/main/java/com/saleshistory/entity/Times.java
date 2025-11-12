package com.saleshistory.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.sql.Date;
import java.util.List;

@Entity
@Table(name="times")
public class Times {

    @Id
    @Column(name="time_id")
    @Temporal(TemporalType.DATE)
    private Date timeId;

    @NotNull
    @Column(name="day_name", length = 9)
    private String dayName;

    @NotNull
    @Column(name="day_INT_in_week")
    private int dayInWeek;

    @NotNull
    @Column(name="day_INT_in_month")
    private int dayInMonth;

    @NotNull
    @Column(name="calendar_week_INT")
    private int calendarWeek;

    @NotNull
    @Column(name="fiscal_week_INT")
    private int fiscalWeek;

    @NotNull
    @Column(name="week_ending_day")
    private Date weekEndingDay;

    @NotNull
    @Column(name="week_ending_day_id")
    private int weekEndingDayId;

    @NotNull
    @Column(name="calendar_month_INT")
    private int calendarMonth;

    @NotNull
    @Column(name="fiscal_month_INT")
    private int fiscalMonth;

    @NotNull
    @Column(name="calendar_month_desc", length = 8)
    private String calendarMonthDescription;

    @NotNull
    @Column(name="calendar_month_id")
    private int calendarMonthId;

    @NotNull
    @Column(name="fiscal_month_desc", length = 8)
    private String fiscalMonthDescription;

    @NotNull
    @Column(name="fiscal_month_id")
    private int fiscalMonthId;

    @NotNull
    @Column(name="days_in_cal_month")
    private int daysIncalendarMonth;

    @NotNull
    @Column(name="days_in_fis_month")
    private int daysInFiscalMonth;

    @NotNull
    @Column(name="end_of_cal_month")
    private Date endOfcalendarMonth;

    @NotNull
    @Column(name="end_of_fis_month")
    private Date endOfFiscalMonth;

    @NotNull
    @Column(name="calendar_month_name", length = 9)
    private String calendarMonthName;

    @NotNull
    @Column(name="fiscal_month_name", length = 9)
    private String fiscalMonthName;

    @NotNull
    @Column(name="calendar_quarter_desc",length = 7)
    private Character calendarQuarterDescription;

    @NotNull
    @Column(name="calendar_quarter_id")
    private int calendarQuarterId;

    @NotNull
    @Column(name="fiscal_quarter_desc", length = 7)
    private Character fiscalQuarterDescription;

    @NotNull
    @Column(name="fiscal_quarter_id")
    private int fiscalQuarterId;

    @NotNull
    @Column(name="days_in_cal_quarter")
    private int daysIncalendarQuarter;

    @NotNull
    @Column(name="days_in_fis_quarter")
    private int daysInFiscalQuarter;

    @NotNull
    @Column(name="end_of_cal_quarter")
    private Date endOfcalendarQuarter;

    @NotNull
    @Column(name="end_of_fis_quarter")
    private Date endOfFiscalQuarter;

    @NotNull
    @Column(name="calendar_quarter_INT")
    private int calendarQuarter;

    @NotNull
    @Column(name="fiscal_quarter_INT")
    private int fiscalQuarter;

    @NotNull
    @Column(name="calendar_year")
    private int calendarYear;

    @NotNull
    @Column(name="calendar_year_id")
    private int calendarYearId;

    @NotNull
    @Column(name="fiscal_year")
    private int fiscalYear;

    @NotNull
    @Column(name="fiscal_year_id")
    private int fiscalYearId;

    @NotNull
    @Column(name="days_in_cal_year")
    private int daysInCalendarYear;

    @NotNull
    @Column(name="days_in_fis_year")
    private int daysInFiscalYear;

    @NotNull
    @Column(name="end_of_cal_year")
    private Date endOfCalendarYear;

    @NotNull
    @Column(name="end_of_fis_year")
    private Date endOfFiscalYear;

    @OneToMany(mappedBy = "time",fetch = FetchType.EAGER)
    @JsonBackReference
    private List<Cost> costs;

    @OneToMany(mappedBy = "times",fetch = FetchType.EAGER)
    @JsonBackReference
    private List<Sale> sales;

    public Times() {
    }

    public Times(Date timeId, String dayName, int dayInWeek, int dayInMonth, int calendarWeek, int fiscalWeek, Date weekEndingDay, int weekEndingDayId, int calendarMonth, int fiscalMonth, String calendarMonthDescription, int calendarMonthId, String fiscalMonthDescription, int fiscalMonthId, int daysIncalendarMonth, int daysInFiscalMonth, Date endOfcalendarMonth, Date endOfFiscalMonth, String calendarMonthName, String fiscalMonthName, Character calendarQuarterDescription, int calendarQuarterId, Character fiscalQuarterDescription, int fiscalQuarterId, int daysIncalendarQuarter, int daysInFiscalQuarter, Date endOfcalendarQuarter, Date endOfFiscalQuarter, int calendarQuarter, int fiscalQuarter, int calendarYear, int calendarYearId, int fiscalYear, int fiscalYearId, int daysInCalendarYear, int daysInFiscalYear, Date endOfCalendarYear, Date endOfFiscalYear, List<Cost> costs, List<Sale> sales) {
        this.timeId = timeId;
        this.dayName = dayName;
        this.dayInWeek = dayInWeek;
        this.dayInMonth = dayInMonth;
        this.calendarWeek = calendarWeek;
        this.fiscalWeek = fiscalWeek;
        this.weekEndingDay = weekEndingDay;
        this.weekEndingDayId = weekEndingDayId;
        this.calendarMonth = calendarMonth;
        this.fiscalMonth = fiscalMonth;
        this.calendarMonthDescription = calendarMonthDescription;
        this.calendarMonthId = calendarMonthId;
        this.fiscalMonthDescription = fiscalMonthDescription;
        this.fiscalMonthId = fiscalMonthId;
        this.daysIncalendarMonth = daysIncalendarMonth;
        this.daysInFiscalMonth = daysInFiscalMonth;
        this.endOfcalendarMonth = endOfcalendarMonth;
        this.endOfFiscalMonth = endOfFiscalMonth;
        this.calendarMonthName = calendarMonthName;
        this.fiscalMonthName = fiscalMonthName;
        this.calendarQuarterDescription = calendarQuarterDescription;
        this.calendarQuarterId = calendarQuarterId;
        this.fiscalQuarterDescription = fiscalQuarterDescription;
        this.fiscalQuarterId = fiscalQuarterId;
        this.daysIncalendarQuarter = daysIncalendarQuarter;
        this.daysInFiscalQuarter = daysInFiscalQuarter;
        this.endOfcalendarQuarter = endOfcalendarQuarter;
        this.endOfFiscalQuarter = endOfFiscalQuarter;
        this.calendarQuarter = calendarQuarter;
        this.fiscalQuarter = fiscalQuarter;
        this.calendarYear = calendarYear;
        this.calendarYearId = calendarYearId;
        this.fiscalYear = fiscalYear;
        this.fiscalYearId = fiscalYearId;
        this.daysInCalendarYear = daysInCalendarYear;
        this.daysInFiscalYear = daysInFiscalYear;
        this.endOfCalendarYear = endOfCalendarYear;
        this.endOfFiscalYear = endOfFiscalYear;
        this.costs = costs;
        this.sales = sales;
    }

    public Date getTimeId() {
        return timeId;
    }

    public void setTimeId(Date timeId) {
        this.timeId = timeId;
    }

    public String getDayName() {
        return dayName;
    }

    public void setDayName(String dayName) {
        this.dayName = dayName;
    }

    public int getDayInWeek() {
        return dayInWeek;
    }

    public void setDayInWeek(int dayInWeek) {
        this.dayInWeek = dayInWeek;
    }

    public int getDayInMonth() {
        return dayInMonth;
    }

    public void setDayInMonth(int dayInMonth) {
        this.dayInMonth = dayInMonth;
    }

    public int getCalendarWeek() {
        return calendarWeek;
    }

    public void setCalendarWeek(int calendarWeek) {
        this.calendarWeek = calendarWeek;
    }

    public int getFiscalWeek() {
        return fiscalWeek;
    }

    public void setFiscalWeek(int fiscalWeek) {
        this.fiscalWeek = fiscalWeek;
    }

    public Date getWeekEndingDay() {
        return weekEndingDay;
    }

    public void setWeekEndingDay(Date weekEndingDay) {
        this.weekEndingDay = weekEndingDay;
    }

    public int getWeekEndingDayId() {
        return weekEndingDayId;
    }

    public void setWeekEndingDayId(int weekEndingDayId) {
        this.weekEndingDayId = weekEndingDayId;
    }

    public int getCalendarMonth() {
        return calendarMonth;
    }

    public void setCalendarMonth(int calendarMonth) {
        this.calendarMonth = calendarMonth;
    }

    public int getFiscalMonth() {
        return fiscalMonth;
    }

    public void setFiscalMonth(int fiscalMonth) {
        this.fiscalMonth = fiscalMonth;
    }

    public String getCalendarMonthDescription() {
        return calendarMonthDescription;
    }

    public void setCalendarMonthDescription(String calendarMonthDescription) {
        this.calendarMonthDescription = calendarMonthDescription;
    }

    public int getCalendarMonthId() {
        return calendarMonthId;
    }

    public void setCalendarMonthId(int calendarMonthId) {
        this.calendarMonthId = calendarMonthId;
    }

    public String getFiscalMonthDescription() {
        return fiscalMonthDescription;
    }

    public void setFiscalMonthDescription(String fiscalMonthDescription) {
        this.fiscalMonthDescription = fiscalMonthDescription;
    }

    public int getFiscalMonthId() {
        return fiscalMonthId;
    }

    public void setFiscalMonthId(int fiscalMonthId) {
        this.fiscalMonthId = fiscalMonthId;
    }

    public int getDaysIncalendarMonth() {
        return daysIncalendarMonth;
    }

    public void setDaysIncalendarMonth(int daysIncalendarMonth) {
        this.daysIncalendarMonth = daysIncalendarMonth;
    }

    public int getDaysInFiscalMonth() {
        return daysInFiscalMonth;
    }

    public void setDaysInFiscalMonth(int daysInFiscalMonth) {
        this.daysInFiscalMonth = daysInFiscalMonth;
    }

    public Date getEndOfcalendarMonth() {
        return endOfcalendarMonth;
    }

    public void setEndOfcalendarMonth(Date endOfcalendarMonth) {
        this.endOfcalendarMonth = endOfcalendarMonth;
    }

    public Date getEndOfFiscalMonth() {
        return endOfFiscalMonth;
    }

    public void setEndOfFiscalMonth(Date endOfFiscalMonth) {
        this.endOfFiscalMonth = endOfFiscalMonth;
    }

    public String getCalendarMonthName() {
        return calendarMonthName;
    }

    public void setCalendarMonthName(String calendarMonthName) {
        this.calendarMonthName = calendarMonthName;
    }

    public String getFiscalMonthName() {
        return fiscalMonthName;
    }

    public void setFiscalMonthName(String fiscalMonthName) {
        this.fiscalMonthName = fiscalMonthName;
    }

    public Character getCalendarQuarterDescription() {
        return calendarQuarterDescription;
    }

    public void setCalendarQuarterDescription(Character calendarQuarterDescription) {
        this.calendarQuarterDescription = calendarQuarterDescription;
    }

    public int getCalendarQuarterId() {
        return calendarQuarterId;
    }

    public void setCalendarQuarterId(int calendarQuarterId) {
        this.calendarQuarterId = calendarQuarterId;
    }

    public Character getFiscalQuarterDescription() {
        return fiscalQuarterDescription;
    }

    public void setFiscalQuarterDescription(Character fiscalQuarterDescription) {
        this.fiscalQuarterDescription = fiscalQuarterDescription;
    }

    public int getFiscalQuarterId() {
        return fiscalQuarterId;
    }

    public void setFiscalQuarterId(int fiscalQuarterId) {
        this.fiscalQuarterId = fiscalQuarterId;
    }

    public int getDaysIncalendarQuarter() {
        return daysIncalendarQuarter;
    }

    public void setDaysIncalendarQuarter(int daysIncalendarQuarter) {
        this.daysIncalendarQuarter = daysIncalendarQuarter;
    }

    public int getDaysInFiscalQuarter() {
        return daysInFiscalQuarter;
    }

    public void setDaysInFiscalQuarter(int daysInFiscalQuarter) {
        this.daysInFiscalQuarter = daysInFiscalQuarter;
    }

    public Date getEndOfcalendarQuarter() {
        return endOfcalendarQuarter;
    }

    public void setEndOfcalendarQuarter(Date endOfcalendarQuarter) {
        this.endOfcalendarQuarter = endOfcalendarQuarter;
    }

    public Date getEndOfFiscalQuarter() {
        return endOfFiscalQuarter;
    }

    public void setEndOfFiscalQuarter(Date endOfFiscalQuarter) {
        this.endOfFiscalQuarter = endOfFiscalQuarter;
    }

    public int getCalendarQuarter() {
        return calendarQuarter;
    }

    public void setCalendarQuarter(int calendarQuarter) {
        this.calendarQuarter = calendarQuarter;
    }

    public int getFiscalQuarter() {
        return fiscalQuarter;
    }

    public void setFiscalQuarter(int fiscalQuarter) {
        this.fiscalQuarter = fiscalQuarter;
    }

    public int getCalendarYear() {
        return calendarYear;
    }

    public void setCalendarYear(int calendarYear) {
        this.calendarYear = calendarYear;
    }

    public int getCalendarYearId() {
        return calendarYearId;
    }

    public void setCalendarYearId(int calendarYearId) {
        this.calendarYearId = calendarYearId;
    }

    public int getFiscalYear() {
        return fiscalYear;
    }

    public void setFiscalYear(int fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

    public int getFiscalYearId() {
        return fiscalYearId;
    }

    public void setFiscalYearId(int fiscalYearId) {
        this.fiscalYearId = fiscalYearId;
    }

    public int getDaysInCalendarYear() {
        return daysInCalendarYear;
    }

    public void setDaysInCalendarYear(int daysInCalendarYear) {
        this.daysInCalendarYear = daysInCalendarYear;
    }

    public int getDaysInFiscalYear() {
        return daysInFiscalYear;
    }

    public void setDaysInFiscalYear(int daysInFiscalYear) {
        this.daysInFiscalYear = daysInFiscalYear;
    }

    public Date getEndOfCalendarYear() {
        return endOfCalendarYear;
    }

    public void setEndOfCalendarYear(Date endOfCalendarYear) {
        this.endOfCalendarYear = endOfCalendarYear;
    }

    public Date getEndOfFiscalYear() {
        return endOfFiscalYear;
    }

    public void setEndOfFiscalYear(Date endOfFiscalYear) {
        this.endOfFiscalYear = endOfFiscalYear;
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
        return "Times{" +
                "timeId=" + timeId +
                ", dayName='" + dayName + '\'' +
                ", dayInWeek=" + dayInWeek +
                ", dayInMonth=" + dayInMonth +
                ", calendarWeek=" + calendarWeek +
                ", fiscalWeek=" + fiscalWeek +
                ", weekEndingDay=" + weekEndingDay +
                ", weekEndingDayId=" + weekEndingDayId +
                ", calendarMonth=" + calendarMonth +
                ", fiscalMonth=" + fiscalMonth +
                ", calendarMonthDescription='" + calendarMonthDescription + '\'' +
                ", calendarMonthId=" + calendarMonthId +
                ", fiscalMonthDescription='" + fiscalMonthDescription + '\'' +
                ", fiscalMonthId=" + fiscalMonthId +
                ", daysIncalendarMonth=" + daysIncalendarMonth +
                ", daysInFiscalMonth=" + daysInFiscalMonth +
                ", endOfcalendarMonth=" + endOfcalendarMonth +
                ", endOfFiscalMonth=" + endOfFiscalMonth +
                ", calendarMonthName='" + calendarMonthName + '\'' +
                ", fiscalMonthName='" + fiscalMonthName + '\'' +
                ", calendarQuarterDescription='" + calendarQuarterDescription + '\'' +
                ", calendarQuarterId=" + calendarQuarterId +
                ", fiscalQuarterDescription='" + fiscalQuarterDescription + '\'' +
                ", fiscalQuarterId=" + fiscalQuarterId +
                ", daysIncalendarQuarter=" + daysIncalendarQuarter +
                ", daysInFiscalQuarter=" + daysInFiscalQuarter +
                ", endOfcalendarQuarter=" + endOfcalendarQuarter +
                ", endOfFiscalQuarter=" + endOfFiscalQuarter +
                ", calendarQuarter=" + calendarQuarter +
                ", fiscalQuarter=" + fiscalQuarter +
                ", calendarYear=" + calendarYear +
                ", calendarYearId=" + calendarYearId +
                ", fiscalYear=" + fiscalYear +
                ", fiscalYearId=" + fiscalYearId +
                ", daysInCalendarYear=" + daysInCalendarYear +
                ", daysInFiscalYear=" + daysInFiscalYear +
                ", endOfCalendarYear=" + endOfCalendarYear +
                ", endOfFiscalYear=" + endOfFiscalYear +
                ", costs=" + costs +
                ", sales=" + sales +
                '}';
    }
}
