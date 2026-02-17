package com.example.expensetracker.service;

import com.example.expensetracker.dto.ExpenseDto;
import com.example.expensetracker.entity.Expense;
import com.example.expensetracker.exception.ResourceNotFoundException;
import com.example.expensetracker.repository.ExpenseRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final ModelMapper modelMapper;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository, ModelMapper modelMapper) {
        this.expenseRepository = expenseRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    @Override
    public ExpenseDto createExpense(ExpenseDto expenseDto) {
        Expense expense = modelMapper.map(expenseDto, Expense.class);
        Expense savedExpense = expenseRepository.save(expense);
        return modelMapper.map(savedExpense, ExpenseDto.class);
    }

    // GET ALL
    @Override
    public List<ExpenseDto> getAllExpenses() {
        return expenseRepository.findAll()
                .stream()
                .map(expense -> modelMapper.map(expense, ExpenseDto.class))
                .toList();
    }

    // GET BY ID
    @Override
    public ExpenseDto getExpenseById(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));

        return modelMapper.map(expense, ExpenseDto.class);
    }

    // UPDATE (PUT)
    @Override
    public ExpenseDto updateExpense(Long id, ExpenseDto dto) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));

        expense.setTitle(dto.getTitle());
        expense.setDescription(dto.getDescription());
        expense.setAmount(dto.getAmount());
        expense.setCategory(dto.getCategory());
        expense.setExpenseDate(dto.getExpenseDate());

        Expense updated = expenseRepository.save(expense);
        return modelMapper.map(updated, ExpenseDto.class);
    }

    // DELETE
    @Override
    public void deleteExpense(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));

        expenseRepository.delete(expense);
    }

    // PATCH
    @Override
    public ExpenseDto patchExpense(Long id, ExpenseDto dto) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));

        if (dto.getTitle() != null)
            expense.setTitle(dto.getTitle());

        if (dto.getDescription() != null)
            expense.setDescription(dto.getDescription());

        if (dto.getAmount() != null)
            expense.setAmount(dto.getAmount());

        if (dto.getCategory() != null)
            expense.setCategory(dto.getCategory());

        if (dto.getExpenseDate() != null)
            expense.setExpenseDate(dto.getExpenseDate());

        Expense updated = expenseRepository.save(expense);
        return modelMapper.map(updated, ExpenseDto.class);
    }

    // PAGINATION
    @Override
    public Page<ExpenseDto> getExpensesWithPagination(Pageable pageable) {
        return expenseRepository.findAll(pageable)
                .map(expense -> modelMapper.map(expense, ExpenseDto.class));
    }
}
