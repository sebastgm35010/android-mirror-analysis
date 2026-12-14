package com.carbit.carbox.CBCore.e;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.e.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class iILLL1 implements lLi1LL {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static File f249Ooo;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final List<I1I> f250O8oO888 = new ArrayList();

    public iILLL1(Context context) {
        File file = new File(new File(context.getCacheDir().getParentFile(), "_c_A_r_b_o_X"), "data/app");
        f249Ooo = file;
        com.carbit.carbox.CBCore.x.iILLL1.m718O8(file);
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo194O8oO888(String str, String str2) {
        File file = new File(new File(f249Ooo, str), str2);
        if (file.exists()) {
            return true;
        }
        try {
            boolean zCreateNewFile = file.createNewFile();
            if (zCreateNewFile) {
                this.f250O8oO888.clear();
            }
            return zCreateNewFile;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    @Nullable
    /* JADX INFO: renamed from: 〇O8 */
    public I1I mo196O8(String str) {
        return m205O8oO888(mo191O8oO888(), null, str);
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    /* JADX INFO: renamed from: 〇Ooo */
    public boolean mo198Ooo(String str) {
        File file = new File(f249Ooo, str);
        if (!file.exists()) {
            return true;
        }
        boolean zDelete = file.delete();
        if (zDelete) {
            this.f250O8oO888.clear();
        }
        return zDelete;
    }

    @Nullable
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final I1I m204O8oO888(List<I1I> list, String str) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (I1I i1i : list) {
            if (i1i.f233O8oO888.equals(str)) {
                return i1i;
            }
        }
        return null;
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    @Nullable
    /* JADX INFO: renamed from: 〇Ooo */
    public I1I mo197Ooo(String str, String str2) {
        return m205O8oO888(mo191O8oO888(), str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final I1I m205O8oO888(List<I1I> list, String str, String str2) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (I1I i1i : list) {
            if (str != null && str.length() > 0 && i1i.f235Ooo && i1i.f233O8oO888.equals(str)) {
                return m204O8oO888(i1i.Oo0, str2);
            }
            if (i1i.f233O8oO888.equals(str2)) {
                return i1i;
            }
        }
        return null;
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    @NonNull
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public synchronized List<I1I> mo191O8oO888() {
        if (this.f250O8oO888.size() > 0) {
            return new ArrayList(this.f250O8oO888);
        }
        List<I1I> listM206O8oO888 = m206O8oO888(f249Ooo);
        this.f250O8oO888.addAll(listM206O8oO888);
        return listM206O8oO888;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final List<I1I> m206O8oO888(File file) {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                boolean zIsDirectory = file2.isDirectory();
                int length = (int) file2.length();
                I1I i1i = new I1I();
                i1i.f233O8oO888 = name;
                i1i.f235Ooo = zIsDirectory;
                i1i.f237oO = length;
                i1i.f234O8 = file2.getAbsolutePath();
                if (zIsDirectory) {
                    i1i.Oo0 = m206O8oO888(file2);
                }
                arrayList.add(i1i);
            }
        }
        return arrayList;
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo193O8oO888(String str) {
        File file = new File(f249Ooo, str);
        if (file.exists()) {
            return false;
        }
        boolean zMkdirs = file.mkdirs();
        if (zMkdirs) {
            this.f250O8oO888.clear();
        }
        return zMkdirs;
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    @Nullable
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public byte[] mo195O8oO888(I1I i1i) {
        try {
            return com.carbit.carbox.CBCore.x.iILLL1.m722o0o0(new File(i1i.f234O8));
        } catch (IOException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo192O8oO888(I1I i1i, byte[] bArr) {
        try {
            com.carbit.carbox.CBCore.x.iILLL1.m716O8oO888(bArr, new File(i1i.f234O8));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
    }
}
