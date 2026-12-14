package com.google.android.libraries.navigation.internal.wn;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.gy.aj;
import com.google.android.libraries.navigation.internal.ig.bc;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements com.google.android.libraries.navigation.internal.gz.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e6.b f38782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f38783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f38784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f38785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f38786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final br f38787f;

    public x(e6.b bVar, com.google.android.libraries.navigation.internal.mb.b bVar2, Executor executor, m mVar, com.google.android.libraries.navigation.internal.aff.a aVar, Context context) {
        br brVarA;
        this.f38782a = bVar;
        this.f38783b = bVar2;
        this.f38784c = executor;
        this.f38785d = mVar;
        this.f38786e = aVar;
        try {
            final Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            brVarA = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.wn.u
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    return bundle.getString("com.google.android.libraries.navigation.service.usage_server_url_override");
                }
            });
        } catch (PackageManager.NameNotFoundException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1954)).p("Couldn't find NavSDK usage server override key from manifest.");
            brVarA = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.wn.v
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    return "";
                }
            });
        } catch (NullPointerException unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1955)).p("Couldn't load metadata config values.");
            brVarA = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.wn.v
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    return "";
                }
            });
        }
        this.f38787f = brVarA;
    }

    @Override // com.google.android.libraries.navigation.internal.gz.m
    public final com.google.android.libraries.navigation.internal.gz.l a(cy cyVar, aj ajVar, com.google.android.libraries.navigation.internal.gt.e eVar) {
        w wVar;
        String str = (String) this.f38787f.a();
        w wVar2 = w.PROD;
        if (wVar2.f38780e.equals(str)) {
            wVar = wVar2;
        } else {
            wVar = w.STAGING;
            if (!wVar.f38780e.equals(str)) {
                wVar = w.AUTOPUSH;
                if (!wVar.f38780e.equals(str)) {
                    wVar = w.EMPTY;
                }
            }
        }
        String str2 = wVar.f38781f;
        if (str2.isEmpty()) {
            str2 = ((bc) this.f38786e).a().f16705c;
        }
        if (str2.isEmpty()) {
            str2 = wVar2.f38781f;
        }
        return new t(cyVar, str2, this.f38782a, ajVar, this.f38785d, this.f38783b, this.f38784c);
    }
}
