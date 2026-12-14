package net.easyconn.carman.sdk_communication;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes8.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f57074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f57075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f57076c = System.currentTimeMillis();

    public int a() {
        return this.f57075b;
    }

    public int b() {
        return this.f57074a;
    }

    public int c(int i7) {
        if (i7 == 2) {
            this.f57075b = -95;
            return 0;
        }
        if (i7 != 4) {
            return -1;
        }
        this.f57075b = -93;
        return 0;
    }

    public int d(int i7) {
        this.f57074a = i7;
        return 0;
    }

    public String toString() {
        return super.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f57074a + " ,action:" + this.f57075b;
    }
}
