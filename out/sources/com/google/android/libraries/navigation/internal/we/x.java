package com.google.android.libraries.navigation.internal.we;

import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final br f38232a = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.we.w
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            return String.format("NAVSDK_SESSION_%s", UUID.randomUUID());
        }
    });

    public final String a() {
        return (String) this.f38232a.a();
    }
}
