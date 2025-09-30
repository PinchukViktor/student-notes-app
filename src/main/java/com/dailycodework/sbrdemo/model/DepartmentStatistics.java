package com.dailycodework.sbrdemo.model;

public class DepartmentStatistics {
    private long totalCount;
    private long regularCount;
    private long honorsCount;

    public DepartmentStatistics(long totalCount, long regularCount, long honorsCount) {
        this.totalCount = totalCount;
        this.regularCount = regularCount;
        this.honorsCount = honorsCount;
    }


    public long getTotalCount() {
        return totalCount;
    }

    public long getRegularCount() {
        return regularCount;
    }

    public long getHonorsCount() {
        return honorsCount;
    }
}


