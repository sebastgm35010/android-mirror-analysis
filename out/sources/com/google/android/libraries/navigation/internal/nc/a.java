package com.google.android.libraries.navigation.internal.nc;

import android.content.ContentResolver;
import android.content.Context;
import com.google.android.libraries.navigation.internal.ku.h;
import com.google.android.libraries.navigation.internal.lz.c;
import com.google.android.libraries.navigation.internal.lz.j;
import com.google.android.libraries.navigation.internal.lz.k;
import com.google.android.libraries.navigation.internal.lz.l;
import com.google.android.libraries.navigation.internal.lz.m;
import com.google.android.libraries.navigation.internal.yc.lw;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f29225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f29226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f29227c;

    public a(Context context, h hVar) {
        this.f29225a = context;
        this.f29227c = hVar;
        this.f29226b = context.getContentResolver();
    }

    private final boolean c() {
        return this.f29227c.f(this.f29225a, h.f27871b) == 0;
    }

    public final Map a(String... strArr) {
        if (!c()) {
            return lw.f40155b;
        }
        ContentResolver contentResolver = this.f29226b;
        try {
            j jVar = ((m) c.f28647a).f28657e;
            return j.a(contentResolver, strArr, new k() { // from class: com.google.android.libraries.navigation.internal.lz.h
                @Override // com.google.android.libraries.navigation.internal.lz.k
                public final Map a(int i7) {
                    return new TreeMap();
                }
            });
        } catch (l unused) {
            return new TreeMap();
        }
    }

    public final int b() {
        if (c()) {
            return c.a(this.f29226b);
        }
        return -1;
    }
}
