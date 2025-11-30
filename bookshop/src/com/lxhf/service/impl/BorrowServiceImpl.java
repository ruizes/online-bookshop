package com.lxhf.service.impl;

import com.lxhf.bean.Borrow;
import com.lxhf.mapper.BorrowMapper;
import com.lxhf.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BorrowMapper borrowMapper;

    @Override
    public boolean borrowBook(Borrow borrow) {
        int result = borrowMapper.borrowBook(borrow);
        return result > 0;
    }

    @Override
    public boolean returnBook(Borrow borrow) {
        int result = borrowMapper.returnBook(borrow);
        return result > 0;
    }

    @Override
    public List<Borrow> findBorrowsByCustomerId(int customerid) {
        return borrowMapper.findBorrowsByCustomerId(customerid);
    }

    @Override
    public List<Borrow> findAllBorrows() {
        return borrowMapper.findAllBorrows();
    }

    @Override
    public Borrow findBorrowById(int id) {
        return borrowMapper.findBorrowById(id);
    }

    @Override
    public boolean updateBorrowStatus(Borrow borrow) {
        int result = borrowMapper.updateBorrowStatus(borrow);
        return result > 0;
    }
}
