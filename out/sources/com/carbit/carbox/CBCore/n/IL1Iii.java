package com.carbit.carbox.CBCore.n;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.carbit.carbox.CBCore.w.IL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Service f473O8oO888;
    public IL Oo0;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final Map<Intent.FilterComparison, ILil> f474O8 = new HashMap();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public Service f475Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public boolean f476o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public int f477oO;

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.n.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0036IL1Iii implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ IBinder f478O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ Intent.FilterComparison f480Ooo;

        public C0036IL1Iii(IBinder iBinder, Intent.FilterComparison filterComparison) {
            this.f478O8oO888 = iBinder;
            this.f480Ooo = filterComparison;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.f478O8oO888.unlinkToDeath(this, 0);
            IL1Iii.this.f474O8.remove(this.f480Ooo);
        }
    }

    public static class ILil {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public IBinder f481O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final AtomicInteger f482Ooo = new AtomicInteger(0);

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public int m338O8oO888() {
            return this.f482Ooo.decrementAndGet();
        }

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public void m340O8() {
            this.f482Ooo.incrementAndGet();
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public IBinder m341Ooo() {
            return this.f481O8oO888;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public void m339O8oO888(IBinder iBinder) {
            this.f481O8oO888 = iBinder;
        }
    }

    public String toString() {
        return "ServiceRecord{mService=" + this.f473O8oO888 + ", mProxyService=" + this.f475Ooo + ", rebind=" + this.f476o0o0 + ", mStartId=" + this.f477oO + ", mProxyServiceRecord=" + this.Oo0 + '}';
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public ILil m330O8(Intent intent) {
        Intent.FilterComparison filterComparison = new Intent.FilterComparison(intent);
        ILil iLil = this.f474O8.get(filterComparison);
        if (iLil != null) {
            return iLil;
        }
        ILil iLil2 = new ILil();
        this.f474O8.put(filterComparison, iLil2);
        return iLil2;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public IBinder m331Ooo(Intent intent) {
        return m330O8(intent).m341Ooo();
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public int m334o0o0() {
        return this.f477oO;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public void m336oO(Intent intent) {
        m330O8(intent).m340O8();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m325O8oO888(Intent intent, IBinder iBinder) {
        Intent.FilterComparison filterComparison = new Intent.FilterComparison(intent);
        ILil iLilM330O8 = m330O8(intent);
        if (iLilM330O8 == null) {
            iLilM330O8 = new ILil();
            this.f474O8.put(filterComparison, iLilM330O8);
        }
        iLilM330O8.m339O8oO888(iBinder);
        try {
            iBinder.linkToDeath(new C0036IL1Iii(iBinder, filterComparison), 0);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public Service m329O8() {
        return this.f473O8oO888;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public IL m332Ooo() {
        return this.Oo0;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public boolean m335o0o0(Intent intent) {
        return m330O8(intent).m341Ooo() != null;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public boolean m337oO() {
        return this.f476o0o0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean m328O8oO888(Intent intent) {
        ILil iLil = this.f474O8.get(new Intent.FilterComparison(intent));
        return iLil == null || iLil.m338O8oO888() <= 0;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m333Ooo(Service service) {
        this.f473O8oO888 = service;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Service m322O8oO888() {
        return this.f475Ooo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m324O8oO888(Service service) {
        this.f475Ooo = service;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m326O8oO888(IL il) {
        this.Oo0 = il;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m327O8oO888(boolean z6) {
        this.f476o0o0 = z6;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m323O8oO888(int i7) {
        this.f477oO = i7;
    }
}
