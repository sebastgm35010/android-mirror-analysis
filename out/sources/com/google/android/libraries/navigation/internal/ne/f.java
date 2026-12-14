package com.google.android.libraries.navigation.internal.ne;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import androidx.core.os.ConfigurationCompat;
import com.google.android.libraries.navigation.internal.nh.ac;
import com.google.android.libraries.navigation.internal.nh.m;
import com.google.android.libraries.navigation.internal.ya.br;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BroadcastReceiver f29241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ac f29242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f29243c;

    @SuppressLint({"UnprotectedReceiver"})
    public f(final Context context) {
        this.f29243c = context;
        final ac acVar = new ac(new br() { // from class: com.google.android.libraries.navigation.internal.ne.b
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return f.d(context);
            }
        });
        this.f29242b = acVar;
        this.f29241a = new e(acVar);
        acVar.f29275a.l(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ne.c
            @Override // java.lang.Runnable
            public final void run() {
                if (acVar.f29275a.t() == 0) {
                    Context context2 = context;
                    f fVar = this.f29234a;
                    context2.registerReceiver(fVar.f29241a, new IntentFilter("android.intent.action.LOCALE_CHANGED"));
                }
            }
        });
        acVar.f29275a.m(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ne.d
            @Override // java.lang.Runnable
            public final void run() {
                if (acVar.f29275a.t() == 0) {
                    context.unregisterReceiver(this.f29237a.f29241a);
                }
            }
        });
    }

    public static Locale d(Context context) {
        Locale locale = ConfigurationCompat.getLocales(context.getResources().getConfiguration()).get(0);
        return locale == null ? Locale.getDefault() : locale;
    }

    @Override // com.google.android.libraries.navigation.internal.ne.a
    public final m a() {
        return this.f29242b.f29275a;
    }

    @Override // com.google.android.libraries.navigation.internal.ne.a
    public final Locale b() {
        return d(this.f29243c);
    }

    @Override // com.google.android.libraries.navigation.internal.ne.a
    public final Locale c() {
        return Locale.getDefault();
    }
}
