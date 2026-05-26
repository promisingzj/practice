package com.itheima.mp.controller;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.mp.dto.AddressDto;
import com.itheima.mp.entity.Address;
import com.itheima.mp.service.IAddressService;
import com.itheima.mp.vo.PageVo;
import com.itheima.mp.vo.ResponseResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author zj
 * @since 2024-06-01
 */
@CrossOrigin
@RestController
@RequestMapping("/address")
public class AddressController {
    @Autowired
    private IAddressService addressService;

    @GetMapping("/page")
    public ResponseResult<PageVo> page(AddressDto addressDto){
        PageVo pageVo = addressService.pageQuery(addressDto);

        return ResponseResult.success(pageVo) ;
    }

    //添加地址





}
