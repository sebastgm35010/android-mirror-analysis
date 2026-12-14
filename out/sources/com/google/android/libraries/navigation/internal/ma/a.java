package com.google.android.libraries.navigation.internal.ma;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import com.google.android.libraries.navigation.internal.ys.c;
import com.google.android.libraries.navigation.internal.ys.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static d a(Context context) {
        List<AccessibilityServiceInfo> arrayList;
        List<AccessibilityServiceInfo> arrayList2;
        com.google.android.libraries.navigation.internal.ys.a aVar = (com.google.android.libraries.navigation.internal.ys.a) d.f40815a.q();
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        ContentResolver contentResolver = context.getContentResolver();
        try {
            arrayList = accessibilityManager.getInstalledAccessibilityServiceList();
        } catch (NullPointerException unused) {
            arrayList = new ArrayList<>();
        }
        if (arrayList != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : arrayList) {
                if (accessibilityServiceInfo != null) {
                    c(accessibilityServiceInfo.getId(), aVar, c.f40794c);
                }
            }
        }
        try {
            arrayList2 = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        } catch (NullPointerException unused2) {
            arrayList2 = new ArrayList<>();
        }
        if (arrayList2 != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo2 : arrayList2) {
                if (accessibilityServiceInfo2 != null) {
                    c(accessibilityServiceInfo2.getId(), aVar, c.f40793b);
                }
            }
        }
        try {
            int iB = b(Settings.System.getFloat(contentResolver, "font_scale") > 1.0f);
            if (!aVar.f15117b.G()) {
                aVar.x();
            }
            d dVar = (d) aVar.f15117b;
            int i7 = iB - 1;
            if (iB == 0) {
                throw null;
            }
            dVar.f40822g = i7;
            dVar.f40817b |= 16;
            try {
                int iB2 = b(Settings.Secure.getInt(contentResolver, "accessibility_display_magnification_enabled") == 1);
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                d dVar2 = (d) aVar.f15117b;
                int i8 = iB2 - 1;
                if (iB2 == 0) {
                    throw null;
                }
                dVar2.f40823h = i8;
                dVar2.f40817b |= 32;
                try {
                    int iB3 = b(Settings.Secure.getInt(contentResolver, "high_text_contrast_enabled") == 1);
                    if (!aVar.f15117b.G()) {
                        aVar.x();
                    }
                    d dVar3 = (d) aVar.f15117b;
                    int i9 = iB3 - 1;
                    if (iB3 == 0) {
                        throw null;
                    }
                    dVar3.f40824i = i9;
                    dVar3.f40817b |= 64;
                    return (d) aVar.v();
                } catch (Settings.SettingNotFoundException unused3) {
                }
            } catch (Settings.SettingNotFoundException unused4) {
            }
        } catch (Settings.SettingNotFoundException unused5) {
        }
    }

    private static int b(boolean z6) {
        return z6 ? c.f40793b : c.f40794c;
    }

    private static void c(String str, com.google.android.libraries.navigation.internal.ys.a aVar, int i7) {
        if (str.startsWith("com.google.") || str.startsWith("com.googlecode.")) {
            if (str.endsWith("TalkBackService")) {
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                d dVar = (d) aVar.f15117b;
                d dVar2 = d.f40815a;
                int i8 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                dVar.f40818c = i8;
                dVar.f40817b |= 1;
                return;
            }
            if (str.endsWith("BrailleBackService")) {
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                d dVar3 = (d) aVar.f15117b;
                d dVar4 = d.f40815a;
                int i9 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                dVar3.f40819d = i9;
                dVar3.f40817b |= 2;
                return;
            }
            if (str.endsWith("SwitchAccessService") || str.endsWith("SwitchControlService")) {
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                d dVar5 = (d) aVar.f15117b;
                d dVar6 = d.f40815a;
                int i10 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                dVar5.f40820e = i10;
                dVar5.f40817b |= 4;
                return;
            }
            if (str.endsWith("JustSpeakService") || str.endsWith("VoiceAccessService")) {
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                d dVar7 = (d) aVar.f15117b;
                d dVar8 = d.f40815a;
                int i11 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                dVar7.f40821f = i11;
                dVar7.f40817b |= 8;
            }
        }
    }
}
