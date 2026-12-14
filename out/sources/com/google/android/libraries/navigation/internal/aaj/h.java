package com.google.android.libraries.navigation.internal.aaj;

import com.google.common.net.HttpHeaders;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class h extends com.google.android.libraries.navigation.internal.c.q {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f7127n;

    public h(String str, com.google.android.libraries.navigation.internal.b.y yVar, String str2) {
        super(str, yVar, i.f7129b);
        this.f7127n = str2;
    }

    @Override // com.google.android.libraries.navigation.internal.b.t
    public final Map e() throws com.google.android.libraries.navigation.internal.b.a {
        HashMap map = new HashMap();
        map.put(HttpHeaders.USER_AGENT, this.f7127n);
        return map;
    }
}
