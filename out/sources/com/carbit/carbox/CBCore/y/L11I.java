package com.carbit.carbox.CBCore.y;

import android.content.pm.PackageParser;
import android.os.Build;
import android.util.DisplayMetrics;
import com.carbit.carbox.CBCore.f0.IL;
import com.carbit.carbox.CBCore.f0.IiL;
import com.carbit.carbox.CBCore.f0.iILLL1;
import com.carbit.carbox.CBCore.f0.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import java.io.File;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.y.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class L11I {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final int f909O8oO888 = Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static String f910Ooo = "PackageParserCompat";

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m776O8oO888(PackageParser packageParser, PackageParser.Package r6, int i7) {
        if (IL.m764()) {
            com.carbit.carbox.CBCore.f0.L11I.f344O8.m131O8oO888(r6, Boolean.TRUE);
            return;
        }
        int i8 = f909O8oO888;
        if (i8 >= 24) {
            IiL.f339Ooo.m131O8oO888(r6, Integer.valueOf(i7));
            return;
        }
        if (i8 >= 23) {
            iILLL1.f348O8.m121O8oO888(packageParser, r6, Integer.valueOf(i7));
            return;
        }
        if (i8 >= 22) {
            IL.f335O8.m121O8oO888(packageParser, r6, Integer.valueOf(i7));
        } else if (i8 >= 21) {
            lLi1LL.f352O8.m121O8oO888(packageParser, r6, Integer.valueOf(i7));
        } else {
            com.carbit.carbox.CBCore.f0.I1I.f321Ooo.m121O8oO888(packageParser, r6, Integer.valueOf(i7));
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static PackageParser m775O8oO888() {
        if (IL.m75700oOOo()) {
            PackageParser packageParserM115O8oO888 = com.carbit.carbox.CBCore.f0.L11I.f345Ooo.m115O8oO888(new Object[0]);
            packageParserM115O8oO888.setCallback(new PackageParser.CallbackImpl(com.carbit.carboxcore.IL1Iii.m802O8O00oo()));
            LlLLL.m693O8oO888(f910Ooo, "======>set " + com.carbit.carboxcore.IL1Iii.m802O8O00oo().getClass().getName());
            return packageParserM115O8oO888;
        }
        int i7 = f909O8oO888;
        if (i7 >= 28) {
            return com.carbit.carbox.CBCore.f0.L11I.f345Ooo.m115O8oO888(new Object[0]);
        }
        if (i7 >= 23) {
            return iILLL1.f349Ooo.m115O8oO888(new Object[0]);
        }
        if (i7 >= 22) {
            return IL.f336Ooo.m115O8oO888(new Object[0]);
        }
        if (i7 >= 21) {
            return lLi1LL.f353Ooo.m115O8oO888(new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static PackageParser.Package m774O8oO888(PackageParser packageParser, File file, int i7) {
        PackageParser.Package packageM121O8oO888;
        if (IL.m764()) {
            packageM121O8oO888 = com.carbit.carbox.CBCore.f0.L11I.f346o0o0.m121O8oO888(packageParser, file, Integer.valueOf(i7));
        } else {
            int i8 = f909O8oO888;
            if (i8 >= 23) {
                packageM121O8oO888 = iILLL1.f350o0o0.m121O8oO888(packageParser, file, Integer.valueOf(i7));
            } else if (i8 >= 22) {
                packageM121O8oO888 = IL.f337o0o0.m121O8oO888(packageParser, file, Integer.valueOf(i7));
            } else {
                packageM121O8oO888 = i8 >= 21 ? lLi1LL.f354o0o0.m121O8oO888(packageParser, file, Integer.valueOf(i7)) : com.carbit.carbox.CBCore.f0.I1I.f320O8.m121O8oO888(packageParser, file, null, new DisplayMetrics(), Integer.valueOf(i7));
            }
        }
        return packageM121O8oO888;
    }
}
