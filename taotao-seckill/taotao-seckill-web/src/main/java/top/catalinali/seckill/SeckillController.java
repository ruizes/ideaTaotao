package top.catalinali.seckill;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import top.catalinali.common.pojo.TaotaoResult;

/**
 * 秒杀控制器
 * @author catalina
 * @since 2025-11-07
 */
@Controller
@RequestMapping("/seckill")
public class SeckillController {

    @Autowired
    private SeckillService seckillService;

    /**
     * 秒杀商品
     * @param userId 用户ID
     * @param itemId 商品ID
     * @param num 数量
     * @return TaotaoResult
     */
    @RequestMapping(value = "/item", method = RequestMethod.POST)
    @ResponseBody
    public TaotaoResult seckillItem(@RequestParam Long userId, @RequestParam Long itemId, @RequestParam Integer num) {
        try {
            TaotaoResult result = seckillService.seckillItem(userId, itemId, num);
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return TaotaoResult.build(500, "秒杀失败");
        }
    }

    /**
     * 预减库存
     * @param itemId 商品ID
     * @param num 数量
     * @return TaotaoResult
     */
    @RequestMapping(value = "/preDeductStock", method = RequestMethod.POST)
    @ResponseBody
    public TaotaoResult preDeductStock(@RequestParam Long itemId, @RequestParam Integer num) {
        try {
            TaotaoResult result = seckillService.preDeductStock(itemId, num);
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return TaotaoResult.build(500, "预减库存失败");
        }
    }

    /**
     * 恢复库存
     * @param itemId 商品ID
     * @param num 数量
     * @return TaotaoResult
     */
    @RequestMapping(value = "/restoreStock", method = RequestMethod.POST)
    @ResponseBody
    public TaotaoResult restoreStock(@RequestParam Long itemId, @RequestParam Integer num) {
        try {
            TaotaoResult result = seckillService.restoreStock(itemId, num);
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return TaotaoResult.build(500, "恢复库存失败");
        }
    }

    /**
     * 生成订单
     * @param userId 用户ID
     * @param itemId 商品ID
     * @param num 数量
     * @return TaotaoResult
     */
    @RequestMapping(value = "/generateOrder", method = RequestMethod.POST)
    @ResponseBody
    public TaotaoResult generateOrder(@RequestParam Long userId, @RequestParam Long itemId, @RequestParam Integer num) {
        try {
            TaotaoResult result = seckillService.generateOrder(userId, itemId, num);
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return TaotaoResult.build(500, "生成订单失败");
        }
    }

    /**
     * 发送优惠券
     * @param userId 用户ID
     * @param itemId 商品ID
     * @return TaotaoResult
     */
    @RequestMapping(value = "/sendCoupon", method = RequestMethod.POST)
    @ResponseBody
    public TaotaoResult sendCoupon(@RequestParam Long userId, @RequestParam Long itemId) {
        try {
            TaotaoResult result = seckillService.sendCoupon(userId, itemId);
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return TaotaoResult.build(500, "发送优惠券失败");
        }
    }

}