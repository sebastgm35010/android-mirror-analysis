package com.google.android.libraries.navigation.internal.wp;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.GuardedBy;
import androidx.collection.ArrayMap;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f38841a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("PhenotypeConstants.class")
    private static final ArrayMap f38842b = new ArrayMap();

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized Uri a(String str) {
        ArrayMap arrayMap = f38842b;
        Uri uri = (Uri) arrayMap.get(str);
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode(str))));
        arrayMap.put(str, uri2);
        return uri2;
    }

    public static String b(Context context, String str) {
        if (str.contains("#")) {
            throw new IllegalArgumentException("The passed in package cannot already have a subpackage: ".concat(str));
        }
        return str + "#" + context.getPackageName();
    }
}
