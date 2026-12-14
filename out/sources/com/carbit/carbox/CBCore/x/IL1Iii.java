package com.carbit.carbox.CBCore.x;

import android.os.Build;
import android.os.Process;
import com.carbit.carbox.CBCore.y.IL;
import java.io.File;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final Map<File, IL1Iii> f856Ooo = new HashMap();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Set<String> f857O8oO888 = new HashSet();

    public IL1Iii(File file) throws Throwable {
        ZipFile zipFile;
        Set<String> set;
        String str;
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(file);
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        String name = enumerationEntries.nextElement().getName();
                        if (name.startsWith("lib/arm64-v8a/")) {
                            set = this.f857O8oO888;
                            str = "arm64-v8a";
                        } else if (name.startsWith("lib/armeabi/")) {
                            set = this.f857O8oO888;
                            str = "armeabi";
                        } else if (name.startsWith("lib/armeabi-v7a/")) {
                            set = this.f857O8oO888;
                            str = "armeabi-v7a";
                        }
                        set.add(str);
                    }
                    I1I.m662O8oO888(zipFile);
                } catch (Exception e7) {
                    e = e7;
                    zipFile2 = zipFile;
                    e.printStackTrace();
                    I1I.m662O8oO888(zipFile2);
                } catch (Throwable th) {
                    th = th;
                    I1I.m662O8oO888(zipFile);
                    throw th;
                }
            } catch (Exception e8) {
                e = e8;
            }
        } catch (Throwable th2) {
            th = th2;
            zipFile = zipFile2;
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static boolean m664O8() {
        return IL.m762oO() ? Process.is64Bit() : Build.CPU_ABI.equals("arm64-v8a");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean m665O8oO888() {
        return this.f857O8oO888.contains("armeabi") || this.f857O8oO888.contains("armeabi-v7a");
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean m666Ooo() {
        return this.f857O8oO888.contains("arm64-v8a");
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public boolean m667o0o0() {
        return this.f857O8oO888.isEmpty();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m663O8oO888(File file) {
        Map<File, IL1Iii> map = f856Ooo;
        IL1Iii iL1Iii = map.get(file);
        if (iL1Iii == null) {
            iL1Iii = new IL1Iii(file);
            map.put(file, iL1Iii);
        }
        if (iL1Iii.m667o0o0()) {
            return true;
        }
        return m664O8() ? iL1Iii.m666Ooo() : iL1Iii.m665O8oO888();
    }
}
