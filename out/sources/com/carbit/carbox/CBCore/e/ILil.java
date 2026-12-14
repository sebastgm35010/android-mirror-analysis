package com.carbit.carbox.CBCore.e;

import com.carbit.carbox.CBCore.x.iILLL1;
import com.google.android.material.timepicker.TimeModel;
import java.io.File;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ILil {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final File f240O8oO888 = new File(com.carbit.carboxcore.IL1Iii.m79800oOOo().getCacheDir().getParent(), "_c_A_r_b_o_X");

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final File f241Ooo = com.carbit.carboxcore.IL1Iii.m79800oOOo().getExternalFilesDir("_c_A_r_b_o_X");

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static File m169O8oO888() {
        return new File(Oo0(), "accounts.conf");
    }

    public static File Oo0(String str, int i7) {
        return new File(f240O8oO888, String.format(Locale.CHINA, "data/user_de/%d/%s", Integer.valueOf(i7), str));
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public static File m174O(String str, int i7) {
        return new File(m170O8oO888(i7), String.format(Locale.CHINA, "Android/data/%s", str));
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static File m177O8(String str) {
        return new File(m171O8oO888(str), "base.apk");
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static File m181Ooo(String str) {
        return new File(m171O8oO888(str), "lib");
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static File m184o0o0(String str, int i7) {
        return new File(m178O8(str, i7), "files");
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static File m186oO(String str, int i7) {
        return new File(m178O8(str, i7), "lib");
    }

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public static File m187o0O0O() {
        return new File(Oo0(), "user.conf");
    }

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public static void m188() {
        iILLL1.m718O8(f240O8oO888);
        File file = f241Ooo;
        if (file != null) {
            iILLL1.m718O8(file);
        }
        iILLL1.m718O8(Oo0());
        iILLL1.m718O8(m179Ooo());
        iILLL1.m718O8(m183o0o0());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static File m171O8oO888(String str) {
        return new File(f240O8oO888, "data/app/" + str);
    }

    public static File Oo0() {
        return new File(f240O8oO888, "system");
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public static File m173O() {
        return new File(Oo0(), "uid.conf");
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static File m178O8(String str, int i7) {
        return new File(f240O8oO888, String.format(Locale.CHINA, "data/user/%d/%s", Integer.valueOf(i7), str));
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static File m179Ooo() {
        return new File(f240O8oO888, "cache");
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static File m183o0o0() {
        return new File(f240O8oO888, "proc");
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static File m185oO() {
        return new File(Oo0(), "shared-user.conf");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static File m172O8oO888(String str, int i7) {
        return new File(m178O8(str, i7), "cache");
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static File m175O8() {
        return new File(Oo0(), "fake-location.conf");
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static File m182Ooo(String str, int i7) {
        return new File(m178O8(str, i7), "databases");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static File m170O8oO888(int i7) {
        return new File(f241Ooo, String.format(Locale.CHINA, "storage/emulated/%d/", Integer.valueOf(i7)));
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static File m176O8(int i7) {
        return new File(f240O8oO888, String.format(Locale.CHINA, "data/user/%d", Integer.valueOf(i7)));
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static File m180Ooo(int i7) {
        File file = new File(m183o0o0(), String.format(Locale.CHINA, TimeModel.NUMBER_FORMAT, Integer.valueOf(i7)));
        iILLL1.m718O8(file);
        return file;
    }
}
