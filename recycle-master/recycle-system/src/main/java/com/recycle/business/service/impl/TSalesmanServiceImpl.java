package com.recycle.business.service.impl;

import com.recycle.business.domain.TSalesman;
import com.recycle.business.mapper.TSalesmanMapper;
import com.recycle.business.service.ITSalesmanService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务员Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TSalesmanServiceImpl implements ITSalesmanService 
{
    @Autowired
    private TSalesmanMapper tSalesmanMapper;

    /**
     * 查询业务员
     * 
     * @param id 业务员主键
     * @return 业务员
     */
    @Override
    public TSalesman selectTSalesmanById(Long id)
    {
        return tSalesmanMapper.selectTSalesmanById(id);
    }

    @Override
    public TSalesman selectTSalesmanByUserId(Long userId)
    {
        return tSalesmanMapper.selectTSalesmanByUserId(userId);
    }

    /**
     * 查询业务员列表
     * 
     * @param tSalesman 业务员
     * @return 业务员
     */
    @Override
    public List<TSalesman> selectTSalesmanList(TSalesman tSalesman)
    {
        return tSalesmanMapper.selectTSalesmanList(tSalesman);
    }

    /**
     * 新增业务员
     * 
     * @param tSalesman 业务员
     * @return 结果
     */
    @Override
    public int insertTSalesman(TSalesman tSalesman)
    {
        tSalesman.setCreateTime(DateUtils.getNowDate());
        return tSalesmanMapper.insertTSalesman(tSalesman);
    }

    /**
     * 修改业务员
     * 
     * @param tSalesman 业务员
     * @return 结果
     */
    @Override
    public int updateTSalesman(TSalesman tSalesman)
    {
        return tSalesmanMapper.updateTSalesman(tSalesman);
    }

    /**
     * 批量删除业务员
     * 
     * @param ids 需要删除的业务员主键
     * @return 结果
     */
    @Override
    public int deleteTSalesmanByIds(String ids)
    {
        return tSalesmanMapper.deleteTSalesmanByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除业务员信息
     * 
     * @param id 业务员主键
     * @return 结果
     */
    @Override
    public int deleteTSalesmanById(Long id)
    {
        return tSalesmanMapper.deleteTSalesmanById(id);
    }
}
