package com.itheima.mp.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.mp.dto.AddressDto;
import com.itheima.mp.entity.Address;
import com.itheima.mp.mapper.AddressMapper;
import com.itheima.mp.service.IAddressService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.mp.vo.AddressVo;
import com.itheima.mp.vo.PageVo;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zj
 * @since 2024-06-01
 */
@Service
public class AddressServiceImpl extends ServiceImpl<AddressMapper, Address> implements IAddressService {
    @Override
    public PageVo pageQuery(AddressDto addressDto) {
        Page<Address> page1 = Page.of(addressDto.getPageNum(), addressDto.getPageSize());
//        Page<Address> page = page(page1);
        LambdaQueryWrapper<Address> warrper = new LambdaQueryWrapper<>();
        if (addressDto.getContact() != null && !"".equals(addressDto.getContact())){
            warrper.like(Address::getContact,  addressDto.getContact() );
        }
        //想要条件查询
        Page<Address> page = page(page1, warrper);
        //解析page返回值
        long total = page1.getTotal();//分页总条数
        long pages = page1.getPages();//分页总页数
        List<Address> records = page.getRecords();
        List<AddressVo> addressVos = BeanUtil.copyToList(records, AddressVo.class);
        return PageVo.of(total, pages, addressVos);
    }
}
