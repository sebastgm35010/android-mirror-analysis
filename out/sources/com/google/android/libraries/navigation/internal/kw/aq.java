package com.google.android.libraries.navigation.internal.kw;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public volatile Object f27993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public volatile ao f27994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f27995c;

    public aq(@NonNull Looper looper, @NonNull Object obj, @NonNull String str) {
        this.f27995c = new com.google.android.libraries.navigation.internal.le.a(looper);
        com.google.android.libraries.navigation.internal.kz.ba.k(obj, "Listener must not be null");
        this.f27993a = obj;
        com.google.android.libraries.navigation.internal.kz.ba.h(str);
        this.f27994b = new ao(obj, str);
    }

    public final void a() {
        this.f27993a = null;
        this.f27994b = null;
    }

    public final void b(final ap apVar) {
        this.f27995c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.kw.an
            @Override // java.lang.Runnable
            public final void run() {
                ap apVar2 = apVar;
                Object obj = this.f27989a.f27993a;
                if (obj == null) {
                    return;
                }
                apVar2.a(obj);
            }
        });
    }
}
