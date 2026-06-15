package com.recycle.business.mapper;

import com.recycle.business.domain.TInvoice;

import java.util.List;

/**
 * 发票信息Mapper接口
 * 
 * @author recycle
 * @date 2026-01-09
 */
public interface TInvoiceMapper 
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
     * 删除发票信息
     * 
     * @param id 发票信息主键
     * @return 结果
     */
    public int deleteTInvoiceById(Long id);

    /**
     * 批量删除发票信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTInvoiceByIds(String[] ids);
}
