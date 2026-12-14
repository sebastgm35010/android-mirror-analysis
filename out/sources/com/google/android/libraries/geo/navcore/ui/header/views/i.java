package com.google.android.libraries.geo.navcore.ui.header.views;

import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final float f5486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ap f5487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ap f5488c;

    public i() {
        ar.a(true);
        this.f5486a = 1.4f;
        this.f5487b = null;
        this.f5488c = null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            float f7 = ((i) obj).f5486a;
            if (am.a(null, null) && am.a(null, null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(1.4f), null, null});
    }
}
