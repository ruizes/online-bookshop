package com.lxhf.service;

import com.lxhf.bean.Borrow;

import java.util.List;

public interface BorrowService {
    // 借阅图书
    boolean borrowBook(Borrow borrow);

    // 归还图书
    boolean returnBook(Integer borrowId);

    // 根据ID查询借阅记录
    Borrow getBorrowById(Integer id);

    // 根据用户ID查询借阅记录
    List<Borrow> getBorrowByCustomerId(Integer customerid);

    // 查询所有借阅记录
    List<Borrow> getAllBorrow();

    // 根据图书ID查询借阅记录
    List<Borrow> getBorrowByBookId(Integer bookid);
}
