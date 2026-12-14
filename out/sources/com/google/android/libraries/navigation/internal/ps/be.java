package com.google.android.libraries.navigation.internal.ps;

import androidx.core.view.InputDeviceCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f32510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32511c;

    public be(long j7) {
        this.f32509a = (int) ((-256) & j7);
        this.f32510b = (byte) (255 & j7);
        this.f32511c = (int) (j7 >> 32);
    }

    public final long a() {
        return ((long) ((this.f32509a & InputDeviceCompat.SOURCE_ANY) | (this.f32510b & 255))) | (((long) this.f32511c) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof be) && a() == ((be) obj).a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(a())});
    }

    public be() {
        this(0L);
    }
}
