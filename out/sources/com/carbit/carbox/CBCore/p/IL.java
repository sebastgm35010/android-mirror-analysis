package com.carbit.carbox.CBCore.p;

import android.os.IBinder;
import android.os.RemoteException;
import com.carbit.carboxcore.core.system.location.IBLocationManagerService;
import com.carbit.carboxcore.entity.location.BCell;
import com.carbit.carboxcore.entity.location.BLocation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IL extends ILL<IBLocationManagerService> {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final IL f541Ooo = new IL();

    public static IL Oo0() {
        return f541Ooo;
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public static boolean m434O() {
        return false;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public List<BCell> m435O8oO888(int i7, String str) {
        try {
            return m396O8oO888().getAllCell(i7, str);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public BLocation m437O8(int i7, String str) {
        try {
            return m396O8oO888().getLocation(i7, str);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public BCell m438Ooo(int i7, String str) {
        try {
            return m396O8oO888().getCell(i7, str);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public List<BCell> m440o0o0(int i7, String str) {
        try {
            return m396O8oO888().getNeighboringCell(i7, str);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m436O8oO888(IBinder iBinder) {
        try {
            m396O8oO888().removeUpdates(iBinder);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    @Override // com.carbit.carbox.CBCore.p.ILL
    /* JADX INFO: renamed from: 〇O8 */
    public String mo360O8() {
        return "location_manager";
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m439Ooo(IBinder iBinder) {
        try {
            m396O8oO888().requestLocationUpdates(iBinder, com.carbit.carbox.CBCore.a.IL1Iii.m46oO(), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }
}
