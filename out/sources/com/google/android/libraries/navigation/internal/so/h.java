package com.google.android.libraries.navigation.internal.so;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import com.google.android.libraries.navigation.internal.en.u;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.nh.t;
import com.google.android.libraries.navigation.internal.sn.s;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class h implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f35969a;

    public h(k kVar) {
        this.f35969a = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        CharSequence charSequenceY;
        Drawable drawableA;
        CharSequence charSequenceSubSequence;
        s sVar = (s) mVar.c();
        if (sVar == null) {
            p pVar = this.f35969a.f35974c;
            ar.q(pVar);
            pVar.a();
            return;
        }
        k kVar = this.f35969a;
        if (kVar.f35978g) {
            return;
        }
        final p pVar2 = kVar.f35974c;
        ar.q(pVar2);
        Context applicationContext = pVar2.f35999d.getApplicationContext();
        com.google.android.libraries.navigation.internal.ua.d dVarA = pVar2.f36002g.a(applicationContext, sVar, new com.google.android.libraries.navigation.internal.ua.d.a() { // from class: com.google.android.libraries.navigation.internal.so.n
            @Override // com.google.android.libraries.navigation.internal.ua.d.a
            public final int a() {
                return pVar2.f36010o;
            }
        }, true);
        if (dVarA == null) {
            pVar2.a();
            return;
        }
        dVarA.b();
        CharSequence charSequenceX = dVarA.x();
        if (charSequenceX == null) {
            pVar2.a();
            return;
        }
        NotificationCompat.Builder visibility = new NotificationCompat.Builder(pVar2.f35999d.getApplicationContext()).setContentTitle(charSequenceX).setSmallIcon(com.google.android.libraries.navigation.internal.ef.c.f23754m).setVisibility(1);
        Intent intent = pVar2.f36009n.f35966c;
        Bitmap bitmapB = null;
        NotificationCompat.Builder localOnly = visibility.setContentIntent(intent != null ? PendingIntent.getActivity(pVar2.f35999d, 0, intent, p.f35997b) : null).setVibrate(p.f35998c).setPriority(1).setLocalOnly(true);
        if (dVarA.y() != null) {
            charSequenceY = dVarA.y();
            if (charSequenceY == null) {
                charSequenceSubSequence = null;
            } else {
                int iIndexOf = TextUtils.indexOf(charSequenceY, '\n');
                charSequenceSubSequence = iIndexOf < 0 ? charSequenceY : charSequenceY.subSequence(0, iIndexOf);
            }
            localOnly.setContentText(charSequenceSubSequence).setStyle(new NotificationCompat.BigTextStyle().bigText(charSequenceY));
        } else {
            charSequenceY = null;
        }
        if (dVarA instanceof com.google.android.libraries.navigation.internal.ua.a) {
            com.google.android.libraries.navigation.internal.ua.a aVar = (com.google.android.libraries.navigation.internal.ua.a) dVarA;
            com.google.android.libraries.navigation.internal.ua.d.b bVarE = aVar.e();
            com.google.android.libraries.navigation.internal.ua.d.b bVarO = aVar.o();
            if (bVarE != null && bVarO != null) {
                localOnly.addAction(com.google.android.libraries.navigation.internal.f.d.f24238h, bVarO.i().b(applicationContext).toString(), pVar2.f36005j);
                localOnly.addAction(com.google.android.libraries.navigation.internal.f.d.f24236f, bVarE.i().b(applicationContext).toString(), pVar2.f36004i);
            }
        }
        ah ahVarK = dVarA.k();
        if (ahVarK != null && (drawableA = ahVarK.a(applicationContext)) != null) {
            int iE = com.google.android.libraries.navigation.internal.sr.m.f36126a.e(pVar2.f36000e.f36127b);
            bitmapB = com.google.android.libraries.navigation.internal.hm.f.b(drawableA, iE, iE, Bitmap.Config.ARGB_8888);
            localOnly.setLargeIcon(bitmapB);
        }
        com.google.android.libraries.navigation.internal.e.a aVar2 = new com.google.android.libraries.navigation.internal.e.a();
        aVar2.f23470a = charSequenceX;
        aVar2.f23471b = charSequenceY == null ? "" : charSequenceY.toString();
        aVar2.f23472c = bitmapB;
        com.google.android.libraries.navigation.internal.au.k kVar2 = pVar2.f36003h;
        com.google.android.libraries.navigation.internal.acr.m mVar2 = com.google.android.libraries.navigation.internal.acr.m.NAVIGATION_PROMPTS;
        int i7 = mVar2.eP;
        kVar2.b();
        pVar2.f36011p = dVarA;
        if (BuildCompat.isAtLeastO()) {
            pVar2.f36007l.a();
            u uVarA = pVar2.f36008m.a(mVar2.eP);
            if (uVarA == null) {
                return;
            }
            String strC = uVarA.a().c(1);
            if (strC != null) {
                localOnly.setChannelId(strC);
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) p.f35996a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1777)).p("ChannelId for the prompt notification type should be non null.");
                localOnly.setChannelId("OtherChannel");
            }
        }
        pVar2.f36001f.notify(mVar2.eP, localOnly.build());
    }
}
