package com.recycle.business.service.impl;

import com.recycle.business.domain.TWxUser;
import com.recycle.business.mapper.TWxUserMapper;
import com.recycle.business.service.ITWxUserService;
import com.recycle.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 微信用户Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TWxUserServiceImpl implements ITWxUserService 
{
    @Autowired
    private TWxUserMapper tWxUserMapper;

    /**
     * 查询微信用户
     * 
     * @param id 微信用户主键
     * @return 微信用户
     */
    @Override
    public TWxUser selectTWxUserById(Long id)
    {
        return tWxUserMapper.selectTWxUserById(id);
    }

    @Override
    public TWxUser selectTWxUserByOpenId(String openId)
    {
        return tWxUserMapper.selectTWxUserByOpenId(openId);
    }

    @Override
    public TWxUser selectTWxUserByGzhOpenId(String gzhOpenId)
    {
        return tWxUserMapper.selectTWxUserByGzhOpenId(gzhOpenId);
    }


    /**
     * 查询微信用户列表
     * 
     * @param tWxUser 微信用户
     * @return 微信用户
     */
    @Override
    public List<TWxUser> selectTWxUserList(TWxUser tWxUser)
    {
        return tWxUserMapper.selectTWxUserList(tWxUser);
    }

    /**
     * 新增微信用户
     * 
     * @param tWxUser 微信用户
     * @return 结果
     */
    @Override
    public int insertTWxUser(TWxUser tWxUser)
    {
        return tWxUserMapper.insertTWxUser(tWxUser);
    }

    /**
     * 修改微信用户
     * 
     * @param tWxUser 微信用户
     * @return 结果
     */
    @Override
    public int updateTWxUser(TWxUser tWxUser)
    {
        return tWxUserMapper.updateTWxUser(tWxUser);
    }

    /**
     * 批量删除微信用户
     * 
     * @param ids 需要删除的微信用户主键
     * @return 结果
     */
    @Override
    public int deleteTWxUserByIds(String ids)
    {
        return tWxUserMapper.deleteTWxUserByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除微信用户信息
     * 
     * @param id 微信用户主键
     * @return 结果
     */
    @Override
    public int deleteTWxUserById(Long id)
    {
        return tWxUserMapper.deleteTWxUserById(id);
    }
}
