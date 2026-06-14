package com.organization.leavemanagement.main;

import java.time.LocalDate;

import com.organization.leavemanagement.exception.EmployeeNotFoundException;
import com.organization.leavemanagement.exception.InsufficientLeaveBalanceException;
import com.organization.leavemanagement.exception.InvalidLeaveRequestException;
import com.organization.leavemanagement.model.Employee;
import com.organization.leavemanagement.model.LeaveRequest;
import com.organization.leavemanagement.model.LeaveType;
import com.organization.leavemanagement.repository.EmployeeRepository;
import com.organization.leavemanagement.service.LeaveService;

public class LeaveManagementApplication {

    public static void main(String[] args) {

        EmployeeRepository repository = new EmployeeRepository();

        Employee employee = new Employee("E101", "John", 15);

        repository.addEmployee(employee);

        LeaveService service = new LeaveService(repository);

        LeaveRequest request =
                new LeaveRequest(
                        "E101",
                        LeaveType.CASUAL,
                        3,
                        "Family Function",
                        LocalDate.now());

        try {

            service.applyLeave(request);

            System.out.println("Leave approved");
            System.out.println(
                    "Remaining Leave Balance = "
                            + employee.getLeaveBalance());

        } catch (InvalidLeaveRequestException
                 | EmployeeNotFoundException
                 | InsufficientLeaveBalanceException e) {

            System.out.println(e.getMessage());
        }
    }
}