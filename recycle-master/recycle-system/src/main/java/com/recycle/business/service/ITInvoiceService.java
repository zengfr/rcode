package com.recycle.business.service;

import com.recycle.business.domain.TInvoice;

import java.util.List;

/**
 * 发票信息Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITInvoiceService 
{
    /**
     * 查询发票信息
     * 
     * @param id 发票信息主键
     * @return 发票信息
     */
    public TInvoice selectTInvoiceById(Long id);

    /**
     * 查询发票信息列表
     * 
     * @param tInvoice 发票信息
     * @return 发票信息集合
     */
    public List<TInvoice> selectTInvoiceList(TInvoice tInvoice);

    /**
     * 新增发票信息
     * 
     * @param tInvoice 发票信息
     * @return 结果
     */
    public int insertTInvoice(TInvoice tInvoice);

    /**
     * 修改发票信息
     * 
     * @param tInvoice 发票信息
     * @return 结果
     */
    public int updateTInvoice(TInvoice tInvoice);

    /**
     * 批量删除发票信息
     * 
     * @param ids 需要删除的发票信息主键集合
     * @return 结果
     */
    public int deleteTInvoiceByIds(String ids);

    /**
     * 删除发票信息信息
     * 
     * @param id 发票信息主键
     * @return 结果
     */
    public int deleteTInvoiceById(Long id);
}
