package com.carbit.carbox.CBCore.d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.core.CarBoxNativeCore;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"SdCardPath"})
public class ILil {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final ILil f210O8oO888 = new ILil();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final HashMap<String, C0031ILil> f211Ooo = new HashMap<>();

    public class IL1Iii extends C0031ILil {
        public final /* synthetic */ int Oo0;

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public final /* synthetic */ String f213o0o0;

        /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
        public final /* synthetic */ String f214oO;

        public IL1Iii(String str, String str2, int i7) {
            this.f213o0o0 = str;
            this.f214oO = str2;
            this.Oo0 = i7;
            this.f215O8oO888 = str;
            this.f217Ooo = str2;
            this.f216O8 = i7;
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.d.ILil$ILil, reason: collision with other inner class name */
    public static class C0031ILil {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public String f215O8oO888;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public int f216O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public String f217Ooo;
    }

    private ILil() {
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m162O8oO888(String str, String str2, String str3, int i7) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        HashMap<String, C0031ILil> map = f211Ooo;
        if (map.get(str) != null) {
            return;
        }
        if (i7 == 1 && !str2.endsWith("/")) {
            str2 = str2 + "/";
        }
        map.put(str, new IL1Iii(str, str2, i7));
        CarBoxNativeCore.addIORedirectRule(str, str2, str3, i7);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m161O8oO888(Context context, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            int iM796Oo8ooOo = com.carbit.carboxcore.IL1Iii.m796Oo8ooOo();
            ApplicationInfo applicationInfoM554O8oO888 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m554O8oO888(str, 128, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            if (applicationInfoM554O8oO888 != null) {
                linkedHashMap.put(String.format("/data/data/%s/lib", applicationInfoM554O8oO888.packageName), applicationInfoM554O8oO888.nativeLibraryDir);
                linkedHashMap.put(String.format("/data/user/%d/%s/lib", Integer.valueOf(iM796Oo8ooOo), applicationInfoM554O8oO888.packageName), applicationInfoM554O8oO888.nativeLibraryDir);
                linkedHashMap.put(String.format("/data/user_de/%d/%s", Integer.valueOf(iM796Oo8ooOo), applicationInfoM554O8oO888.packageName), applicationInfoM554O8oO888.dataDir);
                linkedHashMap.put(String.format("/data/data/%s", applicationInfoM554O8oO888.packageName), applicationInfoM554O8oO888.dataDir);
                linkedHashMap.put(String.format("/data/user/%d/%s", Integer.valueOf(iM796Oo8ooOo), applicationInfoM554O8oO888.packageName), applicationInfoM554O8oO888.dataDir);
                String str2 = String.format(com.carbit.carbox.CBCore.e.ILil.m178O8(applicationInfoM554O8oO888.packageName, 0).getAbsolutePath() + "/profile", new Object[0]);
                linkedHashMap.put(String.format("/data/misc/profiles/cur/%d/%s", Integer.valueOf(iM796Oo8ooOo), applicationInfoM554O8oO888.packageName), str2);
                if (!new File(str2).isDirectory()) {
                    new File(str2).mkdirs();
                }
            }
            if (com.carbit.carboxcore.IL1Iii.m79800oOOo().getExternalCacheDir() == null || context.getExternalCacheDir() == null) {
                LlLLL.m697Ooo("IOCore", "external cache dir is null");
            } else {
                File fileM170O8oO888 = com.carbit.carbox.CBCore.e.ILil.m170O8oO888(com.carbit.carbox.CBCore.a.IL1Iii.Oo());
                linkedHashMap.put(String.format("/storage/emulated/%d/", Integer.valueOf(iM796Oo8ooOo)), fileM170O8oO888.getAbsolutePath());
                File file = new File(fileM170O8oO888.getAbsolutePath() + String.format("/storage/emulated/%d", Integer.valueOf(iM796Oo8ooOo)));
                if (!file.isDirectory() && !file.exists()) {
                    file.mkdirs();
                }
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            m160O8oO888().m162O8oO888((String) entry.getKey(), (String) entry.getValue(), "", 1);
        }
        LlLLL.m693O8oO888("IOCore", "enableIORedirect start! ");
        CarBoxNativeCore.enableIORedirect();
        LlLLL.m693O8oO888("IOCore", "enableIORedirect done! ");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static ILil m160O8oO888() {
        return f210O8oO888;
    }
}
