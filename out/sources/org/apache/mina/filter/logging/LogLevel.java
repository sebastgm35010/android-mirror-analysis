package org.apache.mina.filter.logging;

/* JADX INFO: loaded from: classes8.dex */
public enum LogLevel {
    TRACE(5),
    DEBUG(4),
    INFO(3),
    WARN(2),
    ERROR(1),
    NONE(0);

    private int level;

    LogLevel(int i7) {
        this.level = i7;
    }

    public int getLevel() {
        return this.level;
    }
}
