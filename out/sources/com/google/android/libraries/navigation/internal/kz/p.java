package com.google.android.libraries.navigation.internal.kz;

import android.accounts.Account;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Account f28212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f28213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f28214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.lu.f f28217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f28218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f28219h;

    public p(Account account, Set set, Map map, String str, String str2, com.google.android.libraries.navigation.internal.lu.f fVar) {
        this.f28212a = account;
        Set setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.f28213b = setEmptySet;
        map = map == null ? Collections.emptyMap() : map;
        this.f28219h = map;
        this.f28215d = str;
        this.f28216e = str2;
        this.f28217f = fVar == null ? com.google.android.libraries.navigation.internal.lu.f.f28545b : fVar;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            Set set2 = ((o) it.next()).f28211a;
            hashSet.addAll(null);
        }
        this.f28214c = Collections.unmodifiableSet(hashSet);
    }
}
