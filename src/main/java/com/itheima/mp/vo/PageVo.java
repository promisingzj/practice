package com.itheima.mp.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor(staticName = "of")
public class PageVo<T> {
    private Long total;
    private Long pages;
    private List<T> list;
}
