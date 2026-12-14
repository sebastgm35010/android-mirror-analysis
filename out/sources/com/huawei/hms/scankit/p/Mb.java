package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
public final class Mb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44110b;

    public int a() {
        return this.f44110b;
    }

    public int b() {
        return this.f44109a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Mb)) {
            return false;
        }
        Mb mb = (Mb) obj;
        return this.f44109a == mb.f44109a && this.f44110b == mb.f44110b;
    }

    public int hashCode() {
        return (this.f44109a * 32713) + this.f44110b;
    }

    public String toString() {
        return this.f44109a + "x" + this.f44110b;
    }
}
