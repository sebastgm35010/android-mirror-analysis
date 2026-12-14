package com.mapbox.common.module.okhttp;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.d0;
import okio.g;
import okio.q;

/* JADX INFO: loaded from: classes5.dex */
public class CountingFileRequestBody extends RequestBody {
    private static final int SEGMENT_SIZE = 2048;
    private final UploadPostCallback callback;
    private final MediaType contentType;
    private final File file;

    public CountingFileRequestBody(@NonNull File file, @NonNull MediaType mediaType, @NonNull UploadPostCallback uploadPostCallback) {
        this.file = file;
        this.contentType = mediaType;
        this.callback = uploadPostCallback;
    }

    @Override // okhttp3.RequestBody
    @NonNull
    public long contentLength() {
        return this.file.length();
    }

    @Override // okhttp3.RequestBody
    @NonNull
    /* JADX INFO: renamed from: contentType */
    public MediaType getContentType() {
        return this.contentType;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@NonNull g gVar) throws IOException {
        d0 d0VarK = q.k(this.file);
        long j7 = 0;
        while (true) {
            try {
                long j8 = d0VarK.read(gVar.E(), PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH);
                if (j8 == -1) {
                    d0VarK.close();
                    return;
                } else {
                    j7 += j8;
                    gVar.flush();
                    this.callback.onProgress(j7, j8);
                }
            } catch (Throwable th) {
                if (d0VarK != null) {
                    try {
                        d0VarK.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }
}
