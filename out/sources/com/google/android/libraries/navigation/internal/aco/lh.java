package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public enum lh implements com.google.android.libraries.navigation.internal.adh.bm {
    ENTITY_TYPE_MY_LOCATION(0),
    ENTITY_TYPE_HOME(1),
    ENTITY_TYPE_WORK(2),
    ENTITY_TYPE_AD(3),
    ENTITY_TYPE_DEFAULT(4),
    ENTITY_TYPE_NICKNAME(5),
    ENTITY_TYPE_CONTACT(6);


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f14440h;

    lh(int i7) {
        this.f14440h = i7;
    }

    public static lh b(int i7) {
        switch (i7) {
            case 0:
                return ENTITY_TYPE_MY_LOCATION;
            case 1:
                return ENTITY_TYPE_HOME;
            case 2:
                return ENTITY_TYPE_WORK;
            case 3:
                return ENTITY_TYPE_AD;
            case 4:
                return ENTITY_TYPE_DEFAULT;
            case 5:
                return ENTITY_TYPE_NICKNAME;
            case 6:
                return ENTITY_TYPE_CONTACT;
            default:
                return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f14440h;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f14440h);
    }
}
