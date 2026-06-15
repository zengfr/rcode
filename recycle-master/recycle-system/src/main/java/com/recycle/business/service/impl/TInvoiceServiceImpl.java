package com.recycle.business.service.impl;

import com.recycle.business.domain.TInvoice;
import com.recycle.business.mapper.TInvoiceMapper;
import com.recycle.business.service.ITInvoiceService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 发票信息Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TInvoiceServiceImpl implements ITInvoiceService 
{
    @Autowired
    private TInvoiceMapper tInvoiceMapper;

    /**
     * 查询发票信息
     * 
     * @param id 发票信息主键
     * @return 发票信息
     */
    @Override
    public TInvoice selectTInvoiceById(Long id)
    {
        return tInvoiceMapper.selectTInvoiceById(id);
    }

    /**
     * 查询发票信息列表
     * 
     * @param tInvoice 发票信息
     * @return 发票信息
     */
    @Override
    public List<TInvoice> selectTInvoiceList(TInvoice tInvoice)
    {
        return tInvoiceMapper.selectTInvoiceList(tInvoice);
    }

    /**
     * 新增发票信息
     * 
     * @param tInvoice 发票信息
     * @return 结果
     */
    @Override
    public int insertTInvoice(TInvoice tInvoice)
    {
        tInvoice.setCreateTime(DateUtils.getNowDate());
        return tInvoiceMapper.insertTInvoice(tInvoice);
    }

    /**
     * 修改发票信息
     * 
     * @param tInvoice 发票信息
     * @return 结果
     */
    @Override
    public int updateTInvoice(TInvoice tInvoice)
    {
        return tInvoiceMapper.updateTInvoice(tInvoice);
    }

    /**
     * 批量删除发票信息
     * 
     * @param ids 需要删除的发票信息主键
     * @return 结果
     */
    @Override
    public int deleteTInvoiceByIds(String ids)
    {
        return tInvoiceMapper.deleteTInvoiceByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除发票信息信息
     * 
     * @param id 发票信息主键
     * @return 结果
     */
    @Override
    public int deleteTInvoiceById(Long id)
    {
        return tInvoiceMapper.deleteTInvoiceById(id);
    }
}
