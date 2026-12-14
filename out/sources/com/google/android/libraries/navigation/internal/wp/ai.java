package com.google.android.libraries.navigation.internal.wp;

import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.xt.ak;
import java.util.concurrent.Executor;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class ai {

    final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final com.google.android.libraries.navigation.internal.ye.j f38817a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.wp.ai$a");
    }

    public static final void b(final Level level, Executor executor, @Nullable final Throwable th, final String str, final Object... objArr) {
        executor.execute(ak.e(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wp.ah
            @Override // java.lang.Runnable
            public final void run() {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) ai.a.f38817a.d(level).g(th)).F(1957)).B(str, objArr);
            }
        }));
    }

    public final void a(Level level, Executor executor, String str, Object... objArr) {
        b(level, executor, null, str, objArr);
    }
}
