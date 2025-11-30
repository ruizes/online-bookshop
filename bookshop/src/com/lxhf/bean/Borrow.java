package com.lxhf.bean;

import java.util.Date;

public class Borrow {
    private Integer id;
    private Integer bookid;
    private Integer customerid;
    private Date borrowtime;
    private Date returntime;
    private Date actualreturntime;
    private Integer status;

    // 构造方法
    public Borrow() {
    }

    public Borrow(Integer bookid, Integer customerid, Date returntime) {
        this.bookid = bookid;
        this.customerid = customerid;
        this.returntime = returntime;
    }

    // getter和setter方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getBookid() {
        return bookid;
    }

    public void setBookid(Integer bookid) {
        this.bookid = bookid;
    }

    public Integer getCustomerid() {
        return customerid;
    }

    public void setCustomerid(Integer customerid) {
        this.customerid = customerid;
    }

    public Date getBorrowtime() {
        return borrowtime;
    }

    public void setBorrowtime(Date borrowtime) {
        this.borrowtime = borrowtime;
    }

    public Date getReturntime() {
        return returntime;
    }

    public void setReturntime(Date returntime) {
        this.returntime = returntime;
    }

    public Date getActualreturntime() {
        return actualreturntime;
    }

    public void setActualreturntime(Date actualreturntime) {
        this.actualreturntime = actualreturntime;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    // toString方法
    @Override
    public String toString() {
        return "Borrow{" +
                "id=" + id +
                ", bookid=" + bookid +
                ", customerid=" + customerid +
                ", borrowtime=" + borrowtime +
                ", returntime=" + returntime +
                ", actualreturntime=" + actualreturntime +
                ", status=" + status +
                '}';
    }
}