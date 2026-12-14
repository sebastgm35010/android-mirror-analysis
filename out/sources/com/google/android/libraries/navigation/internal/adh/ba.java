package com.google.android.libraries.navigation.internal.adh;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ba implements cw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ba f15115a = new ba();

    private ba() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cw
    public final cv a(Class cls) {
        if (!bi.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            Class clsAsSubclass = cls.asSubclass(bi.class);
            Map map = bi.al;
            bi biVar = (bi) map.get(clsAsSubclass);
            if (biVar == null) {
                try {
                    Class.forName(clsAsSubclass.getName(), true, clsAsSubclass.getClassLoader());
                    biVar = (bi) map.get(clsAsSubclass);
                } catch (ClassNotFoundException e7) {
                    throw new IllegalStateException("Class initialization cannot fail.", e7);
                }
            }
            if (biVar == null) {
                biVar = (bi) ((bi) em.i(clsAsSubclass)).H(6);
                if (biVar == null) {
                    throw new IllegalStateException();
                }
                map.put(clsAsSubclass, biVar);
            }
            return (cv) biVar.H(3);
        } catch (Exception e8) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e8);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cw
    public final boolean b(Class cls) {
        return bi.class.isAssignableFrom(cls);
    }
}
