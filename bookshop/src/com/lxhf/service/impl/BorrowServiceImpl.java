package com.lxhf.service.impl;

import com.lxhf.bean.Borrow;
import com.lxhf.mapper.BorrowMapper;
import com.lxhf.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BorrowMapper borrowMapper;

    @Override
    public boolean borrowBook(Borrow borrow) {
        // 设置借阅时间为当前时间
        borrow.setBorrowtime(new Date());
        // 设置状态为已借阅（1）
        borrow.setStatus(1);
        // 插入借阅记录
        int result = borrowMapper.insertBorrow(borrow);
        return result > 0;
    }

    @Override
    public boolean returnBook(Integer borrowId) {
        // 根据ID查询借阅记录
        Borrow borrow = borrowMapper.selectBorrowById(borrowId);
        if (borrow == null) {
            return false;
        }
        // 设置实际归还时间为当前时间
        borrow.setActualreturntime(new Date());
        // 设置状态为已归还（0）
        borrow.setStatus(0);
        // 更新借阅记录
        int result = borrowMapper.updateBorrow(borrow);
        return result > 0;
    }

    @Override
    public Borrow getBorrowById(Integer id) {
        return borrowMapper.selectBorrowById(id);
    }

    @Override
    public List<Borrow> getBorrowByCustomerId(Integer customerid) {
        return borrowMapper.selectBorrowByCustomerId(customerid);
    }

    @Override
    public List<Borrow> getAllBorrow() {
        return borrowMapper.selectAllBorrow();
    }

    @Override
    public List<Borrow> getBorrowByBookId(Integer bookid) {
        return borrowMapper.selectBorrowByBookId(bookid);
    }
}
