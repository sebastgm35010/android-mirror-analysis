package com.carbit.http.data.interceptor.logging;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.IOException;
import java.util.List;
import okhttp3.FormBody;
import okhttp3.Request;
import okio.f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Printer {
    private static final String BODY_TAG = "Body:";
    private static final String CENTER_LINE = "├ ";
    private static final String CORNER_BOTTOM = "└ ";
    private static final String CORNER_UP = "┌ ";
    private static final String DEFAULT_LINE = "│ ";
    private static final String DOUBLE_SEPARATOR;
    private static final String END_LINE = "└───────────────────────────────────────────────────────────────────────────────────────";
    private static final String HEADERS_TAG = "Headers:";
    private static final int JSON_INDENT = 3;
    private static final String LINE_SEPARATOR;
    private static final String METHOD_TAG = "Method: @";
    private static final String N = "\n";
    private static final String[] OMITTED_REQUEST;
    private static final String[] OMITTED_RESPONSE;
    private static final String RECEIVED_TAG = "Received in: ";
    private static final String REQUEST_UP_LINE = "┌────── Request ────────────────────────────────────────────────────────────────────────";
    private static final String RESPONSE_UP_LINE = "┌────── Response ───────────────────────────────────────────────────────────────────────";
    private static final String STATUS_CODE_TAG = "Status Code: ";
    private static final String T = "\t";
    private static final String URL_TAG = "URL: ";
    public static LoggingInterceptor.Builder builder;

    static {
        String property = System.getProperty("line.separator");
        LINE_SEPARATOR = property;
        DOUBLE_SEPARATOR = property + property;
        OMITTED_RESPONSE = new String[]{property, "Omitted response body"};
        OMITTED_REQUEST = new String[]{property, "Omitted request body"};
    }

    protected Printer() {
        throw new UnsupportedOperationException();
    }

    private static String bodyToString(Request request) {
        try {
            Request requestBuild = request.newBuilder().build();
            f fVar = new f();
            if (requestBuild.body() == null) {
                return "";
            }
            requestBuild.body().writeTo(fVar);
            return getJsonString(fVar.G());
        } catch (IOException e7) {
            return "{\"err\": \"" + e7.getMessage() + "\"}";
        }
    }

    private static String dotHeaders(String str) {
        String str2;
        String[] strArrSplit = str.split(LINE_SEPARATOR);
        StringBuilder sb = new StringBuilder();
        int i7 = 0;
        if (strArrSplit.length > 1) {
            while (i7 < strArrSplit.length) {
                if (i7 == 0) {
                    str2 = CORNER_UP;
                } else {
                    str2 = i7 == strArrSplit.length - 1 ? CORNER_BOTTOM : CENTER_LINE;
                }
                sb.append(str2);
                sb.append(strArrSplit[i7]);
                sb.append(N);
                i7++;
            }
        } else {
            int length = strArrSplit.length;
            while (i7 < length) {
                String str3 = strArrSplit[i7];
                sb.append("─ ");
                sb.append(str3);
                sb.append(N);
                i7++;
            }
        }
        return sb.toString();
    }

    static String getJsonString(String str) {
        try {
            if (str.startsWith("{")) {
                str = new JSONObject(str).toString(3);
            } else if (str.startsWith("[")) {
                str = new JSONArray(str).toString(3);
            }
        } catch (JSONException unused) {
        }
        return str;
    }

    private static String[] getRequest(Request request, Level level) {
        String string = request.headers().toString();
        boolean z6 = level == Level.HEADERS || level == Level.BASIC;
        StringBuilder sb = new StringBuilder();
        sb.append(METHOD_TAG);
        sb.append(request.method());
        sb.append(DOUBLE_SEPARATOR);
        String str = "";
        if (!isEmpty(string) && z6) {
            str = HEADERS_TAG + LINE_SEPARATOR + dotHeaders(string);
        }
        sb.append(str);
        return sb.toString().split(LINE_SEPARATOR);
    }

    private static String[] getResponse(String str, long j7, int i7, boolean z6, Level level, List<String> list) {
        String str2;
        boolean z7 = level == Level.HEADERS || level == Level.BASIC;
        String strSlashSegments = slashSegments(list);
        StringBuilder sb = new StringBuilder();
        String str3 = "";
        if (TextUtils.isEmpty(strSlashSegments)) {
            str2 = "";
        } else {
            str2 = strSlashSegments + " - ";
        }
        sb.append(str2);
        sb.append("is success : ");
        sb.append(z6);
        sb.append(" - ");
        sb.append(RECEIVED_TAG);
        sb.append(j7);
        sb.append("ms");
        String str4 = DOUBLE_SEPARATOR;
        sb.append(str4);
        sb.append(STATUS_CODE_TAG);
        sb.append(i7);
        sb.append(str4);
        if (!isEmpty(str) && z7) {
            str3 = HEADERS_TAG + LINE_SEPARATOR + dotHeaders(str);
        }
        sb.append(str3);
        return sb.toString().split(LINE_SEPARATOR);
    }

    private static boolean isEmpty(String str) {
        return TextUtils.isEmpty(str) || N.equals(str) || T.equals(str) || TextUtils.isEmpty(str.trim());
    }

    private static void logLines(int i7, String str, String[] strArr, Logger logger, boolean z6) {
        for (String str2 : strArr) {
            int length = str2.length();
            int i8 = z6 ? 110 : length;
            int i9 = 0;
            while (i9 <= length / i8) {
                int i10 = i9 * i8;
                i9++;
                int length2 = i9 * i8;
                if (length2 > str2.length()) {
                    length2 = str2.length();
                }
                if (logger == null) {
                    I.log(i7, str, DEFAULT_LINE + str2.substring(i10, length2));
                } else {
                    logger.log(i7, str, str2.substring(i10, length2));
                }
            }
        }
    }

    public static void printClearTextRequestBody(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(BODY_TAG);
        String str2 = LINE_SEPARATOR;
        sb.append(str2);
        sb.append(getJsonString(str));
        String string = sb.toString();
        String tag = builder.getTag(true);
        I.log(builder.getType(), tag, REQUEST_UP_LINE);
        logLines(builder.getType(), tag, string.split(str2), builder.getLogger(), true);
        I.log(builder.getType(), tag, END_LINE, Boolean.TRUE);
    }

    static void printFileRequest(LoggingInterceptor.Builder builder2, Request request) {
        String tag = builder2.getTag(true);
        if (builder2.getLogger() == null) {
            I.log(builder2.getType(), tag, REQUEST_UP_LINE);
        }
        logLines(builder2.getType(), tag, new String[]{URL_TAG + request.url()}, builder2.getLogger(), false);
        logLines(builder2.getType(), tag, getRequest(request, builder2.getLevel()), builder2.getLogger(), true);
        if (request.body() instanceof FormBody) {
            StringBuilder sb = new StringBuilder();
            FormBody formBody = (FormBody) request.body();
            if (formBody != null && formBody.size() != 0) {
                for (int i7 = 0; i7 < formBody.size(); i7++) {
                    sb.append(formBody.encodedName(i7) + ContainerUtils.KEY_VALUE_DELIMITER + formBody.encodedValue(i7) + ContainerUtils.FIELD_DELIMITER);
                }
                sb.delete(sb.length() - 1, sb.length());
                logLines(builder2.getType(), tag, new String[]{sb.toString()}, builder2.getLogger(), true);
            }
        }
        if (builder2.getLevel() == Level.BASIC || builder2.getLevel() == Level.BODY) {
            logLines(builder2.getType(), tag, OMITTED_REQUEST, builder2.getLogger(), true);
        }
        if (builder2.getLogger() == null) {
            I.log(builder2.getType(), tag, END_LINE, Boolean.TRUE);
        }
    }

    static void printFileResponse(LoggingInterceptor.Builder builder2, long j7, boolean z6, int i7, String str, List<String> list) {
        String tag = builder2.getTag(false);
        if (builder2.getLogger() == null) {
            I.log(builder2.getType(), tag, RESPONSE_UP_LINE);
        }
        logLines(builder2.getType(), tag, getResponse(str, j7, i7, z6, builder2.getLevel(), list), builder2.getLogger(), true);
        logLines(builder2.getType(), tag, OMITTED_RESPONSE, builder2.getLogger(), true);
        if (builder2.getLogger() == null) {
            I.log(builder2.getType(), tag, END_LINE, Boolean.TRUE);
        }
    }

    static void printJsonRequest(LoggingInterceptor.Builder builder2, Request request) {
        StringBuilder sb = new StringBuilder();
        String str = LINE_SEPARATOR;
        sb.append(str);
        sb.append(BODY_TAG);
        sb.append(str);
        sb.append(bodyToString(request));
        String string = sb.toString();
        String tag = builder2.getTag(true);
        if (builder2.getLogger() == null) {
            I.log(builder2.getType(), tag, REQUEST_UP_LINE);
        }
        logLines(builder2.getType(), tag, new String[]{URL_TAG + request.url()}, builder2.getLogger(), false);
        logLines(builder2.getType(), tag, getRequest(request, builder2.getLevel()), builder2.getLogger(), true);
        if (request.body() instanceof FormBody) {
            StringBuilder sb2 = new StringBuilder();
            FormBody formBody = (FormBody) request.body();
            if (formBody != null && formBody.size() != 0) {
                for (int i7 = 0; i7 < formBody.size(); i7++) {
                    sb2.append(formBody.encodedName(i7) + ContainerUtils.KEY_VALUE_DELIMITER + formBody.encodedValue(i7) + ContainerUtils.FIELD_DELIMITER);
                }
                sb2.delete(sb2.length() - 1, sb2.length());
                logLines(builder2.getType(), tag, new String[]{sb2.toString()}, builder2.getLogger(), true);
            }
        }
        if (builder2.getLevel() == Level.BASIC || builder2.getLevel() == Level.BODY) {
            logLines(builder2.getType(), tag, string.split(LINE_SEPARATOR), builder2.getLogger(), true);
        }
        if (builder2.getLogger() == null) {
            I.log(builder2.getType(), tag, END_LINE, Boolean.TRUE);
        }
    }

    static void printJsonResponse(LoggingInterceptor.Builder builder2, long j7, boolean z6, int i7, String str, String str2, List<String> list) {
        StringBuilder sb = new StringBuilder();
        String str3 = LINE_SEPARATOR;
        sb.append(str3);
        sb.append(BODY_TAG);
        sb.append(str3);
        sb.append(getJsonString(str2));
        String string = sb.toString();
        String tag = builder2.getTag(false);
        if (builder2.getLogger() == null) {
            I.log(builder2.getType(), tag, RESPONSE_UP_LINE);
        }
        logLines(builder2.getType(), tag, getResponse(str, j7, i7, z6, builder2.getLevel(), list), builder2.getLogger(), true);
        if (builder2.getLevel() == Level.BASIC || builder2.getLevel() == Level.BODY) {
            logLines(builder2.getType(), tag, string.split(str3), builder2.getLogger(), true);
        }
        if (builder2.getLogger() == null) {
            I.log(builder2.getType(), tag, END_LINE, Boolean.TRUE);
        }
    }

    private static String slashSegments(List<String> list) {
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            sb.append("/");
            sb.append(str);
        }
        return sb.toString();
    }
}
