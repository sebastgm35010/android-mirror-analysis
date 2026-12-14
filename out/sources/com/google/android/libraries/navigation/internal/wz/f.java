package com.google.android.libraries.navigation.internal.wz;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.libraries.navigation.internal.ya.bj;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f39140a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f39141b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f39142c = new ArrayList();

    public f(List list, List list2, List list3) {
        com.google.android.libraries.navigation.internal.xg.a aVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.xg.a aVar2 = (com.google.android.libraries.navigation.internal.xg.a) it.next();
            if (!TextUtils.isEmpty(aVar2.e()) && (aVar = (com.google.android.libraries.navigation.internal.xg.a) this.f39140a.put(aVar2.e(), aVar2)) != null) {
                throw new IllegalArgumentException("Cannot override Backend " + aVar.getClass().getCanonicalName() + " with " + aVar2.getClass().getCanonicalName());
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            com.google.android.libraries.navigation.internal.xh.a aVar3 = (com.google.android.libraries.navigation.internal.xh.a) it2.next();
            if (!TextUtils.isEmpty(com.google.android.libraries.navigation.internal.xh.a.b()) && ((com.google.android.libraries.navigation.internal.xh.a) this.f39141b.put(com.google.android.libraries.navigation.internal.xh.a.b(), aVar3)) != null) {
                throw new IllegalArgumentException("Cannot to override Transform " + com.google.android.libraries.navigation.internal.xh.a.class.getCanonicalName() + " with " + aVar3.getClass().getCanonicalName());
            }
        }
        this.f39142c.addAll(list3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final d a(Uri uri) throws IOException {
        em emVar = new em();
        em emVar2 = new em();
        String encodedFragment = uri.getEncodedFragment();
        er erVarN = (TextUtils.isEmpty(encodedFragment) || !encodedFragment.startsWith("transform=")) ? lr.f40142a : er.n(bj.d("+").a().g(encodedFragment.substring(10)));
        int size = erVarN.size();
        for (int i7 = 0; i7 < size; i7++) {
            String str = (String) erVarN.get(i7);
            Matcher matcher = com.google.android.libraries.navigation.internal.xd.e.f39172a.matcher(str);
            if (!matcher.matches()) {
                throw new IllegalArgumentException("Invalid fragment spec: ".concat(String.valueOf(str)));
            }
            emVar2.h(matcher.group(1));
        }
        er erVarG = emVar2.g();
        int i8 = ((lr) erVarG).f40144c;
        for (int i9 = 0; i9 < i8; i9++) {
            String str2 = (String) erVarG.get(i9);
            com.google.android.libraries.navigation.internal.xh.a aVar = (com.google.android.libraries.navigation.internal.xh.a) this.f39141b.get(str2);
            if (aVar == null) {
                throw new com.google.android.libraries.navigation.internal.xc.f("No such transform: " + str2 + ": " + String.valueOf(uri));
            }
            emVar.h(aVar);
        }
        er erVarH = emVar.g().h();
        c cVar = new c();
        cVar.f39129a = this;
        String scheme = uri.getScheme();
        com.google.android.libraries.navigation.internal.xg.a aVar2 = (com.google.android.libraries.navigation.internal.xg.a) this.f39140a.get(scheme);
        if (aVar2 == null) {
            throw new com.google.android.libraries.navigation.internal.xc.f(String.format("Cannot open, unregistered backend: %s", scheme));
        }
        cVar.f39130b = aVar2;
        cVar.f39132d = this.f39142c;
        cVar.f39131c = erVarH;
        cVar.f39133e = uri;
        if (!erVarH.isEmpty()) {
            ArrayList arrayList = new ArrayList(uri.getPathSegments());
            if (!arrayList.isEmpty() && !uri.getPath().endsWith("/")) {
                String strA = (String) arrayList.get(arrayList.size() - 1);
                ListIterator<E> listIterator = erVarH.listIterator(erVarH.size());
                while (listIterator.hasPrevious()) {
                    strA = com.google.android.libraries.navigation.internal.xh.a.a(strA);
                }
                arrayList.set(arrayList.size() - 1, strA);
                uri = uri.buildUpon().path(TextUtils.join("/", arrayList)).encodedFragment(null).build();
            }
        }
        cVar.f39134f = uri;
        return new d(cVar);
    }

    public final Object b(Uri uri, e eVar) throws IOException {
        return eVar.a(a(uri));
    }

    public final void c(Uri uri, Uri uri2) throws IOException {
        d dVarA = a(uri);
        com.google.android.libraries.navigation.internal.xg.a aVar = dVarA.f39135a;
        d dVarA2 = a(uri2);
        if (aVar != dVarA2.f39135a) {
            throw new com.google.android.libraries.navigation.internal.xc.f("Cannot rename file across backends");
        }
        dVarA.f39135a.g(dVarA.f39139e, dVarA2.f39139e);
    }

    public final boolean d(Uri uri) throws IOException {
        d dVarA = a(uri);
        return dVarA.f39135a.f(dVarA.f39139e);
    }
}
