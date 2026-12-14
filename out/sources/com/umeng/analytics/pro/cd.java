package com.umeng.analytics.pro;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class cd implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f46179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f46180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f46181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f46182d;

    public cd(byte b7, boolean z6) {
        this.f46180b = b7;
        this.f46179a = false;
        this.f46181c = null;
        this.f46182d = z6;
    }

    public boolean a() {
        return this.f46179a;
    }

    public String b() {
        return this.f46181c;
    }

    public boolean c() {
        return this.f46180b == 12;
    }

    public boolean d() {
        byte b7 = this.f46180b;
        return b7 == 15 || b7 == 13 || b7 == 14;
    }

    public boolean e() {
        return this.f46182d;
    }

    public cd(byte b7) {
        this(b7, false);
    }

    public cd(byte b7, String str) {
        this.f46180b = b7;
        this.f46179a = true;
        this.f46181c = str;
        this.f46182d = false;
    }
}
