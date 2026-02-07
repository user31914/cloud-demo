package com.ithh.order.service;
import com.ithh.feign.clients.UserClient;
import com.ithh.feign.pojo.User;
import com.ithh.order.mapper.OrderMapper;
import com.ithh.order.pojo.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private UserClient userClient;
//    @Autowired
//    private RestTemplate restTemplate;


//使用RestTemplate
//    public Order queryOrderById(Long orderId) {
//        // 1.查询订单
//        Order order = orderMapper.findById(orderId);
//        //2.利用RestTemplate发起http请求
//        String url = "http://userservice/user/"+order.getUserId();
//        User user = restTemplate.getForObject(url, User.class);
//        //3.封装user对象
//        order.setUser(user);
//        // 4.返回
//        return order;
//    }
    public Order queryOrderById(Long orderId) {
        // 1.查询订单
        Order order = orderMapper.findById(orderId);
        //2.利用Feign远程调用
        User user = userClient.findById(order.getUserId());
        //3.封装user对象
        order.setUser(user);
        // 4.返回
        return order;
    }
}
