package org.apache.mina.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes8.dex */
public class ExpiringMap<K, V> implements Map<K, V> {
    public static final int DEFAULT_EXPIRATION_INTERVAL = 1;
    public static final int DEFAULT_TIME_TO_LIVE = 60;
    private static volatile int expirerCount = 1;
    private final ConcurrentHashMap<K, ExpiringMap<K, V>.ExpiringObject> delegate;
    private final CopyOnWriteArrayList<ExpirationListener<V>> expirationListeners;
    private final ExpiringMap<K, V>.Expirer expirer;

    public class Expirer implements Runnable {
        private long expirationIntervalMillis;
        private final Thread expirerThread;
        private long timeToLiveMillis;
        private final ReadWriteLock stateLock = new ReentrantReadWriteLock();
        private boolean running = false;

        public Expirer() {
            Thread thread = new Thread(this, "ExpiringMapExpirer-" + ExpiringMap.access$008());
            this.expirerThread = thread;
            thread.setDaemon(true);
        }

        private void processExpires() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (V v6 : ExpiringMap.this.delegate.values()) {
                if (this.timeToLiveMillis > 0 && jCurrentTimeMillis - v6.getLastAccessTime() >= this.timeToLiveMillis) {
                    ExpiringMap.this.delegate.remove(v6.getKey());
                    Iterator it = ExpiringMap.this.expirationListeners.iterator();
                    while (it.hasNext()) {
                        ((ExpirationListener) it.next()).expired(v6.getValue());
                    }
                }
            }
        }

        public int getExpirationInterval() {
            this.stateLock.readLock().lock();
            try {
                return ((int) this.expirationIntervalMillis) / 1000;
            } finally {
                this.stateLock.readLock().unlock();
            }
        }

        public int getTimeToLive() {
            this.stateLock.readLock().lock();
            try {
                return ((int) this.timeToLiveMillis) / 1000;
            } finally {
                this.stateLock.readLock().unlock();
            }
        }

        public boolean isRunning() {
            this.stateLock.readLock().lock();
            try {
                return this.running;
            } finally {
                this.stateLock.readLock().unlock();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            while (this.running) {
                processExpires();
                try {
                    Thread.sleep(this.expirationIntervalMillis);
                } catch (InterruptedException unused) {
                }
            }
        }

        public void setExpirationInterval(long j7) {
            this.stateLock.writeLock().lock();
            try {
                this.expirationIntervalMillis = j7 * 1000;
            } finally {
                this.stateLock.writeLock().unlock();
            }
        }

        public void setTimeToLive(long j7) {
            this.stateLock.writeLock().lock();
            try {
                this.timeToLiveMillis = j7 * 1000;
            } finally {
                this.stateLock.writeLock().unlock();
            }
        }

        public void startExpiring() {
            this.stateLock.writeLock().lock();
            try {
                if (!this.running) {
                    this.running = true;
                    this.expirerThread.start();
                }
            } finally {
                this.stateLock.writeLock().unlock();
            }
        }

        public void startExpiringIfNotStarted() {
            this.stateLock.readLock().lock();
            try {
                if (this.running) {
                    this.stateLock.readLock().unlock();
                    return;
                }
                this.stateLock.readLock().unlock();
                this.stateLock.writeLock().lock();
                try {
                    if (!this.running) {
                        this.running = true;
                        this.expirerThread.start();
                    }
                } finally {
                    this.stateLock.writeLock().unlock();
                }
            } catch (Throwable th) {
                this.stateLock.readLock().unlock();
                throw th;
            }
        }

        public void stopExpiring() {
            this.stateLock.writeLock().lock();
            try {
                if (this.running) {
                    this.running = false;
                    this.expirerThread.interrupt();
                }
            } finally {
                this.stateLock.writeLock().unlock();
            }
        }
    }

    private class ExpiringObject {
        private K key;
        private long lastAccessTime;
        private final ReadWriteLock lastAccessTimeLock = new ReentrantReadWriteLock();
        private V value;

