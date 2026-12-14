package com.google.android.libraries.navigation.internal.xv;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.xt.at;
import com.google.android.libraries.navigation.internal.xt.au;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f39410a = new b();

    public static final a a(String str) {
        if (at.d(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS)) {
            return e(str);
        }
        return Trace.isEnabled() ? f.b(str) : f39410a;
    }

    public static a b(String str, com.google.android.libraries.navigation.internal.wo.b bVar) {
        if (at.d(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS)) {
            return e(str.concat(String.valueOf(bVar)));
        }
        return Trace.isEnabled() ? f.b(str.concat(String.valueOf(bVar))) : f39410a;
    }

    public static a c(String str, Enum r6) {
        if (at.d(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS)) {
            return e(str.concat(String.valueOf(r6.name())));
        }
        return Trace.isEnabled() ? f.b(str.concat(String.valueOf(r6.name()))) : f39410a;
    }

    public static a d(String str, Object obj) {
        if (obj instanceof e) {
            return b(str, ((e) obj).c());
        }
        return Trace.isEnabled() ? f.b(str.concat(obj.getClass().getSimpleName())) : f39410a;
    }

    public static a e(String str) {
        return new c(at.b(str, au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS));
    }
}
