package com.itheima.mp.dto;

import lombok.Data;

@Data
public class AddressDto {
    private Integer pageNum=1;
    private Integer pageSize=5;
    private String contact;


}
