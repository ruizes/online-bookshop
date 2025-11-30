package com.lxhf.controller;

import com.lxhf.bean.Borrow;
import com.lxhf.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/borrow")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    // 借阅图书页面
    @RequestMapping("/borrowBookPage")
    public String borrowBookPage(@RequestParam("bookid") Integer bookid, Model model) {
        model.addAttribute("bookid", bookid);
        return "borrowBook";
    }

    // 借阅图书
    @RequestMapping("/borrowBook")
    public String borrowBook(@RequestParam("bookid") Integer bookid, @RequestParam("returntime") String returntime, HttpSession session, Model model) {
        // 获取当前登录用户
        Integer customerid = (Integer) session.getAttribute("customerid");
        if (customerid == null) {
            model.addAttribute("message", "请先登录");
            return "login";
        }

        // 转换归还时间格式
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date returnDate = null;
        try {
            returnDate = sdf.parse(returntime);
        } catch (ParseException e) {
            e.printStackTrace();
            model.addAttribute("message", "归还时间格式错误");
            return "borrowBook";
        }

        // 创建借阅记录
        Borrow borrow = new Borrow(bookid, customerid, returnDate);
        // 借阅图书
        boolean result = borrowService.borrowBook(borrow);
        if (result) {
            model.addAttribute("message", "借阅成功");
            return "success";
        } else {
            model.addAttribute("message", "借阅失败");
            return "borrowBook";
        }
    }

    // 我的借阅记录
    @RequestMapping("/myBorrow")
    public String myBorrow(HttpSession session, Model model) {
        // 获取当前登录用户
        Integer customerid = (Integer) session.getAttribute("customerid");
        if (customerid == null) {
            model.addAttribute("message", "请先登录");
            return "login";
        }

        // 查询用户的借阅记录
        List<Borrow> borrowList = borrowService.getBorrowByCustomerId(customerid);
        model.addAttribute("borrowList", borrowList);
        return "myBorrow";
    }

    // 归还图书
    @RequestMapping("/returnBook")
    public String returnBook(@RequestParam("borrowid") Integer borrowid, Model model) {
        // 归还图书
        boolean result = borrowService.returnBook(borrowid);
        if (result) {
            model.addAttribute("message", "归还成功");
        } else {
            model.addAttribute("message", "归还失败");
        }
        return "success";
    }

    // 所有借阅记录（管理员）
    @RequestMapping("/allBorrow")
    public String allBorrow(Model model) {
        // 查询所有借阅记录
        List<Borrow> borrowList = borrowService.getAllBorrow();
        model.addAttribute("borrowList", borrowList);
        return "allBorrow";
    }
}
