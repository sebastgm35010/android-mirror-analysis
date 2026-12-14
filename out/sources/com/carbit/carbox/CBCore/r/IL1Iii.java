package com.carbit.carbox.CBCore.r;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carboxcore.fake.provider.FileProvider;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static File m609O8oO888(Context context, Uri uri) {
        for (ProviderInfo providerInfo : com.carbit.carbox.CBCore.a.IL1Iii.m40O80Oo0O()) {
            try {
                LlLLL.m693O8oO888("FileProviderHandler", "convertFile: provider.authority=" + providerInfo.authority + ", uri=" + uri);
                File fileM1253O8oO888 = FileProvider.m1253O8oO888(context, providerInfo.authority, uri);
                StringBuilder sb = new StringBuilder();
                sb.append("convertFile: fileForUri=");
                sb.append(fileM1253O8oO888);
                LlLLL.m693O8oO888("FileProviderHandler", sb.toString());
                if (fileM1253O8oO888 != null && fileM1253O8oO888.exists()) {
                    return fileM1253O8oO888;
                }
            } catch (Exception e7) {
                LlLLL.m698Ooo("FileProviderHandler", "convertFile: uri=" + uri, e7);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static Uri m610Ooo(Context context, Uri uri) {
        if (IL.m758O()) {
            LlLLL.m693O8oO888("FileProviderHandler", "convertFileUri: origin uri=" + uri);
            File fileM609O8oO888 = m609O8oO888(context, uri);
            LlLLL.m693O8oO888("FileProviderHandler", "convertFileUri: file=" + fileM609O8oO888);
            if (fileM609O8oO888 == null) {
                return null;
            }
            uri = com.carbit.carboxcore.IL1Iii.m806().m441O8oO888(fileM609O8oO888.getAbsolutePath());
        }
        LlLLL.m693O8oO888("FileProviderHandler", "convertFileUri: converted uri=" + uri);
        return uri;
    }
}
