package top.catalinali.seckill.mapper;

import top.catalinali.seckill.pojo.SeckillGoods;

/**
 * 秒杀商品Mapper接口
 */
public interface SeckillGoodsMapper {
    /**
     * 根据商品ID查询秒杀商品信息
     * @param goodsId 商品ID
     * @return 秒杀商品信息
     */
    SeckillGoods selectByGoodsId(Long goodsId);

    /**
     * 减库存
     * @param goodsId 商品ID
     * @return 影响行数
     */
    int reduceStock(Long goodsId);

    /**
     * 恢复库存
     * @param goodsId 商品ID
     * @return 影响行数
     */
    int restoreStock(Long goodsId);
}
