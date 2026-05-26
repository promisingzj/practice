package com.itheima.mp.service;

import com.itheima.mp.dto.AddressDto;
import com.itheima.mp.entity.Address;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.mp.vo.PageVo;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zj
 * @since 2024-06-01
 */

public interface IAddressService extends IService<Address> {

    PageVo pageQuery(AddressDto addressDto);

}
