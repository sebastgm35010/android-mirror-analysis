package com.google.android.libraries.navigation.internal.nf;

import com.google.android.libraries.navigation.internal.ye.j;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j f29261b = j.e("com.google.android.libraries.navigation.internal.nf.f");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f29262a;

    public f(com.google.android.libraries.navigation.internal.aei.a aVar) {
        JSONObject jSONObject;
        if ((((com.google.android.libraries.navigation.internal.na.i) aVar.a()).a().f29180b & 1) != 0) {
            com.google.android.libraries.navigation.internal.na.h hVar = ((com.google.android.libraries.navigation.internal.na.i) aVar.a()).a().f29181c;
            String str = (hVar == null ? com.google.android.libraries.navigation.internal.na.h.f29185a : hVar).f29190e;
            jSONObject = null;
            if (!str.isEmpty()) {
                try {
                    jSONObject = new JSONObject(str);
                } catch (JSONException e7) {
                    ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f29261b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F(770)).s("QUIC connection settings in networkParameters is invalid JSON string: %s", str);
                }
            }
            jSONObject = jSONObject == null ? new JSONObject() : jSONObject;
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("idle_connection_timeout_seconds", 300);
                jSONObject2.put("migrate_sessions_on_network_change_v2", true);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!jSONObject.has(next)) {
                        jSONObject.put(next, jSONObject2.get(next));
                    }
                }
            } catch (JSONException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) j.f40274b.F((char) 769)).p("Failed to create default QUIC settings, using empty");
            }
        } else {
            jSONObject = new JSONObject();
        }
        this.f29262a = jSONObject;
    }
}
