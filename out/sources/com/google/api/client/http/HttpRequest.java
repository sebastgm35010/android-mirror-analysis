package com.google.api.client.http;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.api.client.util.Beta;
import com.google.api.client.util.IOUtils;
import com.google.api.client.util.LoggingStreamingContent;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sleeper;
import com.google.api.client.util.StreamingContent;
import com.google.api.client.util.StringUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpRequest {
    public static final String USER_AGENT_SUFFIX = "Google-HTTP-Java-Client/1.19.0 (gzip)";
    public static final String VERSION = "1.19.0";

    @Beta
    @Deprecated
    private BackOffPolicy backOffPolicy;
    private HttpContent content;
    private HttpEncoding encoding;
    private HttpExecuteInterceptor executeInterceptor;

    @Beta
    private HttpIOExceptionHandler ioExceptionHandler;
    private ObjectParser objectParser;
    private String requestMethod;
    private HttpResponseInterceptor responseInterceptor;
    private boolean suppressUserAgentSuffix;
    private final HttpTransport transport;
    private HttpUnsuccessfulResponseHandler unsuccessfulResponseHandler;
    private GenericUrl url;
    private HttpHeaders headers = new HttpHeaders();
    private HttpHeaders responseHeaders = new HttpHeaders();
    private int numRetries = 10;
    private int contentLoggingLimit = 16384;
    private boolean loggingEnabled = true;
    private boolean curlLoggingEnabled = true;
    private int connectTimeout = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
    private int readTimeout = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
    private boolean followRedirects = true;
    private boolean throwExceptionOnExecuteError = true;

    @Beta
    @Deprecated
    private boolean retryOnExecuteIOException = false;
    private Sleeper sleeper = Sleeper.DEFAULT;

    HttpRequest(HttpTransport httpTransport, String str) {
        this.transport = httpTransport;
        setRequestMethod(str);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0214 A[Catch: all -> 0x021d, TryCatch #4 {all -> 0x021d, blocks: (B:109:0x020e, B:111:0x0214, B:113:0x0218, B:118:0x0222, B:122:0x0234, B:124:0x0238, B:126:0x0242, B:129:0x024e, B:133:0x0257), top: B:169:0x020e }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0218 A[Catch: all -> 0x021d, TryCatch #4 {all -> 0x021d, blocks: (B:109:0x020e, B:111:0x0214, B:113:0x0218, B:118:0x0222, B:122:0x0234, B:124:0x0238, B:126:0x0242, B:129:0x024e, B:133:0x0257), top: B:169:0x020e }] */
    /* JADX WARN: Code duplicated, block: B:116:0x021f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0222 A[Catch: all -> 0x021d, TryCatch #4 {all -> 0x021d, blocks: (B:109:0x020e, B:111:0x0214, B:113:0x0218, B:118:0x0222, B:122:0x0234, B:124:0x0238, B:126:0x0242, B:129:0x024e, B:133:0x0257), top: B:169:0x020e }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0230  */
    /* JADX WARN: Code duplicated, block: B:121:0x0232  */
    /* JADX WARN: Code duplicated, block: B:133:0x0257 A[Catch: all -> 0x021d, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x021d, blocks: (B:109:0x020e, B:111:0x0214, B:113:0x0218, B:118:0x0222, B:122:0x0234, B:124:0x0238, B:126:0x0242, B:129:0x024e, B:133:0x0257), top: B:169:0x020e }] */
    /* JADX WARN: Code duplicated, block: B:137:0x025f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x0261  */
    /* JADX WARN: Code duplicated, block: B:139:0x0263  */
    /* JADX WARN: Code duplicated, block: B:144:0x026b  */
    /* JADX WARN: Code duplicated, block: B:146:0x026f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0289  */
    /* JADX WARN: Code duplicated, block: B:159:0x028a A[LOOP:0: B:10:0x0022->B:159:0x028a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:163:0x024e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x020e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0269 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x0109  */
    /* JADX WARN: Code duplicated, block: B:55:0x0116  */
    /* JADX WARN: Code duplicated, block: B:56:0x011b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0120  */
    /* JADX WARN: Code duplicated, block: B:60:0x0122  */
    /* JADX WARN: Code duplicated, block: B:62:0x012a  */
    /* JADX WARN: Code duplicated, block: B:63:0x012f  */
    /* JADX WARN: Code duplicated, block: B:66:0x013f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0163  */
    /* JADX WARN: Code duplicated, block: B:70:0x016b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0187  */
    /* JADX WARN: Code duplicated, block: B:73:0x018b  */
    /* JADX WARN: Code duplicated, block: B:75:0x019d  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d1  */
    public HttpResponse execute() throws IOException {
        StringBuilder sb;
        StringBuilder sb2;
        String userAgent;
        HttpContent httpContent;
        int i7;
        StreamingContent streamingContent;
        boolean z6;
        HttpResponse httpResponse;
        HttpIOExceptionHandler httpIOExceptionHandler;
        HttpUnsuccessfulResponseHandler httpUnsuccessfulResponseHandler;
        boolean zHandleResponse;
        boolean z7;
        BackOffPolicy backOffPolicy;
        long nextBackOffMillis;
        HttpResponseInterceptor httpResponseInterceptor;
        boolean z8;
        LowLevelHttpResponse lowLevelHttpResponseExecute;
        String type;
        StreamingContent loggingStreamingContent;
        HttpEncoding httpEncoding;
        String name;
        HttpEncodingStreamingContent httpEncodingStreamingContent;
        long jComputeLength;
        StreamingContent streamingContent2;
        String str;
        HttpRequest httpRequest = this;
        int i8 = 1;
        Preconditions.checkArgument(httpRequest.numRetries >= 0);
        int i9 = httpRequest.numRetries;
        BackOffPolicy backOffPolicy2 = httpRequest.backOffPolicy;
        if (backOffPolicy2 != null) {
            backOffPolicy2.reset();
        }
        Preconditions.checkNotNull(httpRequest.requestMethod);
        Preconditions.checkNotNull(httpRequest.url);
        int i10 = i9;
        HttpResponse httpResponse2 = null;
        while (true) {
            if (httpResponse2 != null) {
                httpResponse2.ignore();
            }
            HttpExecuteInterceptor httpExecuteInterceptor = httpRequest.executeInterceptor;
            if (httpExecuteInterceptor != null) {
                httpExecuteInterceptor.intercept(httpRequest);
            }
            String strBuild = httpRequest.url.build();
            LowLevelHttpRequest lowLevelHttpRequestBuildRequest = httpRequest.transport.buildRequest(httpRequest.requestMethod, strBuild);
            Logger logger = HttpTransport.LOGGER;
            int i11 = (httpRequest.loggingEnabled && logger.isLoggable(Level.CONFIG)) ? i8 : 0;
            try {
                try {
                    if (i11 != 0) {
                        sb = new StringBuilder();
                        sb.append("-------------- REQUEST  --------------");
                        String str2 = StringUtils.LINE_SEPARATOR;
                        sb.append(str2);
                        sb.append(httpRequest.requestMethod);
                        sb.append(' ');
                        sb.append(strBuild);
                        sb.append(str2);
                        if (httpRequest.curlLoggingEnabled) {
                            sb2 = new StringBuilder("curl -v --compressed");
                            if (!httpRequest.requestMethod.equals("GET")) {
                                sb2.append(" -X ");
                                sb2.append(httpRequest.requestMethod);
                            }
                        }
                        userAgent = httpRequest.headers.getUserAgent();
                        if (!httpRequest.suppressUserAgentSuffix) {
                            if (userAgent == null) {
                                httpRequest.headers.setUserAgent(USER_AGENT_SUFFIX);
                            } else {
                                HttpHeaders httpHeaders = httpRequest.headers;
                                StringBuilder sb3 = new StringBuilder(userAgent.length() + i8 + USER_AGENT_SUFFIX.length());
                                sb3.append(userAgent);
                                sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                                sb3.append(USER_AGENT_SUFFIX);
                                httpHeaders.setUserAgent(sb3.toString());
                            }
                        }
                        HttpHeaders.serializeHeaders(httpRequest.headers, sb, sb2, logger, lowLevelHttpRequestBuildRequest);
                        if (!httpRequest.suppressUserAgentSuffix) {
                            httpRequest.headers.setUserAgent(userAgent);
                        }
                        httpContent = httpRequest.content;
                        if (httpContent != null || httpContent.retrySupported()) {
                            i7 = i8;
                        } else {
                            i7 = 0;
                        }
                        if (httpContent != null) {
                            type = httpRequest.content.getType();
                            loggingStreamingContent = httpContent;
                            if (i11 != 0) {
                                loggingStreamingContent = new LoggingStreamingContent(httpContent, logger, Level.CONFIG, httpRequest.contentLoggingLimit);
                            }
                            httpEncoding = httpRequest.encoding;
                            if (httpEncoding == null) {
                                jComputeLength = httpRequest.content.getLength();
                                name = null;
                                streamingContent2 = loggingStreamingContent;
                            } else {
                                name = httpEncoding.getName();
                                httpEncodingStreamingContent = new HttpEncodingStreamingContent(loggingStreamingContent, httpRequest.encoding);
                                if (i7 != 0) {
                                    jComputeLength = IOUtils.computeLength(httpEncodingStreamingContent);
                                } else {
                                    jComputeLength = -1;
                                }
                                streamingContent2 = httpEncodingStreamingContent;
                            }
                            if (i11 != 0) {
                                if (type == null) {
                                    if (type.length() != 0) {
                                        str = "Content-Type: ".concat(type);
                                    } else {
                                        str = new String("Content-Type: ");
                                    }
                                    sb.append(str);
                                    sb.append(StringUtils.LINE_SEPARATOR);
                                    if (sb2 != null) {
                                        String strValueOf = String.valueOf(str);
                                        StringBuilder sb4 = new StringBuilder(strValueOf.length() + 6);
                                        sb4.append(" -H '");
                                        sb4.append(strValueOf);
                                        sb4.append("'");
                                        sb2.append(sb4.toString());
                                    }
                                }
                                if (jComputeLength >= 0) {
                                    StringBuilder sb5 = new StringBuilder(36);
                                    sb5.append("Content-Length: ");
                                    sb5.append(jComputeLength);
                                    sb.append(sb5.toString());
                                    sb.append(StringUtils.LINE_SEPARATOR);
                                }
                            } else {
                                i10 = i10;
                            }
                            if (sb2 != null) {
                                sb2.append(" -d '@-'");
                            }
                            lowLevelHttpRequestBuildRequest.setContentType(type);
                            lowLevelHttpRequestBuildRequest.setContentEncoding(name);
                            lowLevelHttpRequestBuildRequest.setContentLength(jComputeLength);
                            lowLevelHttpRequestBuildRequest.setStreamingContent(streamingContent2);
                            streamingContent = streamingContent2;
                        } else {
                            i10 = i10;
                            streamingContent = httpContent;
                        }
                        if (i11 != 0) {
                            logger.config(sb.toString());
                            if (sb2 != null) {
                                sb2.append(" -- '");
                                sb2.append(strBuild.replaceAll("'", "'\"'\"'"));
                                sb2.append("'");
                                if (streamingContent != null) {
                                    sb2.append(" << $$$");
                                }
                                logger.config(sb2.toString());
                            }
                        }
                        if (i7 != 0 || i10 <= 0) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        httpRequest = this;
                        lowLevelHttpRequestBuildRequest.setTimeout(httpRequest.connectTimeout, httpRequest.readTimeout);
                        lowLevelHttpResponseExecute = lowLevelHttpRequestBuildRequest.execute();
                        httpResponse = new HttpResponse(httpRequest, lowLevelHttpResponseExecute);
                        e = null;
                        if (httpResponse == null) {
                            try {
                                if (httpResponse.isSuccessStatusCode()) {
                                    if (httpResponse == null) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    z7 = z6 & z8;
                                } else {
                                    httpUnsuccessfulResponseHandler = httpRequest.unsuccessfulResponseHandler;
                                    if (httpUnsuccessfulResponseHandler != null) {
                                        zHandleResponse = httpUnsuccessfulResponseHandler.handleResponse(httpRequest, httpResponse, z6);
                                    } else {
                                        zHandleResponse = false;
                                    }
                                    if (!zHandleResponse) {
                                        if (!httpRequest.handleRedirect(httpResponse.getStatusCode(), httpResponse.getHeaders())) {
                                            zHandleResponse = true;
                                        } else if (z6 && (backOffPolicy = httpRequest.backOffPolicy) != null && backOffPolicy.isBackOffRequired(httpResponse.getStatusCode())) {
                                            nextBackOffMillis = httpRequest.backOffPolicy.getNextBackOffMillis();
                                            if (nextBackOffMillis != -1) {
                                                try {
                                                    httpRequest.sleeper.sleep(nextBackOffMillis);
                                                } catch (InterruptedException unused) {
                                                }
                                                zHandleResponse = true;
                                            }
                                        }
                                    }
                                    z7 = z6 & zHandleResponse;
                                    if (z7) {
                                        httpResponse.ignore();
                                    }
                                }
                            } catch (Throwable th) {
                                httpResponse.disconnect();
                                throw th;
                            }
                        } else {
                            if (httpResponse == null) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            z7 = z6 & z8;
                        }
                        i10--;
                        if (!z7) {
                            if (httpResponse != null) {
                                throw e;
                            }
                            httpResponseInterceptor = httpRequest.responseInterceptor;
                            if (httpResponseInterceptor != null) {
                                httpResponseInterceptor.interceptResponse(httpResponse);
                            }
                            if (httpRequest.throwExceptionOnExecuteError || httpResponse.isSuccessStatusCode()) {
                                return httpResponse;
                            }
                            try {
                                throw new HttpResponseException(httpResponse);
                            } catch (Throwable th2) {
                                httpResponse.disconnect();
                                throw th2;
                            }
                        }
                        httpResponse2 = httpResponse;
                        i8 = 1;
                    } else {
                        sb = null;
                    }
                    httpResponse = new HttpResponse(httpRequest, lowLevelHttpResponseExecute);
                    e = null;
                } catch (Throwable th3) {
                    InputStream content = lowLevelHttpResponseExecute.getContent();
                    if (content != null) {
                        content.close();
                    }
                    throw th3;
                }
                lowLevelHttpResponseExecute = lowLevelHttpRequestBuildRequest.execute();
            } catch (IOException e7) {
                e = e7;
                if (!httpRequest.retryOnExecuteIOException && ((httpIOExceptionHandler = httpRequest.ioExceptionHandler) == null || !httpIOExceptionHandler.handleIOException(httpRequest, z6))) {
                    throw e;
                }
                logger.log(Level.WARNING, "exception thrown while executing request", (Throwable) e);
                httpResponse = null;
            }
            sb2 = null;
            userAgent = httpRequest.headers.getUserAgent();
            if (!httpRequest.suppressUserAgentSuffix) {
                if (userAgent == null) {
                    httpRequest.headers.setUserAgent(USER_AGENT_SUFFIX);
                } else {
                    HttpHeaders httpHeaders2 = httpRequest.headers;
                    StringBuilder sb6 = new StringBuilder(userAgent.length() + i8 + USER_AGENT_SUFFIX.length());
                    sb6.append(userAgent);
                    sb6.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    sb6.append(USER_AGENT_SUFFIX);
                    httpHeaders2.setUserAgent(sb6.toString());
                }
            }
            HttpHeaders.serializeHeaders(httpRequest.headers, sb, sb2, logger, lowLevelHttpRequestBuildRequest);
            if (!httpRequest.suppressUserAgentSuffix) {
                httpRequest.headers.setUserAgent(userAgent);
            }
            httpContent = httpRequest.content;
            if (httpContent != null) {
                i7 = i8;
            } else {
                i7 = i8;
            }
            if (httpContent != null) {
                type = httpRequest.content.getType();
                loggingStreamingContent = httpContent;
                if (i11 != 0) {
                    loggingStreamingContent = new LoggingStreamingContent(httpContent, logger, Level.CONFIG, httpRequest.contentLoggingLimit);
                }
                httpEncoding = httpRequest.encoding;
                if (httpEncoding == null) {
                    jComputeLength = httpRequest.content.getLength();
                    name = null;
                    streamingContent2 = loggingStreamingContent;
                } else {
                    name = httpEncoding.getName();
                    httpEncodingStreamingContent = new HttpEncodingStreamingContent(loggingStreamingContent, httpRequest.encoding);
                    if (i7 != 0) {
                        jComputeLength = IOUtils.computeLength(httpEncodingStreamingContent);
                    } else {
                        jComputeLength = -1;
                    }
                    streamingContent2 = httpEncodingStreamingContent;
                }
                if (i11 != 0) {
                    if (type == null) {
                        if (type.length() != 0) {
                            str = "Content-Type: ".concat(type);
                        } else {
                            str = new String("Content-Type: ");
                        }
                        sb.append(str);
                        sb.append(StringUtils.LINE_SEPARATOR);
                        if (sb2 != null) {
                            String strValueOf2 = String.valueOf(str);
                            StringBuilder sb7 = new StringBuilder(strValueOf2.length() + 6);
                            sb7.append(" -H '");
                            sb7.append(strValueOf2);
                            sb7.append("'");
                            sb2.append(sb7.toString());
                        }
                    }
                    if (jComputeLength >= 0) {
                        StringBuilder sb8 = new StringBuilder(36);
                        sb8.append("Content-Length: ");
                        sb8.append(jComputeLength);
                        sb.append(sb8.toString());
                        sb.append(StringUtils.LINE_SEPARATOR);
                    }
                } else {
                    i10 = i10;
                }
                if (sb2 != null) {
                    sb2.append(" -d '@-'");
                }
                lowLevelHttpRequestBuildRequest.setContentType(type);
                lowLevelHttpRequestBuildRequest.setContentEncoding(name);
                lowLevelHttpRequestBuildRequest.setContentLength(jComputeLength);
                lowLevelHttpRequestBuildRequest.setStreamingContent(streamingContent2);
                streamingContent = streamingContent2;
            } else {
                i10 = i10;
                streamingContent = httpContent;
            }
            if (i11 != 0) {
                logger.config(sb.toString());
                if (sb2 != null) {
                    sb2.append(" -- '");
                    sb2.append(strBuild.replaceAll("'", "'\"'\"'"));
                    sb2.append("'");
                    if (streamingContent != null) {
                        sb2.append(" << $$$");
                    }
                    logger.config(sb2.toString());
                }
            }
            if (i7 != 0) {
                z6 = false;
            } else {
                z6 = false;
            }
            httpRequest = this;
            lowLevelHttpRequestBuildRequest.setTimeout(httpRequest.connectTimeout, httpRequest.readTimeout);
            if (httpResponse == null) {
                if (httpResponse == null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z7 = z6 & z8;
            } else if (httpResponse.isSuccessStatusCode()) {
                httpUnsuccessfulResponseHandler = httpRequest.unsuccessfulResponseHandler;
                if (httpUnsuccessfulResponseHandler != null) {
                    zHandleResponse = httpUnsuccessfulResponseHandler.handleResponse(httpRequest, httpResponse, z6);
                } else {
                    zHandleResponse = false;
                }
                if (!zHandleResponse) {
                    if (!httpRequest.handleRedirect(httpResponse.getStatusCode(), httpResponse.getHeaders())) {
                        zHandleResponse = true;
                    } else if (z6) {
                        nextBackOffMillis = httpRequest.backOffPolicy.getNextBackOffMillis();
                        if (nextBackOffMillis != -1) {
                            httpRequest.sleeper.sleep(nextBackOffMillis);
                            zHandleResponse = true;
                        }
                    }
                }
                z7 = z6 & zHandleResponse;
                if (z7) {
                    httpResponse.ignore();
                }
            } else {
                if (httpResponse == null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z7 = z6 & z8;
            }
            i10--;
            if (!z7) {
                if (httpResponse != null) {
                    throw e;
                }
                httpResponseInterceptor = httpRequest.responseInterceptor;
                if (httpResponseInterceptor != null) {
                    httpResponseInterceptor.interceptResponse(httpResponse);
                }
                if (httpRequest.throwExceptionOnExecuteError) {
                }
                return httpResponse;
            }
            httpResponse2 = httpResponse;
            i8 = 1;
        }
    }

    @Beta
    public Future<HttpResponse> executeAsync(Executor executor) {
        FutureTask futureTask = new FutureTask(new Callable<HttpResponse>() { // from class: com.google.api.client.http.HttpRequest.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public HttpResponse call() throws Exception {
                return HttpRequest.this.execute();
            }
        });
        executor.execute(futureTask);
        return futureTask;
    }

    @Beta
    @Deprecated
    public BackOffPolicy getBackOffPolicy() {
        return this.backOffPolicy;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public HttpContent getContent() {
        return this.content;
    }

    public int getContentLoggingLimit() {
        return this.contentLoggingLimit;
    }

    public HttpEncoding getEncoding() {
        return this.encoding;
    }

    public boolean getFollowRedirects() {
        return this.followRedirects;
    }

    public HttpHeaders getHeaders() {
        return this.headers;
    }

    @Beta
    public HttpIOExceptionHandler getIOExceptionHandler() {
        return this.ioExceptionHandler;
    }

    public HttpExecuteInterceptor getInterceptor() {
        return this.executeInterceptor;
    }

    public int getNumberOfRetries() {
        return this.numRetries;
    }

    public final ObjectParser getParser() {
        return this.objectParser;
    }

    public int getReadTimeout() {
        return this.readTimeout;
    }

    public String getRequestMethod() {
        return this.requestMethod;
    }

    public HttpHeaders getResponseHeaders() {
        return this.responseHeaders;
    }

    public HttpResponseInterceptor getResponseInterceptor() {
        return this.responseInterceptor;
    }

    @Beta
    @Deprecated
    public boolean getRetryOnExecuteIOException() {
        return this.retryOnExecuteIOException;
    }

    public Sleeper getSleeper() {
        return this.sleeper;
    }

    public boolean getSuppressUserAgentSuffix() {
        return this.suppressUserAgentSuffix;
    }

    public boolean getThrowExceptionOnExecuteError() {
        return this.throwExceptionOnExecuteError;
    }

    public HttpTransport getTransport() {
        return this.transport;
    }

    public HttpUnsuccessfulResponseHandler getUnsuccessfulResponseHandler() {
        return this.unsuccessfulResponseHandler;
    }

    public GenericUrl getUrl() {
        return this.url;
    }

    public boolean handleRedirect(int i7, HttpHeaders httpHeaders) {
        String location = httpHeaders.getLocation();
        if (!getFollowRedirects() || !HttpStatusCodes.isRedirect(i7) || location == null) {
            return false;
        }
        setUrl(new GenericUrl(this.url.toURL(location)));
        if (i7 == 303) {
            setRequestMethod("GET");
            setContent(null);
        }
        this.headers.setAuthorization((String) null);
        this.headers.setIfMatch(null);
        this.headers.setIfNoneMatch(null);
        this.headers.setIfModifiedSince(null);
        this.headers.setIfUnmodifiedSince(null);
        this.headers.setIfRange(null);
        return true;
    }

    public boolean isCurlLoggingEnabled() {
        return this.curlLoggingEnabled;
    }

    public boolean isLoggingEnabled() {
        return this.loggingEnabled;
    }

    @Beta
    @Deprecated
    public HttpRequest setBackOffPolicy(BackOffPolicy backOffPolicy) {
        this.backOffPolicy = backOffPolicy;
        return this;
    }

    public HttpRequest setConnectTimeout(int i7) {
        Preconditions.checkArgument(i7 >= 0);
        this.connectTimeout = i7;
        return this;
    }

    public HttpRequest setContent(HttpContent httpContent) {
        this.content = httpContent;
        return this;
    }

    public HttpRequest setContentLoggingLimit(int i7) {
        Preconditions.checkArgument(i7 >= 0, "The content logging limit must be non-negative.");
        this.contentLoggingLimit = i7;
        return this;
    }

    public HttpRequest setCurlLoggingEnabled(boolean z6) {
        this.curlLoggingEnabled = z6;
        return this;
    }

    public HttpRequest setEncoding(HttpEncoding httpEncoding) {
        this.encoding = httpEncoding;
        return this;
    }

    public HttpRequest setFollowRedirects(boolean z6) {
        this.followRedirects = z6;
        return this;
    }

    public HttpRequest setHeaders(HttpHeaders httpHeaders) {
        this.headers = (HttpHeaders) Preconditions.checkNotNull(httpHeaders);
        return this;
    }

    @Beta
    public HttpRequest setIOExceptionHandler(HttpIOExceptionHandler httpIOExceptionHandler) {
        this.ioExceptionHandler = httpIOExceptionHandler;
        return this;
    }

    public HttpRequest setInterceptor(HttpExecuteInterceptor httpExecuteInterceptor) {
        this.executeInterceptor = httpExecuteInterceptor;
        return this;
    }

    public HttpRequest setLoggingEnabled(boolean z6) {
        this.loggingEnabled = z6;
        return this;
    }

    public HttpRequest setNumberOfRetries(int i7) {
        Preconditions.checkArgument(i7 >= 0);
        this.numRetries = i7;
        return this;
    }

    public HttpRequest setParser(ObjectParser objectParser) {
        this.objectParser = objectParser;
        return this;
    }

    public HttpRequest setReadTimeout(int i7) {
        Preconditions.checkArgument(i7 >= 0);
        this.readTimeout = i7;
        return this;
    }

    public HttpRequest setRequestMethod(String str) {
        Preconditions.checkArgument(str == null || HttpMediaType.matchesToken(str));
        this.requestMethod = str;
        return this;
    }

    public HttpRequest setResponseHeaders(HttpHeaders httpHeaders) {
        this.responseHeaders = (HttpHeaders) Preconditions.checkNotNull(httpHeaders);
        return this;
    }

    public HttpRequest setResponseInterceptor(HttpResponseInterceptor httpResponseInterceptor) {
        this.responseInterceptor = httpResponseInterceptor;
        return this;
    }

    @Beta
    @Deprecated
    public HttpRequest setRetryOnExecuteIOException(boolean z6) {
        this.retryOnExecuteIOException = z6;
        return this;
    }

    public HttpRequest setSleeper(Sleeper sleeper) {
        this.sleeper = (Sleeper) Preconditions.checkNotNull(sleeper);
        return this;
    }

    public HttpRequest setSuppressUserAgentSuffix(boolean z6) {
        this.suppressUserAgentSuffix = z6;
        return this;
    }

    public HttpRequest setThrowExceptionOnExecuteError(boolean z6) {
        this.throwExceptionOnExecuteError = z6;
        return this;
    }

    public HttpRequest setUnsuccessfulResponseHandler(HttpUnsuccessfulResponseHandler httpUnsuccessfulResponseHandler) {
        this.unsuccessfulResponseHandler = httpUnsuccessfulResponseHandler;
        return this;
    }

    public HttpRequest setUrl(GenericUrl genericUrl) {
        this.url = (GenericUrl) Preconditions.checkNotNull(genericUrl);
        return this;
    }

    @Beta
    public Future<HttpResponse> executeAsync() {
        return executeAsync(Executors.newSingleThreadExecutor());
    }
}
