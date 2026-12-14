package com.google.android.libraries.navigation.internal.hw;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuffer f26073b;

    public b(Context context) {
        Resources resources = context.getResources();
        resources.getString(com.google.android.libraries.navigation.internal.f.h.f24283c);
        this.f26072a = resources.getString(com.google.android.libraries.navigation.internal.f.h.f24284d);
        this.f26073b = new StringBuffer();
    }

    public final void a(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        StringBuffer stringBuffer = this.f26073b;
        if (stringBuffer.length() != 0) {
            stringBuffer.append(this.f26072a);
        }
        this.f26073b.append(charSequence);
    }

    public final String toString() {
        return this.f26073b.toString();
    }
}
