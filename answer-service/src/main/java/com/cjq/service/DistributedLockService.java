package com.cjq.service;

public interface DistributedLockService {
    // 尝试加锁：非阻塞，拿不到立即返回 false；成功则看门狗自动续期
    boolean tryLock(String key);
    // 释放锁：非阻塞，立即返回 true 或 false
    boolean unlock(String key);
}
