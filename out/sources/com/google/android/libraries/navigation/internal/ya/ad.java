package com.google.android.libraries.navigation.internal.ya;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
final class ad extends v implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pattern f39430a;

    public ad(Pattern pattern) {
        ar.q(pattern);
        this.f39430a = pattern;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.v
    public final u a(CharSequence charSequence) {
        return new ac(this.f39430a.matcher(charSequence));
    }

    public final String toString() {
        return this.f39430a.toString();
    }
}
