package com.google.android.libraries.navigation.internal.cr;

import java.util.List;
import java.util.Objects;
import net.easyconn.carman.utils.Protocol;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acv.al f21606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.ak f21608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f21609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f21610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short f21611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f21612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f21613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f21614i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f21615j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f21616k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f21617l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f21618m;

    public final ax a() {
        int i7 = ~this.f21611f;
        if ((i7 & 9) == 0) {
            return new ax(this.f21606a, this.f21612g, this.f21607b, this.f21608c, this.f21609d, this.f21613h, this.f21614i, this.f21615j, this.f21616k, this.f21610e, this.f21617l, this.f21618m, null, i7 & 8182);
        }
        throw new IllegalStateException();
    }

    public final void b(float f7) {
        this.f21618m = f7;
        this.f21611f = (short) (this.f21611f | 2048);
    }

    public final void c(boolean z6) {
        this.f21613h = z6;
        this.f21611f = (short) (this.f21611f | 32);
    }

    public final void d(boolean z6) {
        this.f21612g = z6;
        this.f21611f = (short) (this.f21611f | 2);
    }

    public final void e(List list) {
        Objects.requireNonNull(list);
        this.f21616k = list;
        this.f21611f = (short) (this.f21611f | NTLMConstants.TARGET_INFORMATION_SUBBLOCK_SERVER_TYPE);
    }

    public final void f(List list) {
        Objects.requireNonNull(list);
        this.f21615j = list;
        this.f21611f = (short) (this.f21611f | Protocol.REQ_START_H264);
    }

    public final void g(List list) {
        Objects.requireNonNull(list);
        this.f21614i = list;
        this.f21611f = (short) (this.f21611f | 64);
    }

    public final void h(int i7) {
        this.f21617l = i7;
        this.f21611f = (short) (this.f21611f | 1024);
    }
}
