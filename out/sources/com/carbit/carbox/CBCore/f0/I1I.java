package com.carbit.carbox.CBCore.f0;

import android.content.pm.PackageParser;
import android.content.pm.Signature;
import android.util.DisplayMetrics;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class I1I {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final com.carbit.carbox.CBCore.a0.ILil f319O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<PackageParser.Package> f320O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Void> f321Ooo;

    public static class IL1Iii {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public static final com.carbit.carbox.CBCore.a0.ILil f322O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Signature[]> f323Ooo;

        static {
            com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.content.pm.PackageParser$SigningDetails");
            f322O8oO888 = iLilM100oO;
            f323Ooo = iLilM100oO.m110Ooo("signatures");
        }
    }

    static {
        com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.content.pm.PackageParser");
        f319O8oO888 = iLilM100oO;
        Class cls = Integer.TYPE;
        f321Ooo = iLilM100oO.m109Ooo("collectCertificates", PackageParser.Package.class, cls) == null ? iLilM100oO.m109Ooo("collectCertificates", PackageParser.Package.class, Boolean.TYPE) : null;
        f320O8 = iLilM100oO.m109Ooo("parsePackage", File.class, String.class, DisplayMetrics.class, cls);
    }
}
