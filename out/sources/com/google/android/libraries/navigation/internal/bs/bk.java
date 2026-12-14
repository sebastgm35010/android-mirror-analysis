package com.google.android.libraries.navigation.internal.bs;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f21005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.adh.x f21006c;

    public bk(String str, List list, com.google.android.libraries.navigation.internal.adh.x xVar) {
        this.f21004a = str;
        this.f21005b = list;
        this.f21006c = xVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[text: ");
        sb.append(this.f21004a);
        sb.append(" cannedMessages(");
        for (z zVar : this.f21005b) {
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb.append(zVar);
        }
        sb.append(" )]");
        return sb.toString();
    }
}
