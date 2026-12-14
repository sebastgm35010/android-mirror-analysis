package com.mapbox.common.module.okhttp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.common.UploadError;
import com.mapbox.common.UploadErrorCode;
import com.mapbox.common.UploadOptions;
import com.mapbox.common.UploadState;
import com.mapbox.common.UploadStatus;
import com.mapbox.common.UploadStatusCallback;
import java.io.File;
import java.util.Locale;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes5.dex */
public class UploadRunnable implements Runnable {
    private static final String BOUNDARY = "--01ead4a5-7a67-4703-ad02-589886e00923";
    private final UploadStatusCallback callback;
    private final long id;
    private final UploadOptions options;
    private final MapboxOkHttpService service;

    public UploadRunnable(@NonNull UploadOptions uploadOptions, @NonNull UploadStatusCallback uploadStatusCallback, long j7, @NonNull MapboxOkHttpService mapboxOkHttpService) {
        this.options = uploadOptions;
        this.callback = uploadStatusCallback;
        this.id = j7;
        this.service = mapboxOkHttpService;
    }

    private void runCallback(@NonNull UploadState uploadState, @Nullable UploadError uploadError, @Nullable Long l6) {
        this.callback.run(new UploadStatus(this.id, uploadState, uploadError, l6, 0L, 0L, null));
    }

    @Override // java.lang.Runnable
    public void run() {
        Long lValueOf;
        Exception e7;
        runCallback(UploadState.PENDING, null, null);
        try {
            File file = new File(this.options.getFilePath());
            if (file.exists() && !file.isDirectory()) {
                long length = file.length() + ((long) this.options.getMetadata().length());
                lValueOf = Long.valueOf(length);
                try {
                    MediaType mediaType = MediaType.parse(this.options.getMediaType());
                    if (mediaType == null) {
                        runCallback(UploadState.FAILED, new UploadError(UploadErrorCode.FILE_SYSTEM_ERROR, "MediaType is not well-formed"), 0L);
                        return;
                    }
                    MultipartBody.Builder type = new MultipartBody.Builder(BOUNDARY).setType(MultipartBody.FORM);
                    if (!this.options.getMetadata().isEmpty()) {
                        type.addFormDataPart("attachments", null, RequestBody.create((MediaType) null, this.options.getMetadata()));
                    }
                    UploadPostCallback uploadPostCallback = new UploadPostCallback(this.callback, this.id, this.service);
                    type.addFormDataPart("file", file.getName(), new CountingFileRequestBody(file, mediaType, uploadPostCallback));
                    Request.Builder builderPost = new Request.Builder().url(this.options.getUrl()).tag(this.options.getUrl().toLowerCase(Locale.US)).post(type.build());
                    for (Map.Entry<String, String> entry : this.options.getHeaders().entrySet()) {
                        builderPost.addHeader(entry.getKey(), entry.getValue());
                    }
                    Request requestBuild = builderPost.build();
                    uploadPostCallback.setTotalBytes(length);
                    this.service.addUploadCall(requestBuild, uploadPostCallback, this.id, Long.valueOf(this.options.getTimeout()), this.options.getNetworkRestriction());
                    return;
                } catch (Exception e8) {
                    e7 = e8;
                    runCallback(UploadState.FAILED, new UploadError(UploadErrorCode.NETWORK_ERROR, "Unable to send upload request: " + e7.toString()), lValueOf);
                    return;
                }
            }
            this.callback.run(new UploadStatus(this.id, UploadState.FAILED, new UploadError(UploadErrorCode.FILE_SYSTEM_ERROR, "File does not exist or path is a directory."), 0L, 0L, 0L, null));
        } catch (Exception e9) {
            lValueOf = 0L;
            e7 = e9;
        }
    }
}
