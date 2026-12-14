package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ho {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f6924d = "ho";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aad.a f6925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aad.z f6926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final Map f6927c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final gi f6928e;

    public ho(@NonNull gi giVar, @NonNull com.google.android.libraries.navigation.internal.aad.a aVar, @NonNull com.google.android.libraries.navigation.internal.aad.z zVar) {
        this.f6928e = giVar;
        this.f6925a = aVar;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "threadChecker");
        this.f6926b = zVar;
        this.f6927c = new HashMap();
    }

    @UiThread
    public final void a(@Nullable String str) {
        this.f6926b.a();
        if (c(str)) {
            this.f6928e.b(com.google.android.libraries.navigation.internal.aeg.d.STREETVIEW_CREATE_DYNAMIC, null, null);
            com.google.android.libraries.navigation.internal.aad.p.f(f6924d, 3);
        } else {
            com.google.android.libraries.navigation.internal.aad.p.f(f6924d, 3);
        }
        b();
    }

    @VisibleForTesting
    final void b() {
        Iterator it = this.f6927c.keySet().iterator();
        while (it.hasNext()) {
            if (c((String) it.next())) {
                it.remove();
            }
        }
    }

    @VisibleForTesting
    final boolean c(@Nullable String str) {
        if (str == null) {
            return true;
        }
        Map map = this.f6927c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l6 = (Long) map.get(str);
        return l6 == null || jCurrentTimeMillis - l6.longValue() > 5000;
    }
}
