package com.yifan.student.vo;

import java.util.List;

public class PageResult<T> {
    private long pageNum; // 当前页码
    private long pageSize; // 每页显示的记录数
    private long total; // 总记录数
    private long pages; // 总页数
    private List<T> records; // 当前页的记录列表

    public long getPageNum() {
        return pageNum;
    }

    public void setPageNum(long pageNum) {
        this.pageNum = pageNum;
    }

    public long getPageSize() {
        return pageSize;
    }

    public void setPageSize(long pageSize) {
        this.pageSize = pageSize;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public long getPages() {
        return pages;
    }

    public void setPages(long pages) {
        this.pages = pages;
    }

    public List<T> getRecords() {
        return records;
    }

    public void setRecords(List<T> records) {
        this.records = records;
    }
}
