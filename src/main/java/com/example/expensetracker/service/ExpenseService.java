package com.example.expensetracker.service;

import com.example.expensetracker.dto.ExpenseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ExpenseService {

    ExpenseDto createExpense(ExpenseDto expenseDto);

    List<ExpenseDto> getAllExpenses();

    ExpenseDto getExpenseById(Long id);

    ExpenseDto updateExpense(Long id, ExpenseDto expenseDto);

    void deleteExpense(Long id);

    ExpenseDto patchExpense(Long id, ExpenseDto expenseDto);

    Page<ExpenseDto> getExpensesWithPagination(Pageable pageable);
}
