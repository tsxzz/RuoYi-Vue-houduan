package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.SysBanner;
import com.ruoyi.system.mapper.SysBannerMapper;
import com.ruoyi.system.service.ISysBannerService;

/**
 * 轮播图 服务层实现
 * 
 * @author ruoyi
 */
@Service
public class SysBannerServiceImpl extends ServiceImpl<SysBannerMapper, SysBanner> implements ISysBannerService
{
    @Autowired
    private SysBannerMapper bannerMapper;

    /**
     * 查询轮播图信息
     * 
     * @param bannerId 轮播图ID
     * @return 轮播图信息
     */
    @Override
    public SysBanner selectBannerById(Long bannerId)
    {
        return bannerMapper.selectById(bannerId);
    }

    /**
     * 查询轮播图列表
     * 
     * @param banner 轮播图信息
     * @return 轮播图集合
     */
    @Override
    public List<SysBanner> selectBannerList(SysBanner banner)
    {
        LambdaQueryWrapper<SysBanner> queryWrapper = new LambdaQueryWrapper<>();
        
        // 根据标题模糊查询
        if (StringUtils.isNotEmpty(banner.getTitle()))
        {
            queryWrapper.like(SysBanner::getTitle, banner.getTitle());
        }
        
        // 根据状态查询
        if (StringUtils.isNotEmpty(banner.getStatus()))
        {
            queryWrapper.eq(SysBanner::getStatus, banner.getStatus());
        }
        
        // 按排序号升序
        queryWrapper.orderByAsc(SysBanner::getSortOrder);
        queryWrapper.orderByDesc(SysBanner::getCreateTime);
        
        return bannerMapper.selectList(queryWrapper);
    }

    /**
     * 新增轮播图
     * 
     * @param banner 轮播图信息
     * @return 结果
     */
    @Override
    public int insertBanner(SysBanner banner)
    {
        return bannerMapper.insert(banner);
    }

    /**
     * 修改轮播图
     * 
     * @param banner 轮播图信息
     * @return 结果
     */
    @Override
    public int updateBanner(SysBanner banner)
    {
        return bannerMapper.updateById(banner);
    }

    /**
     * 批量删除轮播图信息
     * 
     * @param bannerIds 需要删除的轮播图ID
     * @return 结果
     */
    @Override
    public int deleteBannerByIds(Long[] bannerIds)
    {
        return bannerMapper.deleteBatchIds(java.util.Arrays.asList(bannerIds));
    }

    /**
     * 删除轮播图信息
     * 
     * @param bannerId 轮播图ID
     * @return 结果
     */
    @Override
    public int deleteBannerById(Long bannerId)
    {
        return bannerMapper.deleteById(bannerId);
    }
}
