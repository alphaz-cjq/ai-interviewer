package com.cjq.service.impl;

import com.cjq.service.DistributedLockService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class DistributedLockServiceImp implements DistributedLockService {
    private final RedissonClient redissonClient;

    //尝试获取锁
    @Override
    public boolean tryLock(String key) {
        RLock lock = redissonClient.getLock(key);
        // tryLock() 无参：立即尝试拿锁，拿不到返回 false；不传 leaseTime → 开启看门狗
        return lock.tryLock();
    }

    //释放锁（把门锁打开也就是删掉Redis里的Key），必须验证身份
    //用lua脚本原子释放
    @Override
    public boolean unlock(String key) {
        RLock lock = redissonClient.getLock(key);
        // 只有当前线程持有锁时才释放，避免锁已过期还去 unlock 抛异常
        if (lock.isHeldByCurrentThread()){
            lock.unlock();
        }
        return true;
    }
}
