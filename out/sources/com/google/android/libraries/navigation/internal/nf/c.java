package com.google.android.libraries.navigation.internal.nf;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29252a;

    public c(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f29252a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        try {
            return new JSONObject(((h) this.f29252a.a()).f29265a.toString());
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }
}
