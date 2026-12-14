package org.wlf.filedownloader.file_download;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes8.dex */
public class CloseConnectionTask implements Runnable {

    @Nullable
    private InputStream mInputStream;

    @Nullable
    private HttpURLConnection mURLConnection;

    public CloseConnectionTask(HttpURLConnection httpURLConnection, InputStream inputStream) {
        this.mURLConnection = httpURLConnection;
        this.mInputStream = inputStream;
    }

    @Override // java.lang.Runnable
    public void run() {
        InputStream inputStream = this.mInputStream;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.mURLConnection;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
