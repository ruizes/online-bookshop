package com.lxhf.controller;

import com.lxhf.bean.Borrow;
import com.lxhf.bean.Customer;
import com.lxhf.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/borrow")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    // 借阅图书
    @RequestMapping("/borrowBook")
    public ModelAndView borrowBook(@RequestParam("bookid") int bookid,
                                      @RequestParam("days") int days,
                                      HttpSession session) {
        ModelAndView modelAndView = new ModelAndView();
        Customer customer = (Customer) session.getAttribute("customer");

        if (customer == null) {
            modelAndView.setViewName("redirect:/login.jsp");
            return modelAndView;
        }

        Borrow borrow = new Borrow();
        borrow.setBookid(bookid);
        borrow.setCustomerid(customer.getId());
        borrow.setBorrowtime(new Date());

        // 设置归还时间
        Date returnTime = new Date();
        returnTime.setTime(returnTime.getTime() + (long) days * 24 * 60 * 60 * 1000);
        borrow.setReturntime(returnTime);

        borrow.setStatus(1); // 1:借阅中

        boolean result = borrowService.borrowBook(borrow);

        if (result) {
            modelAndView.setViewName("redirect:/book/findBookAll");
        } else {
            modelAndView.addObject("error", "借阅失败，请稍后重试");
            modelAndView.setViewName("error");
        }

        return modelAndView;
    }

    // 归还图书
    @RequestMapping("/returnBook")
    public ModelAndView returnBook(@RequestParam("id") int id) {
        ModelAndView modelAndView = new ModelAndView();

        Borrow borrow = borrowService.findBorrowById(id);
        if (borrow == null) {
            modelAndView.addObject("error", "借阅记录不存在");
            modelAndView.setViewName("error");
            return modelAndView;
        }

        borrow.setActualreturntime(new Date());

        // 检查是否逾期
        if (borrow.getActualreturntime().after(borrow.getReturntime())) {
            borrow.setStatus(3); // 3:逾期
        } else {
            borrow.setStatus(2); // 2:已归还
        }

        boolean result = borrowService.returnBook(borrow);

        if (result) {
            modelAndView.setViewName("redirect:/borrow/findBorrowsByCustomerId");
        } else {
            modelAndView.addObject("error", "归还失败，请稍后重试");
            modelAndView.setViewName("error");
        }

        return modelAndView;
    }

    // 根据用户ID查询借阅记录
    @RequestMapping("/findBorrowsByCustomerId")
    public ModelAndView findBorrowsByCustomerId(HttpSession session) {
        ModelAndView modelAndView = new ModelAndView();
        Customer customer = (Customer) session.getAttribute("customer");

        if (customer == null) {
            modelAndView.setViewName("redirect:/login.jsp");
            return modelAndView;
        }

        List<Borrow> borrows = borrowService.findBorrowsByCustomerId(customer.getId());
        modelAndView.addObject("borrows", borrows);
        modelAndView.setViewName("borrowList");

        return modelAndView;
    }

    // 查询所有借阅记录（管理员用）
    @RequestMapping("/findAllBorrows")
    public ModelAndView findAllBorrows() {
        ModelAndView modelAndView = new ModelAndView();

        List<Borrow> borrows = borrowService.findAllBorrows();
        modelAndView.addObject("borrows", borrows);
        modelAndView.setViewName("admin/borrowList");

        return modelAndView;
    }

    // 更新借阅记录状态
    @RequestMapping("/updateBorrowStatus")
    public ModelAndView updateBorrowStatus(@RequestParam("id") int id,
                                               @RequestParam("status") int status) {
        ModelAndView modelAndView = new ModelAndView();

        Borrow borrow = new Borrow();
        borrow.setId(id);
        borrow.setStatus(status);

        boolean result = borrowService.updateBorrowStatus(borrow);

        if (result) {
            modelAndView.setViewName("redirect:/borrow/findAllBorrows");
        } else {
            modelAndView.addObject("error", "更新状态失败，请稍后重试");
            modelAndView.setViewName("error");
        }

        return modelAndView;
    }
}
