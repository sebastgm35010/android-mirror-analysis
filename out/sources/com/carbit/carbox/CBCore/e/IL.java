package com.carbit.carbox.CBCore.e;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.carbox.CBCore.e0.IiL;
import com.carbit.carbox.CBCore.x.LlLLL;
import java.util.List;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.e.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IL implements lLi1LL {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final IL f242Ooo = new IL();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    @NonNull
    public final lLi1LL f243O8oO888;

    /* JADX WARN: Code duplicated, block: B:9:0x003b  */
    private IL() {
        StringBuilder sb;
        Context contextM79800oOOo = com.carbit.carboxcore.IL1Iii.m79800oOOo();
        String strM190Ooo = m190Ooo();
        if (strM190Ooo != null) {
            if (IiL.f286O8.m121O8oO888(contextM79800oOOo.getContentResolver(), strM190Ooo) != null) {
                IiL iiL = new IiL(contextM79800oOOo, strM190Ooo);
                this.f243O8oO888 = iiL;
                sb = new StringBuilder();
                sb.append("mImpl:");
                sb.append(iiL);
            } else {
                iILLL1 iilll1 = new iILLL1(contextM79800oOOo);
                this.f243O8oO888 = iilll1;
                sb = new StringBuilder();
                sb.append("mImpl:");
                sb.append(iilll1);
            }
        } else {
            iILLL1 iilll2 = new iILLL1(contextM79800oOOo);
            this.f243O8oO888 = iilll2;
            sb = new StringBuilder();
            sb.append("mImpl:");
            sb.append(iilll2);
        }
        LlLLL.m693O8oO888("CarBoxPackageFileManager", sb.toString());
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean mo194O8oO888(String str, String str2) {
        return this.f243O8oO888.mo194O8oO888(str, str2);
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    @Nullable
    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public I1I mo196O8(String str) {
        return this.f243O8oO888.mo196O8(str);
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean mo198Ooo(String str) {
        return this.f243O8oO888.mo198Ooo(str);
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static IL m189O8() {
        return f242Ooo;
    }

    @Nullable
    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static String m190Ooo() {
        try {
            Context contextM79800oOOo = com.carbit.carboxcore.IL1Iii.m79800oOOo();
            Bundle bundle = contextM79800oOOo.getPackageManager().getApplicationInfo(contextM79800oOOo.getPackageName(), 128).metaData;
            if (bundle != null) {
                return bundle.getString("package_file_provider_authority");
            }
        } catch (PackageManager.NameNotFoundException e7) {
            e7.printStackTrace();
        }
        return null;
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    @NonNull
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public List<I1I> mo191O8oO888() {
        return this.f243O8oO888.mo191O8oO888();
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean mo193O8oO888(String str) {
        return this.f243O8oO888.mo193O8oO888(str);
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    @Nullable
    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public I1I mo197Ooo(String str, String str2) {
        return this.f243O8oO888.mo197Ooo(str, str2);
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    @Nullable
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public byte[] mo195O8oO888(I1I i1i) {
        return this.f243O8oO888.mo195O8oO888(i1i);
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void mo192O8oO888(I1I i1i, byte[] bArr) {
        this.f243O8oO888.mo192O8oO888(i1i, bArr);
    }
}
