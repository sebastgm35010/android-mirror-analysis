package org.apache.mina.util;

/* JADX INFO: loaded from: classes8.dex */
public abstract class LazyInitializer<V> {
    private V value;

    public V get() {
        if (this.value == null) {
            this.value = init();
        }
        return this.value;
    }

    public abstract V init();
}
