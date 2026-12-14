package com.mapbox.common.module.okhttp;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadResumeData {
    private final String etag;
    private final String url;

    DownloadResumeData(@Nullable String str, @Nullable String str2) {
        this.etag = str;
        this.url = str2;
    }

    @Nullable
    String getEtag() {
        return this.etag;
    }

    @Nullable
    String getUrl() {
        return this.url;
    }
}
