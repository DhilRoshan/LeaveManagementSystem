package com.organization.leavemanagement.service;

import com.organization.leavemanagement.exception.EmployeeNotFoundException;
import com.organization.leavemanagement.exception.InsufficientLeaveBalanceException;
import com.organization.leavemanagement.exception.InvalidLeaveRequestException;
import com.organization.leavemanagement.model.Employee;
import com.organization.leavemanagement.model.LeaveRequest;
import com.organization.leavemanagement.model.LeaveType;
import com.organization.leavemanagement.repository.EmployeeRepository;
import com.organization.leavemanagement.util.ValidationUtil;

public class LeaveService {

    private EmployeeRepository repository;

    public LeaveService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public void applyLeave(LeaveRequest request)
            throws InvalidLeaveRequestException,
            EmployeeNotFoundException,
            InsufficientLeaveBalanceException {

        Employee employee = repository.findEmployee(request.getEmployeeId());

        if (employee == null) {
            throw new EmployeeNotFoundException("Employee not found");
        }

        if (!ValidationUtil.isValidString(request.getReason())) {
            throw new InvalidLeaveRequestException("Reason cannot be blank");
        }

        if (!ValidationUtil.isValidDays(request.getNumberOfDays())) {
            throw new InvalidLeaveRequestException(
                    "Leave days must be greater than zero");
        }

        if (request.getNumberOfDays() > employee.getLeaveBalance()) {
            throw new InsufficientLeaveBalanceException(
                    "Insufficient leave balance");
        }

        if (request.getLeaveType() == LeaveType.SICK
                && request.getNumberOfDays() > 5) {

            throw new InvalidLeaveRequestException(
                    "Maximum 5 consecutive sick leaves allowed");
        }

        if (employee.getTotalLeavesUsed()
                + request.getNumberOfDays() > 20) {

            throw new InvalidLeaveRequestException(
                    "Maximum yearly leave limit exceeded");
        }

        employee.setLeaveBalance(
                employee.getLeaveBalance()
                        - request.getNumberOfDays());

        employee.setTotalLeavesUsed(
                employee.getTotalLeavesUsed()
                        + request.getNumberOfDays());
    }
}