package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes7.dex */
public class ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f46237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f46238c;

    public ck() {
        this("", (byte) 0, (short) 0);
    }

    public boolean a(ck ckVar) {
        return this.f46237b == ckVar.f46237b && this.f46238c == ckVar.f46238c;
    }

    public String toString() {
        return "<TField name:'" + this.f46236a + "' type:" + ((int) this.f46237b) + " field-id:" + ((int) this.f46238c) + ">";
    }

    public ck(String str, byte b7, short s6) {
        this.f46236a = str;
        this.f46237b = b7;
        this.f46238c = s6;
    }
}
