package com.shop.doudian.util;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component
public class DoudianApiUtil {

    private final OkHttpClient httpClient = new OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build();

    @Value("${doudian.appKey}")
    private String appKey;

    @Value("${doudian.appSecret}")
    private String appSecret;

    @Value("${doudian.apiUrl}")
    private String apiUrl;

    private final StringRedisTemplate redisTemplate;

    private static final String ACCESS_TOKEN_KEY = "doudian:access_token";

    public DoudianApiUtil(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public String getAccessToken() {
        String token = redisTemplate.opsForValue().get(ACCESS_TOKEN_KEY);
        if (token != null && !token.isEmpty()) {
            return token;
        }
        return refreshAccessToken();
    }

    public String refreshAccessToken() {
        try {
            Map<String, String> params = new HashMap<>();
            params.put("app_key", appKey);
            params.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
            params.put("sign_method", "md5");
            params.put("v", "1.0");
            params.put("method", "token.create");
            params.put("grant_type", "client_credentials");

            String sign = generateSign(params);
            params.put("sign", sign);

            String url = apiUrl + "/token/create";
            String response = doPost(url, params);

            JSONObject json = JSONUtil.parseObj(response);
            if (json.getInt("code") == 0) {
                String accessToken = json.getStr("data");
                redisTemplate.opsForValue().set(ACCESS_TOKEN_KEY, accessToken, 2, TimeUnit.HOURS);
                log.info("获取AccessToken成功");
                return accessToken;
            } else {
                log.error("获取AccessToken失败: {}", json.getStr("msg"));
                throw new RuntimeException("获取AccessToken失败: " + json.getStr("msg"));
            }
        } catch (Exception e) {
            log.error("获取AccessToken异常", e);
            throw new RuntimeException("获取AccessToken异常", e);
        }
    }

    public JSONObject queryOrders(String startDate, String endDate) {
        try {
            String accessToken = getAccessToken();
            Map<String, String> params = new HashMap<>();
            params.put("app_key", appKey);
            params.put("access_token", accessToken);
            params.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
            params.put("sign_method", "md5");
            params.put("v", "1.0");
            params.put("method", "order.search");
            params.put("start_time", startDate);
            params.put("end_time", endDate);

            String sign = generateSign(params);
            params.put("sign", sign);

            String url = apiUrl + "/order/search";
            String response = doPost(url, params);
            return JSONUtil.parseObj(response);
        } catch (Exception e) {
            log.error("查询订单异常", e);
            throw new RuntimeException("查询订单异常", e);
        }
    }

    public JSONObject queryAdData() {
        try {
            String accessToken = getAccessToken();
            Map<String, String> params = new HashMap<>();
            params.put("app_key", appKey);
            params.put("access_token", accessToken);
            params.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
            params.put("sign_method", "md5");
            params.put("v", "1.0");
            params.put("method", "kuaichuan.data.get");

            String sign = generateSign(params);
            params.put("sign", sign);

            String url = apiUrl + "/kuaichuan/data/get";
            String response = doPost(url, params);
            return JSONUtil.parseObj(response);
        } catch (Exception e) {
            log.error("查询广告数据异常", e);
            throw new RuntimeException("查询广告数据异常", e);
        }
    }

    private String generateSign(Map<String, String> params) {
        List<String> keys = new ArrayList<>(params.keySet());
        Collections.sort(keys);

        StringBuilder sb = new StringBuilder();
        sb.append(appSecret);
        for (String key : keys) {
            sb.append(key).append(params.get(key));
        }
        sb.append(appSecret);

        return SecureUtil.md5(sb.toString()).toUpperCase();
    }

    private String doPost(String url, Map<String, String> params) throws Exception {
        FormBody.Builder formBuilder = new FormBody.Builder();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            formBuilder.add(entry.getKey(), entry.getValue());
        }

        Request request = new Request.Builder()
                .url(url)
                .post(formBuilder.build())
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new RuntimeException("HTTP请求失败: " + response.code());
            }
            return response.body() != null ? response.body().string() : "";
        }
    }

}