package com.lxhf.mapper;

import com.lxhf.bean.Borrow;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BorrowMapper {
    // 添加借阅记录
    int insertBorrow(Borrow borrow);

    // 根据ID查询借阅记录
    Borrow selectBorrowById(Integer id);

    // 根据用户ID查询借阅记录
    List<Borrow> selectBorrowByCustomerId(Integer customerid);

    // 查询所有借阅记录
    List<Borrow> selectAllBorrow();

    // 更新借阅记录（主要用于归还图书）
    int updateBorrow(Borrow borrow);

    // 根据ID删除借阅记录
    int deleteBorrowById(Integer id);

    // 根据图书ID查询借阅记录
    List<Borrow> selectBorrowByBookId(Integer bookid);
}
