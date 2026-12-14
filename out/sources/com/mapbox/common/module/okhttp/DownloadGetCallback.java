package com.mapbox.common.module.okhttp;

import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.DownloadError;
import com.mapbox.common.DownloadErrorCode;
import com.mapbox.common.DownloadOptions;
import com.mapbox.common.DownloadState;
import com.mapbox.common.DownloadStatus;
import com.mapbox.common.DownloadStatusCallback;
import com.mapbox.common.HttpHeaders;
import com.mapbox.common.HttpMethod;
import com.mapbox.common.HttpRequest;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpResponseData;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.Call;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.g;
import okio.h;
import okio.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class DownloadGetCallback implements CallbackWrapper.RequestCallback {
    private static final int DOWNLOAD_CHUNK_SIZE_IN_BYTES = 131072;
    private static final String TAG = "MBDownloadGetCallback";
    private final DownloadStatusCallback callback;
    private final long downloadId;
    private final long fileSize;
    private final DownloadOptions options;
    private final MapboxOkHttpService service;

    DownloadGetCallback(@NonNull DownloadOptions downloadOptions, @NonNull DownloadStatusCallback downloadStatusCallback, long j7, long j8, MapboxOkHttpService mapboxOkHttpService) {
        this.options = downloadOptions;
        this.callback = downloadStatusCallback;
        this.downloadId = j7;
        this.fileSize = j8;
        this.service = mapboxOkHttpService;
    }

    private void deleteFileWithEtag(String str) {
        new File(str).getAbsoluteFile().delete();
    }

    private void runCallback(@NonNull DownloadState downloadState, @Nullable DownloadError downloadError, @Nullable Long l6, long j7, long j8, @Nullable Expected<HttpRequestError, HttpResponseData> expected) {
        this.callback.run(new DownloadStatus(this.downloadId, downloadState, downloadError, l6, j7, j8, this.options, expected));
    }

    private void storeResumeDataIfExists(@NonNull String str, @NonNull HashMap<String, String> map, @NonNull String str2) throws JSONException, IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(new File(str)));
        try {
            String str3 = map.get("etag");
            JSONObject jSONObject = new JSONObject();
            if (str3 != null) {
                jSONObject.put("etag", str3);
            }
            jSONObject.put("url", str2);
            bufferedWriter.write(jSONObject.toString());
        } finally {
            bufferedWriter.close();
        }
    }

    public long getFreeMemoryInBytes(String str) {
        StatFs statFs = new StatFs(str);
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    @Override // com.mapbox.common.module.okhttp.CallbackWrapper.RequestCallback
    public void onFailure(@NonNull HttpRequestError httpRequestError) {
        runCallback(DownloadState.FAILED, new DownloadError(DownloadErrorCode.NETWORK_ERROR, "Error happened during okhttp download session: " + httpRequestError.getMessage()), 0L, 0L, 0L, ExpectedFactory.createError(httpRequestError));
    }

    @Override // com.mapbox.common.module.okhttp.CallbackWrapper.RequestCallback
    public void onResponse(@NonNull Call call, @NonNull Response response) {
        Long l6;
        long j7;
        long j8;
        long j9;
        long j10;
        long j11;
        boolean resume = this.options.getResume();
        HashMap<String, String> mapGenerateOutputHeaders = MapboxOkHttpService.generateOutputHeaders(response);
        int iCode = response.code();
        if (iCode != 206) {
            if (iCode == 416 && resume) {
                this.options.setResume(false);
                Request requestBuildRequest = MapboxOkHttpService.buildRequest(this.options.getRequest());
                DownloadGetCallback downloadGetCallback = new DownloadGetCallback(this.options, this.callback, this.downloadId, this.fileSize, this.service);
                HttpRequest request = this.options.getRequest();
                this.service.addDownloadCall(requestBuildRequest, downloadGetCallback, this.downloadId, Long.valueOf(request.getTimeout()), request.getNetworkRestriction());
                return;
            }
            if (resume) {
                Log.w(TAG, "Full content received, but resume has been requested. Overwriting file from the beginning");
            }
            resume = false;
        }
        long j12 = this.fileSize;
        ResponseBody responseBodyBody = response.body();
        Long lValueOf = (responseBodyBody == null || responseBodyBody.getContentLength() <= 0) ? null : Long.valueOf(responseBodyBody.getContentLength());
        long j13 = 0;
        if (this.options.getRequest().getMethod() == HttpMethod.HEAD || iCode == 304) {
            l6 = lValueOf;
            j7 = 0;
            j8 = j12;
        } else {
            File file = new File(this.options.getLocalPath());
            if (lValueOf != null) {
                try {
                    long freeMemoryInBytes = getFreeMemoryInBytes(file.getParent());
                    if (freeMemoryInBytes < lValueOf.longValue()) {
                        runCallback(DownloadState.FAILED, new DownloadError(DownloadErrorCode.FILE_SYSTEM_ERROR, "Not enough memory. Available: " + freeMemoryInBytes + " required: " + lValueOf), lValueOf, 0L, 0L, null);
                        return;
                    }
                } catch (Exception e7) {
                    runCallback(DownloadState.FAILED, new DownloadError(DownloadErrorCode.FILE_SYSTEM_ERROR, "Unable to open the file: " + e7), lValueOf, 0L, 0L, null);
                    return;
                }
            }
            String str = this.options.getLocalPath() + ".rd";
            try {
                storeResumeDataIfExists(str, mapGenerateOutputHeaders, this.options.getRequest().getUrl());
                long j14 = j12;
                l6 = lValueOf;
                runCallback(DownloadState.DOWNLOADING, null, lValueOf, j12, 0L, null);
                h source = responseBodyBody.getSource();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file, resume);
                    g gVarC = q.c(q.h(fileOutputStream));
                    while (true) {
                        j11 = j14;
                        try {
                            long j15 = source.read(gVarC.E(), PlaybackStateCompat.ACTION_PREPARE_FROM_URI);
                            if (j15 == -1) {
                                break;
                            }
                            j14 = j11 + j15;
                            j13 += j15;
                            gVarC.R();
                            FileOutputStream fileOutputStream2 = fileOutputStream;
                            runCallback(DownloadState.DOWNLOADING, null, l6, j14, j13, null);
                            fileOutputStream = fileOutputStream2;
                        } catch (Exception e8) {
                            e = e8;
                            j10 = j11;
                            j9 = j13;
                        }
                        runCallback(DownloadState.FAILED, new DownloadError(DownloadErrorCode.FILE_SYSTEM_ERROR, "Error happened during fs operation: " + e), l6, j10, j9, null);
                        return;
                    }
                    FileOutputStream fileOutputStream3 = fileOutputStream;
                    gVarC.W(source);
                    gVarC.flush();
                    fileOutputStream3.getFD().sync();
                    gVarC.close();
                    fileOutputStream3.close();
                    deleteFileWithEtag(str);
                    j8 = j11;
                    j7 = j13;
                } catch (Exception e9) {
                    e = e9;
                    j9 = j13;
                    j10 = j14;
                }
            } catch (Exception e10) {
                runCallback(DownloadState.FAILED, new DownloadError(DownloadErrorCode.FILE_SYSTEM_ERROR, "Error happened during fs operation: " + e10), lValueOf, 0L, 0L, null);
                return;
            }
        }
        Expected<HttpRequestError, HttpResponseData> expectedCreateValue = ExpectedFactory.createValue(new HttpResponseData(mapGenerateOutputHeaders, iCode, new byte[0]));
        if (this.options.getRequest().getMethod() != HttpMethod.HEAD) {
            runCallback(DownloadState.FINISHED, null, Long.valueOf(j8), j8, j7, expectedCreateValue);
        } else {
            String str2 = mapGenerateOutputHeaders.get(HttpHeaders.CONTENT_LENGTH);
            runCallback(DownloadState.FINISHED, null, str2 != null ? Long.valueOf(Long.parseLong(str2)) : l6, j8, j7, expectedCreateValue);
        }
    }
}
