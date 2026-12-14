package com.google.android.libraries.navigation.internal.zh;

import com.google.android.libraries.navigation.internal.xs.h;
import com.google.android.libraries.navigation.internal.yg.ah;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.s;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f42428a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f42429b;

    static {
        ah.d("xRPC");
        new AtomicInteger();
    }

    public d(final b bVar) {
        Executor executor = bVar.f42424b;
        this.f42429b = executor;
        new h(new s() { // from class: com.google.android.libraries.navigation.internal.zh.c
            @Override // com.google.android.libraries.navigation.internal.ze.s
            public final bh a() {
                int i7 = d.f42428a;
                return ax.g((e6.b) bVar.f42425c.a());
            }
        }, executor);
        bVar.f42426d.i();
    }
}
