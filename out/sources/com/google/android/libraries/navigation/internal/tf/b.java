package com.google.android.libraries.navigation.internal.tf;

import com.google.android.libraries.navigation.internal.yc.jy;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f36494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f36495b = null;

    static {
        EnumMap enumMap = new EnumMap(a.class);
        a aVar = a.ON_CREATE;
        a aVar2 = a.ON_START;
        a aVar3 = a.ON_DESTROY;
        enumMap.put(aVar, EnumSet.of(aVar2, aVar3));
        a aVar4 = a.ON_RESUME;
        a aVar5 = a.ON_STOP;
        enumMap.put(aVar2, EnumSet.of(aVar4, aVar5));
        a aVar6 = a.ON_PAUSE;
        enumMap.put(aVar4, EnumSet.of(aVar6));
        enumMap.put(aVar6, EnumSet.of(aVar4, aVar5));
        enumMap.put(aVar5, EnumSet.of(aVar3, aVar2));
        enumMap.put(aVar3, EnumSet.noneOf(a.class));
        f36494a = jy.b(enumMap);
    }

    public final String a(a aVar) {
        a aVar2 = this.f36495b;
        if (aVar2 == null) {
            a aVar3 = a.ON_CREATE;
            if (aVar != aVar3) {
                return aVar.a() + " is invalid. Expecting " + aVar3.a();
            }
        } else {
            if (aVar == aVar2) {
                return String.valueOf(aVar2.a()).concat(" was already called");
            }
            Map map = f36494a;
            if (!map.containsKey(aVar2)) {
                return String.valueOf(this.f36495b.a()).concat(" is an unknown state");
            }
            if (!((Set) map.get(this.f36495b)).contains(aVar)) {
                return aVar.a() + " cannot follow a " + this.f36495b.a();
            }
        }
        this.f36495b = aVar;
        return null;
    }
}
