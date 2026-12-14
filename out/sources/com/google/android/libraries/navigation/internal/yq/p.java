package com.google.android.libraries.navigation.internal.yq;

import com.google.android.libraries.navigation.internal.yc.fu;
import com.mapbox.search.result.SearchAddress;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f40611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fu f40612b;

    public p(File file, o... oVarArr) {
        this.f40611a = file;
        this.f40612b = fu.o(oVarArr);
    }

    public final String toString() {
        fu fuVar = this.f40612b;
        return "Files.asByteSink(" + String.valueOf(this.f40611a) + SearchAddress.SEPARATOR + String.valueOf(fuVar) + ")";
    }
}
