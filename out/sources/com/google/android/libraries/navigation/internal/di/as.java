package com.google.android.libraries.navigation.internal.di;

import com.google.android.libraries.navigation.internal.di.aq;
import java.util.Arrays;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public class as<T extends aq> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final aq f22636a;

    public as(aq aqVar) {
        this.f22636a = aqVar;
    }

    public aq d() {
        return this.f22636a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof as) {
            return com.google.android.libraries.navigation.internal.ya.am.a(this.f22636a, ((as) obj).f22636a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22636a});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g(EasyDriveProp.LOC, d());
        return akVarB.toString();
    }
}
