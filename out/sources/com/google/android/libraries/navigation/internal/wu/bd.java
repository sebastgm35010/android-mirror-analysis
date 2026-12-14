package com.google.android.libraries.navigation.internal.wu;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class bd {
    public static final av a(String str, long j7, String str2, Set set, boolean z6) {
        final Class<Long> cls = Long.class;
        return new av("com.google.android.gms.maps", "BoomerangReliabilityManagement__recovery_crash_count_threshold", 3L, new g(true, set, new bc() { // from class: com.google.android.libraries.navigation.internal.wu.aw
            @Override // com.google.android.libraries.navigation.internal.wu.bc
            public final Object a(Object obj) {
                return Long.valueOf(Long.parseLong((String) obj));
            }
        }, new bc() { // from class: com.google.android.libraries.navigation.internal.wu.ax
            @Override // com.google.android.libraries.navigation.internal.wu.bc
            public final Object a(Object obj) {
                return (Long) cls.cast(obj);
            }
        }), true);
    }

    public static final av b(String str, String str2, String str3, Set set, boolean z6) {
        final Class<String> cls = String.class;
        return new av("com.google.android.gms.maps", str, str2, new g(true, set, new bc() { // from class: com.google.android.libraries.navigation.internal.wu.ba
            @Override // com.google.android.libraries.navigation.internal.wu.bc
            public final Object a(Object obj) {
                return (String) obj;
            }
        }, new bc() { // from class: com.google.android.libraries.navigation.internal.wu.bb
            @Override // com.google.android.libraries.navigation.internal.wu.bc
            public final Object a(Object obj) {
                return (String) cls.cast(obj);
            }
        }), true);
    }

    public static final av c(String str, boolean z6, String str2, Set set, boolean z7) {
        final Class<Boolean> cls = Boolean.class;
        return new av(str2, str, Boolean.valueOf(z6), new g(true, set, new bc() { // from class: com.google.android.libraries.navigation.internal.wu.ay
            @Override // com.google.android.libraries.navigation.internal.wu.bc
            public final Object a(Object obj) {
                return Boolean.valueOf(Boolean.parseBoolean((String) obj));
            }
        }, new bc() { // from class: com.google.android.libraries.navigation.internal.wu.az
            @Override // com.google.android.libraries.navigation.internal.wu.bc
            public final Object a(Object obj) {
                return (Boolean) cls.cast(obj);
            }
        }), true);
    }
}
