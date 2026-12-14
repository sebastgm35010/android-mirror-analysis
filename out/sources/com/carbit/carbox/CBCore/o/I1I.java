package com.carbit.carbox.CBCore.o;

import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.carbit.carbox.CBCore.b0.Lil;
import com.carbit.carbox.CBCore.b0.iILLL1;
import com.carbit.carbox.CBCore.q0.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.y.IL;
import com.caverock.androidsvg.SVGParser;
import java.lang.reflect.Proxy;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class I1I {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final Set<String> f486O8oO888 = new HashSet();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m343O8oO888(Object obj) {
        com.carbit.carbox.CBCore.a0.ILil.lLi1LL lli1ll;
        if (IL.m763o0O0O()) {
            obj = com.carbit.carbox.CBCore.q0.IL.f673Ooo.m125O8oO888(obj);
            if (obj == null) {
                return;
            } else {
                lli1ll = com.carbit.carbox.CBCore.q0.IL1Iii.f669Ooo;
            }
        } else {
            lli1ll = com.carbit.carbox.CBCore.q0.I1I.f667Ooo;
        }
        lli1ll.m130Ooo(obj, null);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static void m345Ooo() {
        com.carbit.carbox.CBCore.a0.ILil.lLi1LL<IInterface> lli1ll;
        IInterface iInterfaceM635O8oO888;
        LlLLL.m693O8oO888("ContentProviderDelegate", "init: ");
        m342O8oO888();
        Object objM803o8OOoO0 = com.carbit.carboxcore.IL1Iii.m803o8OOoO0();
        LlLLL.m693O8oO888("ContentProviderDelegate", "init: getContentResolver.call(\"content://settings\")");
        com.carbit.carboxcore.IL1Iii.m79800oOOo().getContentResolver().call(Uri.parse("content://settings"), "", (String) null, (Bundle) null);
        for (Object obj : ((ArrayMap) iILLL1.f11800oOOo.m125O8oO888(objM803o8OOoO0)).values()) {
            String[] strArrM125O8oO888 = iILLL1.lLi1LL.f151Ooo.m125O8oO888(obj);
            if (strArrM125O8oO888 != null && strArrM125O8oO888.length > 0) {
                String str = strArrM125O8oO888[0];
                Set<String> set = f486O8oO888;
                if (!set.contains(str)) {
                    set.add(str);
                    IInterface iInterfaceM125O8oO888 = iILLL1.lLi1LL.f150O8.m125O8oO888(obj);
                    if (TextUtils.equals(str, "settings") || TextUtils.equals(str, SVGParser.XML_STYLESHEET_ATTR_MEDIA) || TextUtils.equals(str, "telephony")) {
                        lli1ll = iILLL1.lLi1LL.f150O8;
                        iInterfaceM635O8oO888 = new com.carbit.carbox.CBCore.u.ILil().m635O8oO888(iInterfaceM125O8oO888, com.carbit.carboxcore.IL1Iii.Oo());
                    } else {
                        lli1ll = iILLL1.lLi1LL.f150O8;
                        iInterfaceM635O8oO888 = new com.carbit.carbox.CBCore.u.IL1Iii().m634O8oO888(iInterfaceM125O8oO888, com.carbit.carboxcore.IL1Iii.Oo());
                    }
                    lli1ll.m130Ooo(obj, iInterfaceM635O8oO888);
                    iILLL1.lLi1LL.f151Ooo.m130Ooo(obj, new String[]{str});
                }
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m342O8oO888() {
        LlLLL.m693O8oO888("ContentProviderDelegate", "clearSettingProvider");
        Object objM128Ooo = com.carbit.carbox.CBCore.q0.iILLL1.f675Ooo.m128Ooo();
        if (objM128Ooo != null) {
            m343O8oO888(objM128Ooo);
        }
        Object objM128Ooo2 = lLi1LL.f677Ooo.m128Ooo();
        if (objM128Ooo2 != null) {
            m343O8oO888(objM128Ooo2);
        }
        Object objM128Ooo3 = com.carbit.carbox.CBCore.q0.ILil.f671Ooo.m128Ooo();
        if (objM128Ooo3 != null) {
            m343O8oO888(objM128Ooo3);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m344O8oO888(Object obj, String str) {
        IInterface iInterfaceM635O8oO888;
        IInterface iInterfaceM125O8oO888 = (IL.m763o0O0O() ? com.carbit.carbox.CBCore.e0.lLi1LL.f294Ooo : Lil.IL1Iii.f78O8).m125O8oO888(obj);
        LlLLL.m693O8oO888("ContentProviderDelegate", "update: auth=" + str + ", holder=" + obj + ", iInterface=" + iInterfaceM125O8oO888);
        if (iInterfaceM125O8oO888 instanceof Proxy) {
            LlLLL.m693O8oO888("ContentProviderDelegate", "update: return, iInterface instanceof Proxy");
            return;
        }
        str.hashCode();
        switch (str) {
            case "media":
            case "telephony":
            case "settings":
                iInterfaceM635O8oO888 = new com.carbit.carbox.CBCore.u.ILil().m635O8oO888(iInterfaceM125O8oO888, com.carbit.carboxcore.IL1Iii.Oo());
                break;
            default:
                iInterfaceM635O8oO888 = new com.carbit.carbox.CBCore.u.IL1Iii().m634O8oO888(iInterfaceM125O8oO888, com.carbit.carboxcore.IL1Iii.Oo());
                break;
        }
        LlLLL.m693O8oO888("ContentProviderDelegate", "update: bContentProvider=" + iInterfaceM635O8oO888);
        (IL.m763o0O0O() ? com.carbit.carbox.CBCore.e0.lLi1LL.f294Ooo : Lil.IL1Iii.f78O8).m130Ooo(obj, iInterfaceM635O8oO888);
    }
}
