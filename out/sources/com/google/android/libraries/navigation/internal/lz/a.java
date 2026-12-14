package com.google.android.libraries.navigation.internal.lz;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.database.SQLException;
import android.net.Uri;
import android.os.RemoteException;
import android.provider.BaseColumns;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public class a implements BaseColumns {
    protected static String a(ContentResolver contentResolver, Uri uri, String str) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        String str2 = null;
        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
            return null;
        }
        try {
            try {
                Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, new String[]{EasyDriveProp.VALUE}, "name=?", new String[]{str}, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(0);
                            cursorQuery.close();
                            str2 = string;
                        } else {
                            cursorQuery.close();
                        }
                    } catch (Throwable th) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            } catch (SQLException | RemoteException unused) {
            }
            contentProviderClientAcquireUnstableContentProviderClient.release();
            return str2;
        } catch (Throwable th3) {
            contentProviderClientAcquireUnstableContentProviderClient.release();
            throw th3;
        }
    }
}
