package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SysBanner;

/**
 * 轮播图 服务层
 * 
 * @author ruoyi
 */
public interface ISysBannerService
{
    /**
     * 查询轮播图信息
     * 
     * @param bannerId 轮播图ID
     * @return 轮播图信息
     */
    public SysBanner selectBannerById(Long bannerId);

    /**
     * 查询轮播图列表
     * 
     * @param banner 轮播图信息
     * @return 轮播图集合
     */
    public List<SysBanner> selectBannerList(SysBanner banner);

    /**
     * 新增轮播图
     * 
     * @param banner 轮播图信息
     * @return 结果
     */
    public int insertBanner(SysBanner banner);

    /**
     * 修改轮播图
     * 
     * @param banner 轮播图信息
     * @return 结果
     */
    public int updateBanner(SysBanner banner);

    /**
     * 批量删除轮播图信息
     * 
     * @param bannerIds 需要删除的轮播图ID
     * @return 结果
     */
    public int deleteBannerByIds(Long[] bannerIds);

    /**
     * 删除轮播图信息
     * 
     * @param bannerId 轮播图ID
     * @return 结果
     */
    public int deleteBannerById(Long bannerId);
}
