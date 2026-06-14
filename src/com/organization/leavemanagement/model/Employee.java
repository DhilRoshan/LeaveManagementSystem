package com.organization.leavemanagement.model;

public class Employee {

    private String employeeId;
    private String name;
    private int leaveBalance;
    private int totalLeavesUsed;

    public Employee(String employeeId, String name, int leaveBalance) {
        this.employeeId = employeeId;
        this.name = name;
        this.leaveBalance = leaveBalance;
        this.totalLeavesUsed = 0;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public int getLeaveBalance() {
        return leaveBalance;
    }

    public void setLeaveBalance(int leaveBalance) {
        this.leaveBalance = leaveBalance;
    }

    public int getTotalLeavesUsed() {
        return totalLeavesUsed;
    }

    public void setTotalLeavesUsed(int totalLeavesUsed) {
        this.totalLeavesUsed = totalLeavesUsed;
    }
}