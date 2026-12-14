package com.mapbox.common.module.okhttp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.net.HttpHeaders;
import com.mapbox.common.DownloadError;
import com.mapbox.common.DownloadErrorCode;
import com.mapbox.common.DownloadOptions;
import com.mapbox.common.DownloadState;
import com.mapbox.common.DownloadStatus;
import com.mapbox.common.DownloadStatusCallback;
import com.mapbox.common.HttpRequest;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadRunnable implements Runnable {
    private DownloadStatusCallback callback;
    private long id;
    private DownloadOptions options;
    private MapboxOkHttpService service;

    public DownloadRunnable(@NonNull DownloadOptions downloadOptions, @NonNull DownloadStatusCallback downloadStatusCallback, long j7, @NonNull MapboxOkHttpService mapboxOkHttpService) {
        this.options = downloadOptions;
        this.callback = downloadStatusCallback;
        this.id = j7;
        this.service = mapboxOkHttpService;
    }

    private DownloadResumeData readResumeDataFromFile(String str) {
        String string;
        String string2;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(str)));
            StringBuilder sb = new StringBuilder();
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                sb.append(line);
                sb.append("\n");
            }
            bufferedReader.close();
            JSONObject jSONObject = new JSONObject(sb.toString());
            string = jSONObject.getString("etag");
            string2 = jSONObject.getString("url");
        } catch (IOException | JSONException unused) {
            string = null;
            string2 = null;
        }
        return new DownloadResumeData(string, string2);
    }

    private void runCallback(@NonNull DownloadState downloadState, @Nullable DownloadError downloadError, @Nullable Long l6) {
        this.callback.run(new DownloadStatus(this.id, downloadState, downloadError, l6, 0L, 0L, this.options, null));
    }

    @Override // java.lang.Runnable
    public void run() {
        long j7;
        runCallback(DownloadState.PENDING, null, null);
        HttpRequest request = this.options.getRequest();
        DownloadResumeData resumeDataFromFile = readResumeDataFromFile(this.options.getLocalPath() + ".rd");
        if (this.options.getResume() && resumeDataFromFile.getEtag() != null && resumeDataFromFile.getUrl().equals(this.options.getRequest().getUrl())) {
            try {
                long length = new File(this.options.getLocalPath()).length();
                if (length != 0) {
                    HashMap<String, String> headers = request.getHeaders();
                    headers.put(HttpHeaders.RANGE, "bytes=" + String.valueOf(length) + "-");
                    headers.put(HttpHeaders.IF_RANGE, resumeDataFromFile.getEtag());
                    request.setHeaders(headers);
                }
                j7 = length;
            } catch (Exception e7) {
                runCallback(DownloadState.FAILED, new DownloadError(DownloadErrorCode.FILE_SYSTEM_ERROR, "Unable to open the file: " + e7.toString()), 0L);
                return;
            }
        } else {
            this.options.setResume(false);
            j7 = 0;
        }
        try {
            this.service.addDownloadCall(MapboxOkHttpService.buildRequest(request), new DownloadGetCallback(this.options, this.callback, this.id, j7, this.service), this.id, Long.valueOf(request.getTimeout()), request.getNetworkRestriction());
        } catch (Exception e8) {
            runCallback(DownloadState.FAILED, new DownloadError(DownloadErrorCode.NETWORK_ERROR, "Unable to send http request: " + e8.toString()), 0L);
        }
    }
}
