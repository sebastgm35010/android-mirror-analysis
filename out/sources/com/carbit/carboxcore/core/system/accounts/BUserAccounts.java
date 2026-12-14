package com.carbit.carboxcore.core.system.accounts;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.carbit.carbox.CBCore.x.LlLLL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BUserAccounts implements Parcelable {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Object f943O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public List<BAccount> f944O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int f945Ooo;

    public BUserAccounts() {
        this.f943O8oO888 = new Object();
        this.f944O8 = new ArrayList();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public BAccount m844O8oO888(Account account) {
        LlLLL.m693O8oO888("BUserAccounts", "addAccount: account=" + account);
        BAccount bAccount = new BAccount();
        bAccount.f938O8oO888 = account;
        this.f944O8.add(bAccount);
        return bAccount;
    }

    public Map<String, String> Oo0(Account account) {
        BAccount bAccountM850o0o0 = m850o0o0(account);
        return bAccountM850o0o0 == null ? new HashMap() : bAccountM850o0o0.f942oO;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f945Ooo);
        parcel.writeTypedList(this.f944O8);
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public Map<String, Integer> m847O(Account account) {
        BAccount bAccountM850o0o0 = m850o0o0(account);
        return bAccountM850o0o0 == null ? new HashMap() : bAccountM850o0o0.f941o0o0;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public long m848O8(Account account) {
        BAccount bAccountM850o0o0 = m850o0o0(account);
        if (bAccountM850o0o0 != null) {
            return bAccountM850o0o0.Oo0;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean m849Ooo(Account account) {
        LlLLL.m693O8oO888("BUserAccounts", "delAccount: account=" + account);
        return this.f944O8.remove(m850o0o0(account));
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public BAccount m850o0o0(Account account) {
        for (BAccount bAccount : this.f944O8) {
            if (bAccount.m841O8oO888(account)) {
                return bAccount;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public Map<String, String> m851oO(Account account) {
        BAccount bAccountM850o0o0 = m850o0o0(account);
        return bAccountM850o0o0 == null ? new HashMap() : bAccountM850o0o0.f939O8;
    }

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public void m852o0O0O(Account account) {
        BAccount bAccountM850o0o0 = m850o0o0(account);
        if (bAccountM850o0o0 != null) {
            bAccountM850o0o0.Oo0 = System.currentTimeMillis();
        }
    }

    public BUserAccounts(Parcel parcel) {
        this.f943O8oO888 = new Object();
        this.f944O8 = new ArrayList();
        this.f945Ooo = parcel.readInt();
        this.f944O8 = parcel.createTypedArrayList(BAccount.CREATOR);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Account[] m846O8oO888(String str) {
        ArrayList arrayList = new ArrayList();
        for (BAccount bAccount : this.f944O8) {
            if (bAccount.f938O8oO888.type.equals(str)) {
                arrayList.add(bAccount.f938O8oO888);
            }
        }
        return (Account[]) arrayList.toArray(new Account[0]);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Account[] m845O8oO888() {
        ArrayList arrayList = new ArrayList();
        Iterator<BAccount> it = this.f944O8.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f938O8oO888);
        }
        return (Account[]) arrayList.toArray(new Account[0]);
    }
}
