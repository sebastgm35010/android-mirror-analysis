package m0;

import io.grpc.internal.GrpcUtil;
import java.net.URI;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Pattern f53468a = Pattern.compile("^(.*@)?([^:]+)(:\\d+)?$");

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final URI f53469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f53470b;

        public a(URI uri, String str) {
            this.f53469a = uri;
            this.f53470b = str;
        }
    }

    private static String a(String str) {
        if (str == null) {
            throw new RuntimeException("unable to parse the host from the authority");
        }
        Matcher matcher = f53468a.matcher(str);
        if (matcher.matches()) {
            return matcher.group(2);
        }
        throw new RuntimeException("unable to parse the host from the authority");
    }

    public static a b(URI uri) {
        String str;
        String str2;
        String str3;
        String scheme = uri.getScheme();
        if (scheme == null || !scheme.matches("^https?|wss?$")) {
            scheme = "https";
        }
        int port = uri.getPort();
        if (port == -1) {
            if ("http".equals(scheme) || "ws".equals(scheme)) {
                port = 80;
            } else if ("https".equals(scheme) || "wss".equals(scheme)) {
                port = GrpcUtil.DEFAULT_PORT_SSL;
            }
        }
        String rawPath = uri.getRawPath();
        if (rawPath == null || rawPath.length() == 0) {
            rawPath = "/";
        }
        String rawUserInfo = uri.getRawUserInfo();
        String rawQuery = uri.getRawQuery();
        String rawFragment = uri.getRawFragment();
        String host = uri.getHost();
        if (host == null) {
            host = a(uri.getRawAuthority());
        }
        StringBuilder sb = new StringBuilder();
        sb.append(scheme);
        sb.append("://");
        String str4 = "";
        if (rawUserInfo != null) {
            str = rawUserInfo + "@";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(host);
        if (port != -1) {
            str2 = ":" + port;
        } else {
            str2 = "";
        }
        sb.append(str2);
        sb.append(rawPath);
        if (rawQuery != null) {
            str3 = "?" + rawQuery;
        } else {
            str3 = "";
        }
        sb.append(str3);
        if (rawFragment != null) {
            str4 = "#" + rawFragment;
        }
        sb.append(str4);
        return new a(URI.create(sb.toString()), scheme + "://" + host + ":" + port);
    }
}
