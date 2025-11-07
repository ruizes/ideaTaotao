package top.catalinali.seckill.impl;

import org.redisson.Redisson;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import top.catalinali.common.pojo.TaotaoResult;
import top.catalinali.seckill.SeckillService;

import java.util.concurrent.TimeUnit;

/**
 * 秒杀服务实现类
 * @author catalina
 * @since 2025-11-07
 */
@Service
public class SeckillServiceImpl implements SeckillService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Value("${REDIS_HOST}")
    private String redisHost;

    @Value("${REDIS_PORT}")
    private Integer redisPort;

    // Redisson客户端
    private RedissonClient redissonClient;

    // 初始化Redisson客户端
    public SeckillServiceImpl() {
        Config config = new Config();
        config.useSingleServer().setAddress("redis://127.0.0.1:6379");
        redissonClient = Redisson.create(config);
    }

    /**
     * 秒杀商品
     * @param userId 用户ID
     * @param itemId 商品ID
     * @param num 数量
     * @return TaotaoResult
     */
    @Override
    @Transactional
    public TaotaoResult seckillItem(Long userId, Long itemId, Integer num) {
        // 1. 预减库存
        TaotaoResult preDeductResult = preDeductStock(itemId, num);
        if (!preDeductResult.getStatus().equals(200)) {
            return TaotaoResult.build(400, "库存不足");
        }

        try {
            // 2. 生成订单
            TaotaoResult orderResult = generateOrder(userId, itemId, num);
            if (!orderResult.getStatus().equals(200)) {
                // 生成订单失败，恢复库存
                restoreStock(itemId, num);
                return TaotaoResult.build(400, "生成订单失败");
            }

            // 3. 发送优惠券
            TaotaoResult couponResult = sendCoupon(userId, itemId);
            if (!couponResult.getStatus().equals(200)) {
                // 发送优惠券失败，恢复库存并回滚订单
                restoreStock(itemId, num);
                // 回滚订单（由Spring事务管理自动处理）
                return TaotaoResult.build(400, "发送优惠券失败");
            }

            return TaotaoResult.ok("秒杀成功");
        } catch (Exception e) {
            // 发生异常，恢复库存
            restoreStock(itemId, num);
            throw e;
        }
    }

    /**
     * 预减库存
     * @param itemId 商品ID
     * @param num 数量
     * @return TaotaoResult
     */
    @Override
    public TaotaoResult preDeductStock(Long itemId, Integer num) {
        // 使用Redisson公平锁
        RLock lock = redissonClient.getFairLock("seckill:stock:" + itemId);
        try {
            // 尝试获取锁，等待时间10秒，自动续期
            boolean locked = lock.tryLock(10, TimeUnit.SECONDS);
            if (!locked) {
                return TaotaoResult.build(400, "获取锁失败");
            }

            // 1. 从Redis中获取库存
            // TODO: 实现从Redis获取库存

            // 2. 检查库存是否充足
            // TODO: 实现库存检查

            // 3. 预减库存并更新到Redis
            // TODO: 实现预减库存

            return TaotaoResult.ok();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return TaotaoResult.build(500, "预减库存失败");
        } finally {
            // 释放锁
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }

    /**
     * 恢复库存
     * @param itemId 商品ID
     * @param num 数量
     * @return TaotaoResult
     */
    @Override
    public TaotaoResult restoreStock(Long itemId, Integer num) {
        // 使用Redisson公平锁
        RLock lock = redissonClient.getFairLock("seckill:stock:" + itemId);
        try {
            // 尝试获取锁，等待时间10秒，自动续期
            boolean locked = lock.tryLock(10, TimeUnit.SECONDS);
            if (!locked) {
                return TaotaoResult.build(400, "获取锁失败");
            }

            // 1. 从Redis中获取库存
            // TODO: 实现从Redis获取库存

            // 2. 恢复库存并更新到Redis
            // TODO: 实现恢复库存

            return TaotaoResult.ok();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return TaotaoResult.build(500, "恢复库存失败");
        } finally {
            // 释放锁
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }

    /**
     * 生成订单
     * @param userId 用户ID
     * @param itemId 商品ID
     * @param num 数量
     * @return TaotaoResult
     */
    @Override
    public TaotaoResult generateOrder(Long userId, Long itemId, Integer num) {
        // TODO: 实现生成订单逻辑
        return TaotaoResult.ok();
    }

    /**
     * 发送优惠券
     * @param userId 用户ID
     * @param itemId 商品ID
     * @return TaotaoResult
     */
    @Override
    public TaotaoResult sendCoupon(Long userId, Long itemId) {
        // TODO: 实现发送优惠券逻辑
        return TaotaoResult.ok();
    }

}