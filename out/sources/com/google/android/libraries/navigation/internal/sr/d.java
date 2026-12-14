package com.google.android.libraries.navigation.internal.sr;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long[] f36083c = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f36084a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.vd.g f36085b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.st.d f36086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Service f36087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m f36088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final bl f36089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p f36090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.sn.h f36091i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.bo.d.a f36092j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bitmap f36093k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vd.c f36094l;

    public d(Intent intent, com.google.android.libraries.navigation.internal.st.d dVar, Service service, com.google.android.libraries.navigation.internal.vd.c cVar, com.google.android.libraries.navigation.internal.vd.g gVar, m mVar, com.google.android.libraries.navigation.internal.sn.h hVar, com.google.android.libraries.navigation.internal.bo.d.a aVar, Bitmap bitmap, bl blVar) {
        this.f36086d = dVar;
        this.f36087e = service;
        this.f36094l = cVar;
        this.f36085b = gVar;
        this.f36088f = mVar;
        this.f36090h = mVar.a(hVar);
        this.f36091i = hVar;
        this.f36092j = aVar;
        this.f36093k = bitmap;
        this.f36089g = blVar;
        ar.q(com.google.android.libraries.navigation.internal.ww.a.b(service, intent, com.google.android.libraries.navigation.internal.ww.a.f39120a | 134217728));
    }

    private final String d(@StringRes int i7, CharSequence charSequence, CharSequence charSequence2) {
        if (!TextUtils.isEmpty(charSequence) && !TextUtils.isEmpty(charSequence2)) {
            return this.f36087e.getApplicationContext().getResources().getString(i7, charSequence, charSequence2);
        }
        if (true == TextUtils.isEmpty(charSequence)) {
            charSequence = charSequence2;
        }
        return charSequence.toString();
    }

    private final String e() {
        b bVar = (b) this.f36090h;
        CharSequence charSequence = bVar.f36073d;
        CharSequence charSequence2 = bVar.f36072c;
        CharSequence charSequence3 = bVar.f36076g;
        return (TextUtils.isEmpty(charSequence) || TextUtils.isEmpty(charSequence2) || TextUtils.isEmpty(charSequence3)) ? "" : this.f36087e.getApplicationContext().getResources().getString(com.google.android.libraries.navigation.internal.ef.h.f23851f, charSequence, charSequence2, charSequence3);
    }

    public final void a(boolean z6, long j7, boolean z7, PendingIntent pendingIntent) {
        c(z6, z7, pendingIntent);
    }

    public final void b(com.google.android.libraries.navigation.internal.sn.h hVar, com.google.android.libraries.navigation.internal.bo.d.a aVar, Bitmap bitmap, boolean z6, long j7, boolean z7, PendingIntent pendingIntent) {
        p pVarA = this.f36088f.a(hVar);
        if (pVarA.equals(this.f36090h) && aVar == this.f36092j) {
            return;
        }
        this.f36091i = hVar;
        this.f36090h = pVarA;
        this.f36092j = aVar;
        this.f36093k = bitmap;
        c(z6, z7, pendingIntent);
    }

    public final void c(boolean z6, boolean z7, PendingIntent pendingIntent) {
        NotificationCompat.Builder localOnly = new NotificationCompat.Builder(this.f36087e.getApplicationContext()).setSmallIcon(com.google.android.libraries.navigation.internal.ef.c.f23763v).setOngoing(true).setLocalOnly(true);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 28) {
            localOnly.setCategory("navigation");
        }
        if (pendingIntent != null) {
            localOnly.setContentIntent(pendingIntent);
        }
        localOnly.setPriority(2);
        localOnly.setGroup("navigation_status_notification_group");
        if (z6) {
            localOnly.setVibrate(f36083c);
        }
        localOnly.setOnlyAlertOnce(!z7);
        this.f36091i.c();
        localOnly.setVisibility(1);
        if (i7 >= 26) {
            localOnly.setContentTitle(((b) this.f36090h).f36079j);
            localOnly.setContentText(((b) this.f36090h).f36080k);
            localOnly.setSubText(e());
            localOnly.setColor(this.f36094l.a());
            localOnly.setColorized(true);
            Bitmap bitmap = this.f36093k;
            if (bitmap != null) {
                localOnly.setLargeIcon(bitmap);
            }
            if (this.f36086d.a(localOnly, z6 ? 1 : 0)) {
                this.f36085b.c(localOnly.build());
                return;
            }
            return;
        }
        Notification notificationBuild = localOnly.build();
        com.google.android.libraries.navigation.internal.st.i iVar = new com.google.android.libraries.navigation.internal.st.i(this.f36087e);
        int i8 = com.google.android.libraries.navigation.internal.ef.h.f23852g;
        b bVar = (b) this.f36090h;
        CharSequence charSequenceD = d(i8, bVar.f36079j, bVar.f36081l);
        if (TextUtils.isEmpty(charSequenceD)) {
            charSequenceD = ((b) this.f36090h).f36080k;
        }
        iVar.f36160a.setTextViewText(com.google.android.libraries.navigation.internal.ef.d.f23772e, charSequenceD);
        int i9 = com.google.android.libraries.navigation.internal.ef.h.f23853h;
        b bVar2 = (b) this.f36090h;
        iVar.f36160a.setTextViewText(com.google.android.libraries.navigation.internal.ef.d.f23773f, d(i9, bVar2.f36070a, bVar2.f36076g));
        iVar.a(this.f36094l.a());
        iVar.c(this.f36093k);
        notificationBuild.contentView = iVar.f36160a;
        com.google.android.libraries.navigation.internal.st.g gVar = new com.google.android.libraries.navigation.internal.st.g(this.f36087e);
        gVar.a(((b) this.f36090h).f36079j);
        com.google.android.libraries.navigation.internal.st.j.c(gVar.f36158a, com.google.android.libraries.navigation.internal.ef.d.f23777j, ((b) this.f36090h).f36080k);
        com.google.android.libraries.navigation.internal.st.j.c(gVar.f36158a, com.google.android.libraries.navigation.internal.ef.d.f23779l, e());
        com.google.android.libraries.navigation.internal.st.j.a(gVar.f36158a, com.google.android.libraries.navigation.internal.ef.d.f23788u, this.f36094l.a());
        com.google.android.libraries.navigation.internal.st.j.b(gVar.f36158a, com.google.android.libraries.navigation.internal.ef.d.f23778k, this.f36093k);
        gVar.f36158a.setViewVisibility(com.google.android.libraries.navigation.internal.ef.d.f23789v, 8);
        gVar.f36158a.setViewVisibility(com.google.android.libraries.navigation.internal.ef.d.f23787t, 8);
        notificationBuild.bigContentView = gVar.f36158a;
        com.google.android.libraries.navigation.internal.st.h hVar = new com.google.android.libraries.navigation.internal.st.h(this.f36087e);
        hVar.f36159a.setTextViewText(com.google.android.libraries.navigation.internal.ef.d.f23768a, ((b) this.f36090h).f36079j);
        hVar.f36159a.setTextViewText(com.google.android.libraries.navigation.internal.ef.d.f23769b, ((b) this.f36090h).f36081l);
        com.google.android.libraries.navigation.internal.st.j.a(hVar.f36159a, com.google.android.libraries.navigation.internal.ef.d.f23770c, this.f36094l.a());
        com.google.android.libraries.navigation.internal.st.j.b(hVar.f36159a, com.google.android.libraries.navigation.internal.ef.d.f23771d, this.f36093k);
        notificationBuild.headsUpContentView = hVar.f36159a;
        this.f36085b.c(notificationBuild);
    }
}
