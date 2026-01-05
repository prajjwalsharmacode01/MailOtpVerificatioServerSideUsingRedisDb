package com.example.EmailVerification.RedisSystemC;

import org.springframework.stereotype.Service;

import redis.clients.jedis.Jedis;

@Service
public class RedisProxyClass {

	public static Jedis getConnetionObject() {
		Jedis jd = new Jedis("localhost", 7000);
		return jd;
	}

	public static String getConnctioKeyData(String key) {

		Jedis js = getConnetionObject();
		String ver =

				js.get(key);
		System.out.print(ver);
		return ver;

	}
}