        ExpiringObject(K k7, V v6, long j7) {
            if (v6 == null) {
                throw new IllegalArgumentException("An expiring object cannot be null.");
            }
            this.key = k7;
            this.value = v6;
            this.lastAccessTime = j7;
        }

        public boolean equals(Object obj) {
            return this.value.equals(obj);
        }

        public K getKey() {
            return this.key;
        }

        public long getLastAccessTime() {
            this.lastAccessTimeLock.readLock().lock();
            try {
                return this.lastAccessTime;
            } finally {
                this.lastAccessTimeLock.readLock().unlock();
            }
        }

        public V getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public void setLastAccessTime(long j7) {
            this.lastAccessTimeLock.writeLock().lock();
            try {
                this.lastAccessTime = j7;
            } finally {
                this.lastAccessTimeLock.writeLock().unlock();
            }
        }
    }

    public ExpiringMap() {
        this(60, 1);
    }

    static /* synthetic */ int access$008() {
        int i7 = expirerCount;
        expirerCount = i7 + 1;
        return i7;
    }

    public void addExpirationListener(ExpirationListener<V> expirationListener) {
        this.expirationListeners.add(expirationListener);
    }

    @Override // java.util.Map
    public void clear() {
        this.delegate.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.delegate.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.delegate.containsValue(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.delegate.equals(obj);
    }

    @Override // java.util.Map
    public V get(Object obj) {
        ExpiringMap<K, V>.ExpiringObject expiringObject = this.delegate.get(obj);
        if (expiringObject == null) {
            return null;
        }
        expiringObject.setLastAccessTime(System.currentTimeMillis());
        return expiringObject.getValue();
    }

    public int getExpirationInterval() {
        return this.expirer.getExpirationInterval();
    }

    public ExpiringMap<K, V>.Expirer getExpirer() {
        return this.expirer;
    }

    public int getTimeToLive() {
        return this.expirer.getTimeToLive();
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.delegate.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.delegate.isEmpty();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return this.delegate.keySet();
    }

    @Override // java.util.Map
    public V put(K k7, V v6) {
        ExpiringMap<K, V>.ExpiringObject expiringObjectPut = this.delegate.put(k7, new ExpiringObject(k7, v6, System.currentTimeMillis()));
        if (expiringObjectPut == null) {
            return null;
        }
        return expiringObjectPut.getValue();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        ExpiringMap<K, V>.ExpiringObject expiringObjectRemove = this.delegate.remove(obj);
        if (expiringObjectRemove == null) {
            return null;
        }
        return expiringObjectRemove.getValue();
    }

    public void removeExpirationListener(ExpirationListener<V> expirationListener) {
        this.expirationListeners.remove(expirationListener);
    }

    public void setExpirationInterval(int i7) {
        this.expirer.setExpirationInterval(i7);
    }

    public void setTimeToLive(int i7) {
        this.expirer.setTimeToLive(i7);
    }

    @Override // java.util.Map
    public int size() {
        return this.delegate.size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        throw new UnsupportedOperationException();
    }

    public ExpiringMap(int i7) {
        this(i7, 1);
    }

    public ExpiringMap(int i7, int i8) {
        this(new ConcurrentHashMap(), new CopyOnWriteArrayList(), i7, i8);
    }

    private ExpiringMap(ConcurrentHashMap<K, ExpiringMap<K, V>.ExpiringObject> concurrentHashMap, CopyOnWriteArrayList<ExpirationListener<V>> copyOnWriteArrayList, int i7, int i8) {
        this.delegate = concurrentHashMap;
        this.expirationListeners = copyOnWriteArrayList;
        ExpiringMap<K, V>.Expirer expirer = new Expirer();
        this.expirer = expirer;
        expirer.setTimeToLive(i7);
        expirer.setExpirationInterval(i8);
    }
}
