package com.google.android.libraries.navigation.internal.jp;

import com.google.android.libraries.navigation.internal.ya.an;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26923a;

    public c(String str) {
        this.f26923a = str;
    }

    public final an a() {
        return an.h(this.f26923a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return a().equals(((c) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
