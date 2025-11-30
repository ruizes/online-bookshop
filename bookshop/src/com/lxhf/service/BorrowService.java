package com.lxhf.service;

import com.lxhf.bean.Borrow;
import java.util.List;

public interface BorrowService {
    // 借阅图书
    boolean borrowBook(Borrow borrow);

    // 归还图书
    boolean returnBook(Borrow borrow);

    // 根据用户ID查询借阅记录
    List<Borrow> findBorrowsByCustomerId(int customerid);

    // 查询所有借阅记录（管理员用）
    List<Borrow> findAllBorrows();

    // 根据ID查询借阅记录
    Borrow findBorrowById(int id);

    // 更新借阅记录状态
    boolean updateBorrowStatus(Borrow borrow);
}
