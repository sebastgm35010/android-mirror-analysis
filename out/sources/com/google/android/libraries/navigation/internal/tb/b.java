package com.google.android.libraries.navigation.internal.tb;

import java.io.IOException;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final a a(URL url) throws IOException {
        return new a((HttpsURLConnection) url.openConnection());
    }
}
