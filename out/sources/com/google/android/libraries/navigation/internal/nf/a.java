package com.google.android.libraries.navigation.internal.nf;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ye.j;
import com.google.android.libraries.navigation.internal.zi.k;
import com.google.common.primitives.SignedBytes;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29250f;

    public a(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5, com.google.android.libraries.navigation.internal.aff.a aVar6) {
        this.f29245a = aVar;
        this.f29246b = aVar2;
        this.f29247c = aVar3;
        this.f29248d = aVar4;
        this.f29249e = aVar5;
        this.f29250f = aVar6;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) this.f29245a.a();
        an anVar = (an) this.f29246b.a();
        d dVarA = ((e) this.f29247c).a();
        com.google.android.libraries.navigation.internal.na.i iVar = (com.google.android.libraries.navigation.internal.na.i) this.f29248d.a();
        Map mapA = ((com.google.android.libraries.navigation.internal.ael.i) this.f29249e).a();
        ((com.google.android.libraries.navigation.internal.na.d) this.f29250f.a()).f29183a.a();
        com.google.android.libraries.navigation.internal.zi.a aVar = new com.google.android.libraries.navigation.internal.zi.a();
        aVar.f42432c = true;
        aVar.f42435f = (byte) (((byte) (aVar.f42435f | 1)) | 2);
        aVar.c(false);
        aVar.f42435f = (byte) (aVar.f42435f | 8);
        aVar.d(false);
        aVar.b(1000);
        aVar.f42435f = (byte) (aVar.f42435f | SignedBytes.MAX_POWER_OF_TWO);
        aVar.e(20);
        aVar.f42430a = (Context) anVar.e(context);
        aVar.f42434e = dVarA;
        aVar.d(true);
        aVar.c(true);
        aVar.f42431b = "cronet-cache-" + context.getPackageName().hashCode();
        aVar.b(1048576);
        com.google.android.libraries.navigation.internal.na.h hVar = iVar.a().f29181c;
        if (hVar == null) {
            hVar = com.google.android.libraries.navigation.internal.na.h.f29185a;
        }
        if ((hVar.f29187b & 2) != 0) {
            com.google.android.libraries.navigation.internal.na.h hVar2 = iVar.a().f29181c;
            if (hVar2 == null) {
                hVar2 = com.google.android.libraries.navigation.internal.na.h.f29185a;
            }
            aVar.e(hVar2.f29189d);
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : mapA.entrySet()) {
            String str = (String) entry.getKey();
            try {
                jSONObject.put(str, entry.getValue());
            } catch (JSONException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) j.f40274b.F((char) 765)).s("Exception trying to set experimental Cronet option: %s", str);
            }
        }
        if (jSONObject.length() > 0) {
            aVar.f42433d = jSONObject.toString();
        }
        k kVarA = aVar.a();
        com.google.android.libraries.navigation.internal.zi.b bVar = (com.google.android.libraries.navigation.internal.zi.b) kVarA;
        if (bVar.f42441b) {
            ar.l(bVar.f42440a != null, "Must specify cache storage path.");
        }
        return kVarA;
    }
}
