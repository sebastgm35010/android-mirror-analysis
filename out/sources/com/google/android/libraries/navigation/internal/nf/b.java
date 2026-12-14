package com.google.android.libraries.navigation.internal.nf;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29251a;

    public b(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f29251a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        try {
            return new JSONObject(((f) this.f29251a.a()).f29262a.toString());
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }
}
