package com.mapbox.common.module.okhttp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpResponseData;
import com.mapbox.common.UploadError;
import com.mapbox.common.UploadErrorCode;
import com.mapbox.common.UploadState;
import com.mapbox.common.UploadStatus;
import com.mapbox.common.UploadStatusCallback;
import okhttp3.Call;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
class UploadPostCallback implements CallbackWrapper.RequestCallback {
    private final UploadStatusCallback callback;
    private final MapboxOkHttpService service;
    private final long uploadId;
    private long totalBytes = 0;
    private long sentBytes = 0;
    private long totalTransferredBytes = 0;

    UploadPostCallback(@NonNull UploadStatusCallback uploadStatusCallback, long j7, @NonNull MapboxOkHttpService mapboxOkHttpService) {
        this.callback = uploadStatusCallback;
        this.uploadId = j7;
        this.service = mapboxOkHttpService;
    }

    private void runCallback(@NonNull UploadState uploadState, @Nullable UploadError uploadError, @Nullable Expected<HttpRequestError, HttpResponseData> expected) {
        this.callback.run(new UploadStatus(this.uploadId, uploadState, uploadError, Long.valueOf(this.totalBytes), this.sentBytes, this.totalTransferredBytes, expected));
    }

    @Override // com.mapbox.common.module.okhttp.CallbackWrapper.RequestCallback
    public void onFailure(@NonNull HttpRequestError httpRequestError) {
        runCallback(UploadState.FAILED, new UploadError(UploadErrorCode.NETWORK_ERROR, "Error happened during okhttp upload session: " + httpRequestError.getMessage()), ExpectedFactory.createError(httpRequestError));
    }

    public void onProgress(long j7, long j8) {
        this.totalTransferredBytes = j7;
        this.sentBytes = j8;
        runCallback(UploadState.UPLOADING, null, null);
    }

    @Override // com.mapbox.common.module.okhttp.CallbackWrapper.RequestCallback
    public void onResponse(@NonNull Call call, @NonNull Response response) {
        runCallback(UploadState.FINISHED, null, ExpectedFactory.createValue(new HttpResponseData(MapboxOkHttpService.generateOutputHeaders(response), response.code(), new byte[0])));
    }

    public void setTotalBytes(long j7) {
        this.totalBytes = j7;
    }
}
