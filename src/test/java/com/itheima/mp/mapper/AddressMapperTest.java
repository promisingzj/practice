package com.itheima.mp.mapper;

import com.itheima.mp.entity.Address;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class AddressMapperTest {

    @Autowired
    private AddressMapper addressMapper;

    @Test
    void selectById() {

        // 测试查询方法
        Address address = addressMapper.selectById(59L);
        System.out.println(address);
    }
    @Test
    void fan() {
        String value="14b";
        int i = Integer.parseInt(value, 16);
        System.out.println("i = " + i);

    }

}