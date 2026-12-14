package com.google.android.libraries.navigation.internal.gu;

import java.net.MalformedURLException;
import java.net.URL;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX INFO: loaded from: classes4.dex */
public class a implements com.google.android.libraries.navigation.internal.gj.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f25259a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.gu.a");

    public static URL b(String str) {
        try {
            URL url = new URL("https://mobilemaps-pa.googleapis.com:443");
            if (!url.getProtocol().equals("https")) {
                ((com.google.android.libraries.navigation.internal.ye.h) f25259a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(FtpReply.REPLY_553_REQUESTED_ACTION_NOT_TAKEN_FILE_NAME_NOT_ALLOWED)).s("https is required for service address: %s", "https://mobilemaps-pa.googleapis.com:443");
            }
            return url;
        } catch (MalformedURLException e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) f25259a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(554)).s("Invalid gRPC service address: %s", "https://mobilemaps-pa.googleapis.com:443");
            throw new IllegalArgumentException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gj.a
    public final URL a() {
        return b("https://mobilemaps-pa.googleapis.com:443");
    }
}
