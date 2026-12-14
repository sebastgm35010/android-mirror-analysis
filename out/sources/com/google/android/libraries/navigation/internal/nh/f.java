package com.google.android.libraries.navigation.internal.nh;

import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ze.al;
import com.google.android.libraries.navigation.internal.ze.bc;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f29284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final al f29285c = new al();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f29283a = new d(null);

    public f(Executor executor) {
        this.f29284b = executor;
    }

    public final synchronized void a(final Object obj) {
        this.f29285c.a(new com.google.android.libraries.navigation.internal.ze.s() { // from class: com.google.android.libraries.navigation.internal.nh.e
            @Override // com.google.android.libraries.navigation.internal.ze.s
            public final bh a() {
                f fVar = this.f29281a;
                d dVar = fVar.f29283a;
                Object obj2 = obj;
                return !am.a(dVar.f(obj2), obj2) ? fVar.f29283a.e() : bc.f42320a;
            }
        }, this.f29284b);
    }
}
