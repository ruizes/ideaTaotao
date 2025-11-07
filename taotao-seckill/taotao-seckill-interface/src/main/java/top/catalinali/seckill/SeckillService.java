package top.catalinali.seckill;

import top.catalinali.common.pojo.TaotaoResult;

/**
 * 秒杀服务接口
 * @author catalina
 * @since 2025-11-07
 */
public interface SeckillService {

    /**
     * 秒杀商品
     * @param userId 用户ID
     * @param itemId 商品ID
     * @param num 数量
     * @return TaotaoResult
     */
    TaotaoResult seckillItem(Long userId, Long itemId, Integer num);

    /**
     * 预减库存
     * @param itemId 商品ID
     * @param num 数量
     * @return TaotaoResult
     */
    TaotaoResult preDeductStock(Long itemId, Integer num);

    /**
     * 恢复库存
     * @param itemId 商品ID
     * @param num 数量
     * @return TaotaoResult
     */
    TaotaoResult restoreStock(Long itemId, Integer num);

    /**
     * 生成订单
     * @param userId 用户ID
     * @param itemId 商品ID
     * @param num 数量
     * @return TaotaoResult
     */
    TaotaoResult generateOrder(Long userId, Long itemId, Integer num);

    /**
     * 发送优惠券
     * @param userId 用户ID
     * @param itemId 商品ID
     * @return TaotaoResult
     */
    TaotaoResult sendCoupon(Long userId, Long itemId);

}