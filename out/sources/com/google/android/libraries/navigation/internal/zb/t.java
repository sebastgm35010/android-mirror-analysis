package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.ya.am;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes4.dex */
final class t implements GenericArrayType, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Type f42260a;

    public t(Type type) {
        this.f42260a = w.f42265e.d(type);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return am.a(this.f42260a, ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f42260a;
    }

    public final int hashCode() {
        return this.f42260a.hashCode();
    }

    public final String toString() {
        return String.valueOf(ad.b(this.f42260a)).concat(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
    }
}
