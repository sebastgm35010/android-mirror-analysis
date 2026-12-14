package com.google.android.libraries.navigation.internal.qw;

import android.os.Build;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f33903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f33904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f33905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f33906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f33907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f33908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c f33909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f33910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c f33911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ez f33912j;

    static {
        c cVar = new c(10.0d, 0);
        f33906d = cVar;
        f33907e = cVar;
        c cVar2 = new c(10.0d, 16);
        f33908f = cVar2;
        c cVar3 = new c(9.0d, 0);
        f33909g = cVar3;
        c cVar4 = new c(9.0d, 0);
        f33910h = cVar4;
        c cVar5 = new c(15.0d, 0);
        f33911i = cVar5;
        ev evVar = new ev();
        evVar.e("ASUS TRANSFORMER PAD TF300T", cVar);
        evVar.e("GALAXY NEXUS", new c(10.0d, 64));
        evVar.e("NEXUS 4", new c(10.0d, 0));
        evVar.e("NEXUS 10", new c(6.0d, 0));
        evVar.e("FULL AOSP ON MANTA", new c(6.0d, 0));
        evVar.e("NEXUS 7", cVar);
        evVar.e("XOOM", cVar);
        evVar.e("DROID RAZR HD", new c(9.0d, 0));
        evVar.e("XT907", new c(9.0d, 0));
        evVar.e("GT-I9100", cVar2);
        evVar.e("GT-I9100T", cVar2);
        evVar.e("GT-I9100G", cVar2);
        evVar.e("GT-I9100M", cVar2);
        evVar.e("GT-I9100P", cVar2);
        evVar.e("GT-I9210", cVar2);
        evVar.e("GT-I9210T", cVar2);
        evVar.e("ISW11SC", cVar2);
        evVar.e("SC-02C", cVar2);
        evVar.e("SC-03D", cVar2);
        evVar.e("SCH-R760", cVar2);
        evVar.e("SGH-I757M", cVar2);
        evVar.e("SGH-I777", cVar2);
        evVar.e("SGH-I927", cVar2);
        evVar.e("SGH-T989", cVar2);
        evVar.e("SGH-T989D", cVar2);
        evVar.e("SHV-E110S", cVar2);
        evVar.e("SHV-E120S", cVar2);
        evVar.e("SHW-M250K", cVar2);
        evVar.e("SHW-M250L", cVar2);
        evVar.e("SHW-M250S", cVar2);
        evVar.e("SPH-D710", cVar2);
        evVar.e("SPH-D710BST", cVar2);
        evVar.e("SPH-D710VMUB", cVar2);
        evVar.e("SAMSUNG-SGH-I747", new c(9.0d, 16));
        evVar.e("SGH-N064", new c(9.0d, 16));
        evVar.e("SC-06D", new c(9.0d, 16));
        evVar.e("GT-I9300", new c(9.0d, 16));
        evVar.e("GT-I9300T", new c(9.0d, 16));
        evVar.e("GT-I9305N", new c(9.0d, 16));
        evVar.e("GT-I9305T", new c(9.0d, 16));
        evVar.e("SHV-E210K", new c(9.0d, 16));
        evVar.e("SHV-E210L", new c(9.0d, 16));
        evVar.e("SHV-E210S", new c(9.0d, 16));
        evVar.e("SGH-T999", new c(9.0d, 16));
        evVar.e("SCH-R530", new c(9.0d, 16));
        evVar.e("SCH-I535", new c(9.0d, 16));
        evVar.e("SPH-L710", new c(9.0d, 16));
        evVar.e("GT-I9308", new c(9.0d, 16));
        evVar.e("GT-I9500", cVar3);
        evVar.e("SHV-E300K", cVar3);
        evVar.e("SHV-E300L", cVar3);
        evVar.e("SHV-E300S", cVar3);
        evVar.e("GT-I9505", cVar3);
        evVar.e("SGH-I337", cVar4);
        evVar.e("SGH-M919", cVar3);
        evVar.e("SCH-I545", cVar4);
        evVar.e("SPH-L720", cVar3);
        evVar.e("SCH-R970", cVar3);
        evVar.e("GT-I9508", cVar3);
        evVar.e("SCH-I959", cVar3);
        evVar.e("GT-I9502", cVar3);
        evVar.e("SGH-N045", cVar3);
        evVar.e("SC-04E", cVar3);
        evVar.e("GT-N7100", cVar);
        evVar.e("GT-N7102", cVar);
        evVar.e("GT-N7105", cVar);
        evVar.e("GT-N7108", cVar);
        evVar.e("SCH-I605", cVar);
        evVar.e("SCH-R950", cVar);
        evVar.e("SGH-I317", cVar);
        evVar.e("SGH-I317M", cVar);
        evVar.e("SGH-T889", cVar);
        evVar.e("SGH-T889V", cVar);
        evVar.e("SPH-L900", cVar);
        evVar.e("SCH-N719", cVar);
        evVar.e("SGH-N025", cVar);
        evVar.e("SC-02E", cVar);
        evVar.e("SHV-E250K", cVar);
        evVar.e("SHV-E250L", cVar);
        evVar.e("SHV-E250S", cVar);
        evVar.e("SAMSUNG-SGH-I317", cVar);
        evVar.e("F-02E", cVar);
        evVar.e("F-04E", cVar);
        evVar.e("F-05D", cVar);
        evVar.e("F-05E", cVar);
        evVar.e("F-10D", cVar);
        evVar.e("T-02D", cVar);
        evVar.e("ISW11F", cVar);
        evVar.e("FAR70B", cVar);
        evVar.e("M532", cVar);
        evVar.e("M702", cVar);
        evVar.e("HTC ONE X", cVar);
        evVar.e("HTC ONE X+", cVar);
        evVar.e("A100", cVar);
        evVar.e("A200", cVar);
        evVar.e("A500", cVar);
        evVar.e("A510", cVar);
        evVar.e("ISW13F", cVar);
        evVar.e("TF101", cVar);
        evVar.e("Transformer TF101", cVar);
        evVar.e("Transformer TF101G", cVar);
        evVar.e("ASUS Tranfsformer Pad TF300T", cVar);
        evVar.e("ASUS Tranfsformer Pad TF300TG", cVar);
        evVar.e("ZTE U930", cVar);
        evVar.e("Sony Tablet S", cVar);
        evVar.e("Iconia A500", cVar);
        evVar.e("Transformer Prime TF201", cVar);
        evVar.e("IS12S", new c(10.0d, 32));
        ez ezVarD = evVar.d();
        f33912j = ezVarD;
        f33903a = Build.VERSION.SDK_INT != 24;
        String str = Build.PRODUCT;
        Locale locale = Locale.US;
        String upperCase = str.toUpperCase(locale);
        String upperCase2 = Build.MODEL.toUpperCase(locale);
        c cVar6 = (c) ezVarD.get(upperCase2);
        if (cVar6 != null) {
            cVar = cVar6;
        }
        if (!upperCase2.equals("NEXUS 4") || !upperCase.equals("HAMMERHEAD")) {
            cVar5 = cVar;
        }
        int i7 = cVar5.f33902b;
        f33904b = (i7 & 16) != 0;
        f33905c = (i7 & 32) != 0;
    }
}
