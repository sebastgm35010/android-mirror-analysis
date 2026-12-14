package com.google.android.libraries.navigation.internal.nf;

import com.google.android.libraries.navigation.internal.ye.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j f29264b = j.e("com.google.android.libraries.navigation.internal.nf.h");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f29265a;

    public h(com.google.android.libraries.navigation.internal.aei.a aVar) {
        JSONObject jSONObject;
        if ((((com.google.android.libraries.navigation.internal.na.i) aVar.a()).a().f29180b & 1) != 0) {
            com.google.android.libraries.navigation.internal.na.h hVar = ((com.google.android.libraries.navigation.internal.na.i) aVar.a()).a().f29181c;
            String str = (hVar == null ? com.google.android.libraries.navigation.internal.na.h.f29185a : hVar).f29191f;
            if (str.isEmpty()) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(str);
                } catch (JSONException e7) {
                    ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f29264b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F(771)).s("Cronet StaleDNS settings in NetworkParameters is invalid JSON string: %s", str);
                    jSONObject = new JSONObject();
                }
            }
        } else {
            jSONObject = new JSONObject();
        }
        this.f29265a = jSONObject;
    }
}
