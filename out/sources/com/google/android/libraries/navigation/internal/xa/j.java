package com.google.android.libraries.navigation.internal.xa;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f39164a = new j();

    private j() {
    }

    public static final File a(Uri uri) throws com.google.android.libraries.navigation.internal.xc.d {
        if (!uri.getScheme().equals("file")) {
            throw new com.google.android.libraries.navigation.internal.xc.d("Scheme must be 'file'");
        }
        if (!TextUtils.isEmpty(uri.getQuery())) {
            throw new com.google.android.libraries.navigation.internal.xc.d("Did not expect uri to have query");
        }
        if (TextUtils.isEmpty(uri.getAuthority())) {
            return new File(uri.getPath());
        }
        throw new com.google.android.libraries.navigation.internal.xc.d("Did not expect uri to have authority");
    }
}
