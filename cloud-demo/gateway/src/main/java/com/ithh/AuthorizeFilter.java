package com.ithh;

import com.netflix.ribbon.proxy.annotation.Http;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class AuthorizeFilter implements GlobalFilter, Ordered {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        //1.获取请求参数
        ServerHttpRequest request = exchange.getRequest();
        //2.获取参数中的authorization参数
        //authorization=admin
        MultiValueMap<String, String> queryParams = request.getQueryParams();
        //3.判断参数是否等于 admin
        String authorization = queryParams.getFirst("authorization");
        //4.是，放行
        if("admin".equals(authorization)){
           return chain.filter(exchange);
        }
        //5.1否，设置状态码
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        //5.2拦截
      return   exchange.getResponse().setComplete();

    }

    @Override
    public int getOrder() {
        return -1;
    }
}
