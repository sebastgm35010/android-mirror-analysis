package com.google.android.libraries.navigation.internal.jc;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.google.android.libraries.navigation.internal.aco.fr;
import com.google.android.libraries.navigation.internal.acr.q;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class e implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f26790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f26791b;

    public e(h hVar, boolean z6) {
        this.f26790a = z6;
        this.f26791b = hVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        Intent intent;
        try {
            if (this.f26790a) {
                fr frVar = this.f26791b.f26803j;
                ar.q(frVar);
                intent = null;
                if ((frVar.f13890b & 2) != 0) {
                    q qVar = frVar.f13892d;
                    if (qVar == null) {
                        qVar = q.f14674a;
                    }
                    if ((qVar.f14676b & 1) != 0) {
                        com.google.android.libraries.navigation.internal.acr.f fVar = qVar.f14677c;
                        if (fVar == null) {
                            fVar = com.google.android.libraries.navigation.internal.acr.f.f14605a;
                        }
                        intent = com.google.android.libraries.navigation.internal.hs.a.a(fVar);
                    }
                }
                if (intent == null) {
                    intent = new Intent("android.intent.action.VIEW");
                    intent.setPackage("com.waze");
                }
            } else {
                intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.waze&referrer=utm_source%3Dgmm%26utm_campaign%3Dgmm_android"));
            }
            if (((an) this.f26791b.f26798e.a()).g()) {
                ((com.google.android.libraries.navigation.internal.cn.a) ((an) this.f26791b.f26798e.a()).c()).a();
            } else {
                this.f26791b.f26797d.startActivity(intent);
            }
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(this.f26791b.f26797d, this.f26791b.f26797d.getString(com.google.android.libraries.navigation.internal.je.b.f26853p), 0).show();
        }
    }
}
