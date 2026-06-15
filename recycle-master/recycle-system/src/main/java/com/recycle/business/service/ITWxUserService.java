package com.recycle.business.service;

import com.recycle.business.domain.TWxUser;

import java.util.List;

/**
 * 微信用户Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITWxUserService 
{
    /**
     * 查询微信用户
     * 
     * @param id 微信用户主键
     * @return 微信用户
     */
    public TWxUser selectTWxUserById(Long id);

    public TWxUser selectTWxUserByOpenId(String openId);

    public TWxUser selectTWxUserByGzhOpenId(String gzhOpenId);
    /**
     * 查询微信用户列表
     * 
     * @param tWxUser 微信用户
     * @return 微信用户集合
     */
    public List<TWxUser> selectTWxUserList(TWxUser tWxUser);

    /**
     * 新增微信用户
     * 
     * @param tWxUser 微信用户
     * @return 结果
     */
    public int insertTWxUser(TWxUser tWxUser);

    /**
     * 修改微信用户
     * 
     * @param tWxUser 微信用户
     * @return 结果
     */
    public int updateTWxUser(TWxUser tWxUser);

    /**
     * 批量删除微信用户
     * 
     * @param ids 需要删除的微信用户主键集合
     * @return 结果
     */
    public int deleteTWxUserByIds(String ids);

    /**
     * 删除微信用户信息
     * 
     * @param id 微信用户主键
     * @return 结果
     */
    public int deleteTWxUserById(Long id);
}
