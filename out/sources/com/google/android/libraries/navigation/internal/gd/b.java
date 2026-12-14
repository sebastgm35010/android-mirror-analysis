package com.google.android.libraries.navigation.internal.gd;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.nk.e;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f24793a = 12800000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile a f24794b = new a();

    public static boolean a() {
        if (e.b("GcoreUtil.isFirstPartyApiAvailableAtOrAboveVersion") == null) {
            return false;
        }
        Trace.endSection();
        return false;
    }
}
