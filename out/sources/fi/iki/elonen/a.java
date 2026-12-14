package fi.iki.elonen;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.C;
import com.google.api.client.http.HttpStatusCodes;
import com.google.api.client.http.UrlEncodedParser;
import com.huawei.hms.framework.common.ContainerUtils;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.mapbox.common.HttpHeaders;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;
import io.grpc.internal.GrpcUtil;
import j$.net.URLDecoder;
import j$.util.DesugarTimeZone;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.security.KeyStore;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import net.easyconn.carman.utils.Protocol;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static final String MIME_HTML = "text/html";
    public static final String MIME_PLAINTEXT = "text/plain";
    protected static Map<String, String> MIME_TYPES = null;
    private static final String QUERY_STRING_PARAMETER = "NanoHttpd.QUERY_STRING";
    public static final int SOCKET_READ_TIMEOUT = 5000;
    protected b asyncRunner;
    private final String hostname;
    private final int myPort;
    private volatile ServerSocket myServerSocket;
    private Thread myThread;
    private q serverSocketFactory;
    private t tempFileManagerFactory;
    private static final String CHARSET_REGEX = "[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;]*)['|\"]?";
    private static final Pattern CHARSET_PATTERN = Pattern.compile(CHARSET_REGEX, 2);
    private static final String BOUNDARY_REGEX = "[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;]*)['|\"]?";
    private static final Pattern BOUNDARY_PATTERN = Pattern.compile(BOUNDARY_REGEX, 2);
    private static final String CONTENT_DISPOSITION_REGEX = "([ |\t]*Content-Disposition[ |\t]*:)(.*)";
    private static final Pattern CONTENT_DISPOSITION_PATTERN = Pattern.compile(CONTENT_DISPOSITION_REGEX, 2);
    private static final String CONTENT_TYPE_REGEX = "([ |\t]*content-type[ |\t]*:)(.*)";
    private static final Pattern CONTENT_TYPE_PATTERN = Pattern.compile(CONTENT_TYPE_REGEX, 2);
    private static final String CONTENT_DISPOSITION_ATTRIBUTE_REGEX = "[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]";
    private static final Pattern CONTENT_DISPOSITION_ATTRIBUTE_PATTERN = Pattern.compile(CONTENT_DISPOSITION_ATTRIBUTE_REGEX);
    private static final Logger LOG = Logger.getLogger(a.class.getName());

    public interface b {
        void a(c cVar);

        void b(c cVar);

        void c();
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InputStream f47522b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final Socket f47523f0;

        public void a() {
            a.b(this.f47522b);
            a.b(this.f47523f0);
        }

        @Override // java.lang.Runnable
        public void run() {
            OutputStream outputStream = null;
            try {
                outputStream = this.f47523f0.getOutputStream();
                j jVar = a.this.new j(a.this.tempFileManagerFactory.create(), this.f47522b, outputStream, this.f47523f0.getInetAddress());
                while (!this.f47523f0.isClosed()) {
                    jVar.e();
                }
            } catch (Exception e7) {
                if ((!(e7 instanceof SocketException) || !"NanoHttpd Shutdown".equals(e7.getMessage())) && !(e7 instanceof SocketTimeoutException)) {
                    a.LOG.log(Level.FINE, "Communication with the client broken", (Throwable) e7);
                }
            } finally {
                a.b(outputStream);
                a.b(this.f47522b);
                a.b(this.f47523f0);
                a.this.asyncRunner.a(this);
            }
        }

        private c(InputStream inputStream, Socket socket) {
            this.f47522b = inputStream;
            this.f47523f0 = socket;
        }
    }

    public class d implements Iterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HashMap f47525b = new HashMap();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ArrayList f47526f0 = new ArrayList();

        public d(Map map) {
            String str = (String) map.get("cookie");
            if (str != null) {
                for (String str2 : str.split(";")) {
                    String[] strArrSplit = str2.trim().split(ContainerUtils.KEY_VALUE_DELIMITER);
                    if (strArrSplit.length == 2) {
                        this.f47525b.put(strArrSplit[0], strArrSplit[1]);
                    }
                }
            }
        }

        public void b(m mVar) {
            Iterator it = this.f47526f0.iterator();
            if (it.hasNext()) {
                com.google.android.libraries.navigation.internal.zi.q.a(it.next());
                throw null;
            }
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f47525b.keySet().iterator();
        }
    }

    public static class e implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f47528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f47529b = Collections.synchronizedList(new ArrayList());

        @Override // fi.iki.elonen.a.b
        public void a(c cVar) {
            this.f47529b.remove(cVar);
        }

        @Override // fi.iki.elonen.a.b
        public void b(c cVar) {
            this.f47528a++;
            Thread thread = new Thread(cVar);
            thread.setDaemon(true);
            thread.setName("NanoHttpd Request Processor (#" + this.f47528a + ")");
            this.f47529b.add(cVar);
            thread.start();
        }

        @Override // fi.iki.elonen.a.b
        public void c() {
            Iterator it = new ArrayList(this.f47529b).iterator();
            while (it.hasNext()) {
                ((c) it.next()).a();
            }
        }
    }

    public static class f implements q {
        @Override // fi.iki.elonen.a.q
        public ServerSocket create() {
            return new ServerSocket();
        }
    }

    public static class g implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f47530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final OutputStream f47531b;

        public g(File file) throws IOException {
            File fileCreateTempFile = File.createTempFile("NanoHTTPD-", "", file);
            this.f47530a = fileCreateTempFile;
            this.f47531b = new FileOutputStream(fileCreateTempFile);
        }

        @Override // fi.iki.elonen.a.r
        public void delete() throws Exception {
            a.b(this.f47531b);
            if (!this.f47530a.delete()) {
                throw new Exception("could not delete temporary file");
            }
        }

        @Override // fi.iki.elonen.a.r
        public String getName() {
            return this.f47530a.getAbsolutePath();
        }
    }

    public static class h implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f47532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f47533b;

        public h() {
            File file = new File(System.getProperty("java.io.tmpdir"));
            this.f47532a = file;
            if (!file.exists()) {
                file.mkdirs();
            }
            this.f47533b = new ArrayList();
        }

        @Override // fi.iki.elonen.a.s
        public r a(String str) {
            g gVar = new g(this.f47532a);
            this.f47533b.add(gVar);
            return gVar;
        }

        @Override // fi.iki.elonen.a.s
        public void clear() {
            Iterator it = this.f47533b.iterator();
            while (it.hasNext()) {
                try {
                    ((r) it.next()).delete();
                } catch (Exception e7) {
                    a.LOG.log(Level.WARNING, "could not delete file ", (Throwable) e7);
                }
            }
            this.f47533b.clear();
        }
    }

    private class i implements t {
        private i() {
        }

        @Override // fi.iki.elonen.a.t
        public s create() {
            return new h();
        }
    }

    protected class j implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f47535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final OutputStream f47536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final BufferedInputStream f47537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f47538d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f47539e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f47540f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private l f47541g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Map f47542h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Map f47543i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private d f47544j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f47545k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f47546l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f47547m;

        public j(s sVar, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
            this.f47535a = sVar;
            this.f47537c = new BufferedInputStream(inputStream, 8192);
            this.f47536b = outputStream;
            this.f47546l = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? Protocol.DEFAULT_HOST : inetAddress.getHostAddress().toString();
            this.f47543i = new HashMap();
        }

        private void b(BufferedReader bufferedReader, Map map, Map map2, Map map3) throws n {
            String strDecodePercent;
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(line);
                if (!stringTokenizer.hasMoreTokens()) {
                    throw new n(m.c.BAD_REQUEST, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
                }
                map.put("method", stringTokenizer.nextToken());
                if (!stringTokenizer.hasMoreTokens()) {
                    throw new n(m.c.BAD_REQUEST, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                }
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(63);
                if (iIndexOf >= 0) {
                    d(strNextToken.substring(iIndexOf + 1), map2);
                    strDecodePercent = a.decodePercent(strNextToken.substring(0, iIndexOf));
                } else {
                    strDecodePercent = a.decodePercent(strNextToken);
                }
                if (stringTokenizer.hasMoreTokens()) {
                    this.f47547m = stringTokenizer.nextToken();
                } else {
                    this.f47547m = HttpProxyConstants.HTTP_1_1;
                    a.LOG.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
                }
                String line2 = bufferedReader.readLine();
                while (line2 != null && line2.trim().length() > 0) {
                    int iIndexOf2 = line2.indexOf(58);
                    if (iIndexOf2 >= 0) {
                        map3.put(line2.substring(0, iIndexOf2).trim().toLowerCase(Locale.US), line2.substring(iIndexOf2 + 1).trim());
                    }
                    line2 = bufferedReader.readLine();
                }
                map.put(ModelSourceWrapper.URL, strDecodePercent);
            } catch (IOException e7) {
                throw new n(m.c.INTERNAL_ERROR, "SERVER INTERNAL ERROR: IOException: " + e7.getMessage(), e7);
            }
        }

        private void c(String str, String str2, ByteBuffer byteBuffer, Map map, Map map2) throws Throwable {
            int i7;
            try {
                int[] iArrI = i(byteBuffer, str.getBytes());
                int i8 = 2;
                if (iArrI.length < 2) {
                    throw new n(m.c.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but contains less than two boundary strings.");
                }
                int i9 = 1024;
                byte[] bArr = new byte[1024];
                int i10 = 0;
                int i11 = 0;
                while (i11 < iArrI.length - 1) {
                    byteBuffer.position(iArrI[i11]);
                    int iRemaining = byteBuffer.remaining() < i9 ? byteBuffer.remaining() : i9;
                    byteBuffer.get(bArr, i10, iRemaining);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, i10, iRemaining), Charset.forName(str2)), iRemaining);
                    if (!bufferedReader.readLine().contains(str)) {
                        throw new n(m.c.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but chunk does not start with boundary.");
                    }
                    String line = bufferedReader.readLine();
                    String strTrim = null;
                    int i12 = i8;
                    String strGroup = null;
                    String strGroup2 = null;
                    while (line != null && line.trim().length() > 0) {
                        Matcher matcher = a.CONTENT_DISPOSITION_PATTERN.matcher(line);
                        if (matcher.matches()) {
                            Matcher matcher2 = a.CONTENT_DISPOSITION_ATTRIBUTE_PATTERN.matcher(matcher.group(i8));
                            while (matcher2.find()) {
                                String str3 = strGroup;
                                String strGroup3 = matcher2.group(1);
                                if (strGroup3.equalsIgnoreCase("name")) {
                                    strGroup2 = matcher2.group(2);
                                } else if (strGroup3.equalsIgnoreCase(FileDownloadModel.FILENAME)) {
                                    strGroup = matcher2.group(2);
                                }
                                strGroup = str3;
                            }
                        }
                        Matcher matcher3 = a.CONTENT_TYPE_PATTERN.matcher(line);
                        if (matcher3.matches()) {
                            i7 = 2;
                            strTrim = matcher3.group(2).trim();
                        } else {
                            i7 = 2;
                        }
                        line = bufferedReader.readLine();
                        i12++;
                        i8 = i7;
                    }
                    int i13 = i8;
                    int iL = 0;
                    while (true) {
                        int i14 = i12 - 1;
                        if (i12 <= 0) {
                            break;
                        }
                        iL = l(bArr, iL);
                        i12 = i14;
                    }
                    if (iL >= iRemaining - 4) {
                        throw new n(m.c.INTERNAL_ERROR, "Multipart header size exceeds MAX_HEADER_SIZE.");
                    }
                    int i15 = iArrI[i11] + iL;
                    i11++;
                    int i16 = iArrI[i11] - 4;
                    byteBuffer.position(i15);
                    if (strTrim == null) {
                        byte[] bArr2 = new byte[i16 - i15];
                        byteBuffer.get(bArr2);
                        map.put(strGroup2, new String(bArr2, str2));
                    } else {
                        String strK = k(byteBuffer, i15, i16 - i15, strGroup);
                        if (map2.containsKey(strGroup2)) {
                            int i17 = i13;
                            while (true) {
                                if (!map2.containsKey(strGroup2 + i17)) {
                                    break;
                                } else {
                                    i17++;
                                }
                            }
                            map2.put(strGroup2 + i17, strK);
                        } else {
                            map2.put(strGroup2, strK);
                        }
                        map.put(strGroup2, strGroup);
                    }
                    i8 = i13;
                    i9 = 1024;
                    i10 = 0;
                }
            } catch (n e7) {
                throw e7;
            } catch (Exception e8) {
                throw new n(m.c.INTERNAL_ERROR, e8.toString());
            }
        }

        private void d(String str, Map map) {
            if (str == null) {
                this.f47545k = "";
                return;
            }
            this.f47545k = str;
            StringTokenizer stringTokenizer = new StringTokenizer(str, ContainerUtils.FIELD_DELIMITER);
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                if (iIndexOf >= 0) {
                    map.put(a.decodePercent(strNextToken.substring(0, iIndexOf)).trim(), a.decodePercent(strNextToken.substring(iIndexOf + 1)));
                } else {
                    map.put(a.decodePercent(strNextToken).trim(), "");
                }
            }
        }

        private int f(byte[] bArr, int i7) {
            int i8;
            int i9 = 0;
            while (true) {
                int i10 = i9 + 1;
                if (i10 >= i7) {
                    return 0;
                }
                byte b7 = bArr[i9];
                if (b7 == 13 && bArr[i10] == 10 && (i8 = i9 + 3) < i7 && bArr[i9 + 2] == 13 && bArr[i8] == 10) {
                    return i9 + 4;
                }
                if (b7 == 10 && bArr[i10] == 10) {
                    return i9 + 2;
                }
                i9 = i10;
            }
        }

        private String g(String str, Pattern pattern, String str2) {
            Matcher matcher = pattern.matcher(str);
            return matcher.find() ? matcher.group(2) : str2;
        }

        private int[] i(ByteBuffer byteBuffer, byte[] bArr) {
            int[] iArr = new int[0];
            if (byteBuffer.remaining() < bArr.length) {
                return iArr;
            }
            int length = bArr.length + 4096;
            byte[] bArr2 = new byte[length];
            int iRemaining = byteBuffer.remaining() < length ? byteBuffer.remaining() : length;
            byteBuffer.get(bArr2, 0, iRemaining);
            int length2 = iRemaining - bArr.length;
            int i7 = 0;
            do {
                for (int i8 = 0; i8 < length2; i8++) {
                    for (int i9 = 0; i9 < bArr.length && bArr2[i8 + i9] == bArr[i9]; i9++) {
                        if (i9 == bArr.length - 1) {
                            int[] iArr2 = new int[iArr.length + 1];
                            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                            iArr2[iArr.length] = i7 + i8;
                            iArr = iArr2;
                        }
                    }
                }
                i7 += length2;
                System.arraycopy(bArr2, length - bArr.length, bArr2, 0, bArr.length);
                length2 = length - bArr.length;
                if (byteBuffer.remaining() < length2) {
                    length2 = byteBuffer.remaining();
                }
                byteBuffer.get(bArr2, bArr.length, length2);
            } while (length2 > 0);
            return iArr;
        }

        private RandomAccessFile j() {
            try {
                return new RandomAccessFile(this.f47535a.a(null).getName(), "rw");
            } catch (Exception e7) {
                throw new Error(e7);
            }
        }

        private String k(ByteBuffer byteBuffer, int i7, int i8, String str) throws Throwable {
            if (i8 <= 0) {
                return "";
            }
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    r rVarA = this.f47535a.a(str);
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    FileOutputStream fileOutputStream2 = new FileOutputStream(rVarA.getName());
                    try {
                        FileChannel channel = fileOutputStream2.getChannel();
                        byteBufferDuplicate.position(i7).limit(i7 + i8);
                        channel.write(byteBufferDuplicate.slice());
                        String name = rVarA.getName();
                        a.b(fileOutputStream2);
                        return name;
                    } catch (Exception e7) {
                        e = e7;
                        fileOutputStream = fileOutputStream2;
                        throw new Error(e);
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        a.b(fileOutputStream);
                        throw th;
                    }
                } catch (Exception e8) {
                    e = e8;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private int l(byte[] bArr, int i7) {
            while (bArr[i7] != 10) {
                i7++;
            }
            return i7 + 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // fi.iki.elonen.a.k
        public void a(Map map) throws Throwable {
            DataOutput dataOutputJ;
            ByteArrayOutputStream byteArrayOutputStream;
            RandomAccessFile randomAccessFile;
            ByteBuffer map2;
            StringTokenizer stringTokenizer;
            Object obj = null;
            try {
                long jH = h();
                if (jH < 1024) {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    dataOutputJ = new DataOutputStream(byteArrayOutputStream);
                    randomAccessFile = 0;
                } else {
                    dataOutputJ = j();
                    byteArrayOutputStream = null;
                    randomAccessFile = dataOutputJ;
                }
                try {
                    byte[] bArr = new byte[512];
                    while (this.f47539e >= 0 && jH > 0) {
                        int i7 = this.f47537c.read(bArr, 0, (int) Math.min(jH, 512L));
                        this.f47539e = i7;
                        jH -= (long) i7;
                        if (i7 > 0) {
                            dataOutputJ.write(bArr, 0, i7);
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        map2 = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                    } else {
                        map2 = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                        randomAccessFile.seek(0L);
                    }
                    ByteBuffer byteBuffer = map2;
                    if (l.POST.equals(this.f47541g)) {
                        String strNextToken = "";
                        String str = (String) this.f47543i.get(HttpHeaders.CONTENT_TYPE);
                        if (str != null) {
                            stringTokenizer = new StringTokenizer(str, ",; ");
                            if (stringTokenizer.hasMoreTokens()) {
                                strNextToken = stringTokenizer.nextToken();
                            }
                        } else {
                            stringTokenizer = null;
                        }
                        if (!"multipart/form-data".equalsIgnoreCase(strNextToken)) {
                            byte[] bArr2 = new byte[byteBuffer.remaining()];
                            byteBuffer.get(bArr2);
                            String strTrim = new String(bArr2).trim();
                            if (UrlEncodedParser.CONTENT_TYPE.equalsIgnoreCase(strNextToken)) {
                                d(strTrim, this.f47542h);
                            } else if (strTrim.length() != 0) {
                                map.put("postData", strTrim);
                            }
                        } else {
                            if (!stringTokenizer.hasMoreTokens()) {
                                throw new n(m.c.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                            }
                            c(g(str, a.BOUNDARY_PATTERN, null), g(str, a.CHARSET_PATTERN, C.ASCII_NAME), byteBuffer, this.f47542h, map);
                        }
                    } else if (l.PUT.equals(this.f47541g)) {
                        map.put("content", k(byteBuffer, 0, byteBuffer.limit(), null));
                    }
                    a.b(randomAccessFile);
                } catch (Throwable th) {
                    th = th;
                    obj = randomAccessFile;
                    a.b(obj);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public void e() {
            m mVarServe = null;
            try {
                try {
                    try {
                        byte[] bArr = new byte[8192];
                        boolean z6 = false;
                        this.f47538d = 0;
                        this.f47539e = 0;
                        this.f47537c.mark(8192);
                        try {
                            int i7 = this.f47537c.read(bArr, 0, 8192);
                            if (i7 == -1) {
                                a.b(this.f47537c);
                                a.b(this.f47536b);
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                            while (i7 > 0) {
                                int i8 = this.f47539e + i7;
                                this.f47539e = i8;
                                int iF = f(bArr, i8);
                                this.f47538d = iF;
                                if (iF > 0) {
                                    break;
                                }
                                BufferedInputStream bufferedInputStream = this.f47537c;
                                int i9 = this.f47539e;
                                i7 = bufferedInputStream.read(bArr, i9, 8192 - i9);
                            }
                            if (this.f47538d < this.f47539e) {
                                this.f47537c.reset();
                                this.f47537c.skip(this.f47538d);
                            }
                            this.f47542h = new HashMap();
                            Map map = this.f47543i;
                            if (map == null) {
                                this.f47543i = new HashMap();
                            } else {
                                map.clear();
                            }
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.f47539e)));
                            HashMap map2 = new HashMap();
                            b(bufferedReader, map2, this.f47542h, this.f47543i);
                            String str = this.f47546l;
                            if (str != null) {
                                this.f47543i.put("remote-addr", str);
                                this.f47543i.put("http-client-ip", this.f47546l);
                            }
                            l lVarA = l.a((String) map2.get("method"));
                            this.f47541g = lVarA;
                            if (lVarA == null) {
                                throw new n(m.c.BAD_REQUEST, "BAD REQUEST: Syntax error.");
                            }
                            this.f47540f = (String) map2.get(ModelSourceWrapper.URL);
                            this.f47544j = a.this.new d(this.f47543i);
                            String str2 = (String) this.f47543i.get("connection");
                            boolean z7 = this.f47547m.equals(HttpProxyConstants.HTTP_1_1) && (str2 == null || !str2.matches("(?i).*close.*"));
                            mVarServe = a.this.serve(this);
                            if (mVarServe == null) {
                                throw new n(m.c.INTERNAL_ERROR, "SERVER INTERNAL ERROR: Serve() returned a null response.");
                            }
                            String str3 = (String) this.f47543i.get(GrpcUtil.CONTENT_ACCEPT_ENCODING);
                            this.f47544j.b(mVarServe);
                            mVarServe.q(this.f47541g);
                            if (a.this.useGzipWhenAccepted(mVarServe) && str3 != null && str3.contains("gzip")) {
                                z6 = true;
                            }
                            mVarServe.n(z6);
                            mVarServe.p(z7);
                            mVarServe.h(this.f47536b);
                            if (!z7 || "close".equalsIgnoreCase(mVarServe.c("connection"))) {
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                            a.b(mVarServe);
                            this.f47535a.clear();
                        } catch (Exception unused) {
                            a.b(this.f47537c);
                            a.b(this.f47536b);
                            throw new SocketException("NanoHttpd Shutdown");
                        }
                    } catch (Throwable th) {
                        a.b(null);
                        this.f47535a.clear();
                        throw th;
                    }
                } catch (n e7) {
                    a.newFixedLengthResponse(e7.f(), a.MIME_PLAINTEXT, e7.getMessage()).h(this.f47536b);
                    a.b(this.f47536b);
                } catch (SocketException e8) {
                    throw e8;
                }
            } catch (SocketTimeoutException e9) {
                throw e9;
            } catch (IOException e10) {
                a.newFixedLengthResponse(m.c.INTERNAL_ERROR, a.MIME_PLAINTEXT, "SERVER INTERNAL ERROR: IOException: " + e10.getMessage()).h(this.f47536b);
                a.b(this.f47536b);
            }
        }

        @Override // fi.iki.elonen.a.k
        public final l getMethod() {
            return this.f47541g;
        }

        @Override // fi.iki.elonen.a.k
        public final String getUri() {
            return this.f47540f;
        }

        public long h() {
            if (this.f47543i.containsKey(HttpHeaders.CONTENT_LENGTH)) {
                return Long.parseLong((String) this.f47543i.get(HttpHeaders.CONTENT_LENGTH));
            }
            int i7 = this.f47538d;
            int i8 = this.f47539e;
            if (i7 < i8) {
                return i8 - i7;
            }
            return 0L;
        }
    }

    public interface k {
        void a(Map map);

        l getMethod();

        String getUri();
    }

    public enum l {
        GET,
        PUT,
        POST,
        DELETE,
        HEAD,
        OPTIONS,
        TRACE,
        CONNECT,
        PATCH;

        static l a(String str) {
            for (l lVar : values()) {
                if (lVar.toString().equalsIgnoreCase(str)) {
                    return lVar;
                }
            }
            return null;
        }
    }

    public static class m implements Closeable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f47549b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private String f47550f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private InputStream f47551g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private long f47552h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private final Map f47553i0 = new HashMap();

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private l f47554j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private boolean f47555k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private boolean f47556l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private boolean f47557m0;

        public interface b {
            String getDescription();
        }

        public enum c implements b {
            SWITCH_PROTOCOL(101, "Switching Protocols"),
            OK(200, "OK"),
            CREATED(201, "Created"),
            ACCEPTED(202, "Accepted"),
            NO_CONTENT(HttpStatusCodes.STATUS_CODE_NO_CONTENT, "No Content"),
            PARTIAL_CONTENT(206, "Partial Content"),
            REDIRECT(301, "Moved Permanently"),
            NOT_MODIFIED(304, "Not Modified"),
            BAD_REQUEST(400, "Bad Request"),
            UNAUTHORIZED(401, "Unauthorized"),
            FORBIDDEN(403, "Forbidden"),
            NOT_FOUND(HttpStatusCodes.STATUS_CODE_NOT_FOUND, "Not Found"),
            METHOD_NOT_ALLOWED(405, "Method Not Allowed"),
            NOT_ACCEPTABLE(406, "Not Acceptable"),
            REQUEST_TIMEOUT(408, "Request Timeout"),
            CONFLICT(409, "Conflict"),
            RANGE_NOT_SATISFIABLE(TypedValues.CycleType.TYPE_PATH_ROTATE, "Requested Range Not Satisfiable"),
            INTERNAL_ERROR(500, "Internal Server Error"),
            NOT_IMPLEMENTED(501, "Not Implemented"),
            UNSUPPORTED_HTTP_VERSION(TypedValues.PositionType.TYPE_SIZE_PERCENT, "HTTP Version Not Supported");

            private final String description;
            private final int requestStatus;

            c(int i7, String str) {
                this.requestStatus = i7;
                this.description = str;
            }

            @Override // fi.iki.elonen.a.m.b
            public String getDescription() {
                return "" + this.requestStatus + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.description;
            }
        }

        protected m(b bVar, String str, InputStream inputStream, long j7) {
            this.f47549b = bVar;
            this.f47550f0 = str;
            if (inputStream == null) {
                this.f47551g0 = new ByteArrayInputStream(new byte[0]);
                this.f47552h0 = 0L;
            } else {
                this.f47551g0 = inputStream;
                this.f47552h0 = j7;
            }
            this.f47555k0 = this.f47552h0 < 0;
            this.f47557m0 = true;
        }

        private static boolean f(Map map, String str) {
            Iterator it = map.keySet().iterator();
            boolean zEqualsIgnoreCase = false;
            while (it.hasNext()) {
                zEqualsIgnoreCase |= ((String) it.next()).equalsIgnoreCase(str);
            }
            return zEqualsIgnoreCase;
        }

        private void i(OutputStream outputStream, long j7) throws IOException {
            byte[] bArr = new byte[(int) 16384];
            boolean z6 = j7 == -1;
            while (true) {
                if (j7 <= 0 && !z6) {
                    return;
                }
                int i7 = this.f47551g0.read(bArr, 0, (int) (z6 ? 16384L : Math.min(j7, 16384L)));
                if (i7 <= 0) {
                    return;
                }
                outputStream.write(bArr, 0, i7);
                if (!z6) {
                    j7 -= (long) i7;
                }
            }
        }

        private void j(OutputStream outputStream, long j7) throws IOException {
            if (!this.f47556l0) {
                i(outputStream, j7);
                return;
            }
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
            i(gZIPOutputStream, -1L);
            gZIPOutputStream.finish();
        }

        private void k(OutputStream outputStream, long j7) throws IOException {
            if (this.f47554j0 == l.HEAD || !this.f47555k0) {
                j(outputStream, j7);
                return;
            }
            C0211a c0211a = new C0211a(outputStream);
            j(c0211a, -1L);
            c0211a.d();
        }

        protected static long l(PrintWriter printWriter, Map map, long j7) {
            for (String str : map.keySet()) {
                if (str.equalsIgnoreCase(HttpHeaders.CONTENT_LENGTH)) {
                    try {
                        return Long.parseLong((String) map.get(str));
                    } catch (NumberFormatException unused) {
                        return j7;
                    }
                }
            }
            printWriter.print("Content-Length: " + j7 + HttpProxyConstants.CRLF);
            return j7;
        }

        public void a(String str, String str2) {
            this.f47553i0.put(str, str2);
        }

        public String c(String str) {
            for (String str2 : this.f47553i0.keySet()) {
                if (str2.equalsIgnoreCase(str)) {
                    return (String) this.f47553i0.get(str2);
                }
            }
            return null;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            InputStream inputStream = this.f47551g0;
            if (inputStream != null) {
                inputStream.close();
            }
        }

        public String d() {
            return this.f47550f0;
        }

        protected void h(OutputStream outputStream) {
            String str = this.f47550f0;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
            try {
                if (this.f47549b == null) {
                    throw new Error("sendResponse(): Status can't be null.");
                }
                PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8")), false);
                printWriter.print("HTTP/1.1 " + this.f47549b.getDescription() + " \r\n");
                if (str != null) {
                    printWriter.print("Content-Type: " + str + HttpProxyConstants.CRLF);
                }
                Map map = this.f47553i0;
                if (map == null || map.get(com.google.common.net.HttpHeaders.DATE) == null) {
                    printWriter.print("Date: " + simpleDateFormat.format(new Date()) + HttpProxyConstants.CRLF);
                }
                Map map2 = this.f47553i0;
                if (map2 != null) {
                    for (String str2 : map2.keySet()) {
                        printWriter.print(str2 + ": " + ((String) this.f47553i0.get(str2)) + HttpProxyConstants.CRLF);
                    }
                }
                if (!f(this.f47553i0, "connection")) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Connection: ");
                    sb.append(this.f47557m0 ? "keep-alive" : "close");
                    sb.append(HttpProxyConstants.CRLF);
                    printWriter.print(sb.toString());
                }
                if (f(this.f47553i0, HttpHeaders.CONTENT_LENGTH)) {
                    this.f47556l0 = false;
                }
                if (this.f47556l0) {
                    printWriter.print("Content-Encoding: gzip\r\n");
                    m(true);
                }
                long jL = this.f47551g0 != null ? this.f47552h0 : 0L;
                if (this.f47554j0 != l.HEAD && this.f47555k0) {
                    printWriter.print("Transfer-Encoding: chunked\r\n");
                } else if (!this.f47556l0) {
                    jL = l(printWriter, this.f47553i0, jL);
                }
                printWriter.print(HttpProxyConstants.CRLF);
                printWriter.flush();
                k(outputStream, jL);
                outputStream.flush();
                a.b(this.f47551g0);
            } catch (IOException e7) {
                a.LOG.log(Level.SEVERE, "Could not send response to the client", (Throwable) e7);
            }
        }

        public void m(boolean z6) {
            this.f47555k0 = z6;
        }

        public void n(boolean z6) {
            this.f47556l0 = z6;
        }

        public void p(boolean z6) {
            this.f47557m0 = z6;
        }

        public void q(l lVar) {
            this.f47554j0 = lVar;
        }

        /* JADX INFO: renamed from: fi.iki.elonen.a$m$a, reason: collision with other inner class name */
        private static class C0211a extends FilterOutputStream {
            public C0211a(OutputStream outputStream) {
                super(outputStream);
            }

            public void d() throws IOException {
                ((FilterOutputStream) this).out.write("0\r\n\r\n".getBytes());
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i7) throws IOException {
                write(new byte[]{(byte) i7}, 0, 1);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr) throws IOException {
                write(bArr, 0, bArr.length);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i7, int i8) throws IOException {
                if (i8 == 0) {
                    return;
                }
                ((FilterOutputStream) this).out.write(String.format("%x\r\n", Integer.valueOf(i8)).getBytes());
                ((FilterOutputStream) this).out.write(bArr, i7, i8);
                ((FilterOutputStream) this).out.write(HttpProxyConstants.CRLF.getBytes());
            }
        }
    }

    public static class o implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SSLServerSocketFactory f47559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String[] f47560b;

        public o(SSLServerSocketFactory sSLServerSocketFactory, String[] strArr) {
            this.f47559a = sSLServerSocketFactory;
            this.f47560b = strArr;
        }

        @Override // fi.iki.elonen.a.q
        public ServerSocket create() {
            SSLServerSocket sSLServerSocket = (SSLServerSocket) this.f47559a.createServerSocket();
            String[] strArr = this.f47560b;
            if (strArr != null) {
                sSLServerSocket.setEnabledProtocols(strArr);
            } else {
                sSLServerSocket.setEnabledProtocols(sSLServerSocket.getSupportedProtocols());
            }
            sSLServerSocket.setUseClientMode(false);
            sSLServerSocket.setWantClientAuth(false);
            sSLServerSocket.setNeedClientAuth(false);
            return sSLServerSocket;
        }
    }

    public class p implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f47561b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private IOException f47562f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private boolean f47563g0;

        @Override // java.lang.Runnable
        public void run() {
            try {
                a.this.myServerSocket.bind(a.this.hostname != null ? new InetSocketAddress(a.this.hostname, a.this.myPort) : new InetSocketAddress(a.this.myPort));
                this.f47563g0 = true;
                do {
                    try {
                        Socket socketAccept = a.this.myServerSocket.accept();
                        int i7 = this.f47561b;
                        if (i7 > 0) {
                            socketAccept.setSoTimeout(i7);
                        }
                        InputStream inputStream = socketAccept.getInputStream();
                        a aVar = a.this;
                        aVar.asyncRunner.b(aVar.createClientHandler(socketAccept, inputStream));
                    } catch (IOException e7) {
                        a.LOG.log(Level.FINE, "Communication with the client broken", (Throwable) e7);
                    }
                } while (!a.this.myServerSocket.isClosed());
            } catch (IOException e8) {
                this.f47562f0 = e8;
            }
        }

        private p(int i7) {
            this.f47563g0 = false;
            this.f47561b = i7;
        }
    }

    public interface q {
        ServerSocket create();
    }

    public interface r {
        void delete();

        String getName();
    }

    public interface s {
        r a(String str);

        void clear();
    }

    public interface t {
        s create();
    }

    public a(int i7) {
        this(null, i7);
    }

    private static void a(Map map, String str) {
        try {
            Enumeration<URL> resources = a.class.getClassLoader().getResources(str);
            while (resources.hasMoreElements()) {
                URL urlNextElement = resources.nextElement();
                Properties properties = new Properties();
                InputStream inputStreamOpenStream = null;
                try {
                    try {
                        inputStreamOpenStream = urlNextElement.openStream();
                        properties.load(urlNextElement.openStream());
                    } catch (IOException e7) {
                        LOG.log(Level.SEVERE, "could not load mimetypes from " + urlNextElement, (Throwable) e7);
                    }
                    b(inputStreamOpenStream);
                    map.putAll(properties);
                } catch (Throwable th) {
                    b(inputStreamOpenStream);
                    throw th;
                }
            }
        } catch (IOException unused) {
            LOG.log(Level.INFO, "no mime types available at " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Closeable) {
                    ((Closeable) obj).close();
                } else if (obj instanceof Socket) {
                    ((Socket) obj).close();
                } else {
                    if (!(obj instanceof ServerSocket)) {
                        throw new IllegalArgumentException("Unknown object to close");
                    }
                    ((ServerSocket) obj).close();
                }
            } catch (IOException e7) {
                LOG.log(Level.SEVERE, "Could not close", (Throwable) e7);
            }
        }
    }

    protected static Map<String, List<String>> decodeParameters(Map<String, String> map) {
        return decodeParameters(map.get(QUERY_STRING_PARAMETER));
    }

    protected static String decodePercent(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e7) {
            LOG.log(Level.WARNING, "Encoding not supported, ignored", (Throwable) e7);
            return null;
        }
    }

    public static String getMimeTypeForFile(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        String str2 = iLastIndexOf >= 0 ? mimeTypes().get(str.substring(iLastIndexOf + 1).toLowerCase()) : null;
        return str2 == null ? "application/octet-stream" : str2;
    }

    public static SSLServerSocketFactory makeSSLSocketFactory(KeyStore keyStore, KeyManager[] keyManagerArr) throws IOException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(keyManagerArr, trustManagerFactory.getTrustManagers(), null);
            return sSLContext.getServerSocketFactory();
        } catch (Exception e7) {
            throw new IOException(e7.getMessage());
        }
    }

    public static Map<String, String> mimeTypes() {
        if (MIME_TYPES == null) {
            HashMap map = new HashMap();
            MIME_TYPES = map;
            a(map, "META-INF/nanohttpd/default-mimetypes.properties");
            a(MIME_TYPES, "META-INF/nanohttpd/mimetypes.properties");
            if (MIME_TYPES.isEmpty()) {
                LOG.log(Level.WARNING, "no mime types found in the classpath! please provide mimetypes.properties");
            }
        }
        return MIME_TYPES;
    }

    public static m newChunkedResponse(m.b bVar, String str, InputStream inputStream) {
        return new m(bVar, str, inputStream, -1L);
    }

    public static m newFixedLengthResponse(m.b bVar, String str, InputStream inputStream, long j7) {
        return new m(bVar, str, inputStream, j7);
    }

    public synchronized void closeAllConnections() {
        stop();
    }

    protected c createClientHandler(Socket socket, InputStream inputStream) {
        return new c(inputStream, socket);
    }

    protected p createServerRunnable(int i7) {
        return new p(i7);
    }

    public String getHostname() {
        return this.hostname;
    }

    public final int getListeningPort() {
        if (this.myServerSocket == null) {
            return -1;
        }
        return this.myServerSocket.getLocalPort();
    }

    public q getServerSocketFactory() {
        return this.serverSocketFactory;
    }

    public t getTempFileManagerFactory() {
        return this.tempFileManagerFactory;
    }

    public final boolean isAlive() {
        return wasStarted() && !this.myServerSocket.isClosed() && this.myThread.isAlive();
    }

    public void makeSecure(SSLServerSocketFactory sSLServerSocketFactory, String[] strArr) {
        this.serverSocketFactory = new o(sSLServerSocketFactory, strArr);
    }

    public abstract m serve(k kVar);

    @Deprecated
    public m serve(String str, l lVar, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        return newFixedLengthResponse(m.c.NOT_FOUND, MIME_PLAINTEXT, "Not Found");
    }

    public void setAsyncRunner(b bVar) {
        this.asyncRunner = bVar;
    }

    public void setServerSocketFactory(q qVar) {
        this.serverSocketFactory = qVar;
    }

    public void setTempFileManagerFactory(t tVar) {
        this.tempFileManagerFactory = tVar;
    }

    public void start() throws IOException {
        start(5000);
    }

    public void stop() {
        try {
            b(this.myServerSocket);
            this.asyncRunner.c();
            Thread thread = this.myThread;
            if (thread != null) {
                thread.join();
            }
        } catch (Exception e7) {
            LOG.log(Level.SEVERE, "Could not stop all connections", (Throwable) e7);
        }
    }

    protected boolean useGzipWhenAccepted(m mVar) {
        return mVar.d() != null && mVar.d().toLowerCase().contains("text/");
    }

    public final boolean wasStarted() {
        return (this.myServerSocket == null || this.myThread == null) ? false : true;
    }

    public static final class n extends Exception {
        private static final long serialVersionUID = 6569838532917408380L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m.c f47558b;

        public n(m.c cVar, String str) {
            super(str);
            this.f47558b = cVar;
        }

        public m.c f() {
            return this.f47558b;
        }

        public n(m.c cVar, String str, Exception exc) {
            super(str, exc);
            this.f47558b = cVar;
        }
    }

    public a(String str, int i7) {
        this.serverSocketFactory = new f();
        this.hostname = str;
        this.myPort = i7;
        setTempFileManagerFactory(new i());
        setAsyncRunner(new e());
    }

    protected static Map<String, List<String>> decodeParameters(String str) {
        HashMap map = new HashMap();
        if (str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, ContainerUtils.FIELD_DELIMITER);
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                String strTrim = (iIndexOf >= 0 ? decodePercent(strNextToken.substring(0, iIndexOf)) : decodePercent(strNextToken)).trim();
                if (!map.containsKey(strTrim)) {
                    map.put(strTrim, new ArrayList());
                }
                String strDecodePercent = iIndexOf >= 0 ? decodePercent(strNextToken.substring(iIndexOf + 1)) : null;
                if (strDecodePercent != null) {
                    ((List) map.get(strTrim)).add(strDecodePercent);
                }
            }
        }
        return map;
    }

    public static m newFixedLengthResponse(m.b bVar, String str, String str2) {
        byte[] bytes;
        if (str2 == null) {
            return newFixedLengthResponse(bVar, str, new ByteArrayInputStream(new byte[0]), 0L);
        }
        try {
            bytes = str2.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e7) {
            LOG.log(Level.SEVERE, "encoding problem, responding nothing", (Throwable) e7);
            bytes = new byte[0];
        }
        return newFixedLengthResponse(bVar, str, new ByteArrayInputStream(bytes), bytes.length);
    }

    public void start(int i7) throws IOException {
        start(i7, true);
    }

    public void start(int i7, boolean z6) throws IOException {
        this.myServerSocket = getServerSocketFactory().create();
        this.myServerSocket.setReuseAddress(true);
        p pVarCreateServerRunnable = createServerRunnable(i7);
        Thread thread = new Thread(pVarCreateServerRunnable);
        this.myThread = thread;
        thread.setDaemon(z6);
        this.myThread.setName("NanoHttpd Main Listener");
        this.myThread.start();
        while (!pVarCreateServerRunnable.f47563g0 && pVarCreateServerRunnable.f47562f0 == null) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
        if (pVarCreateServerRunnable.f47562f0 != null) {
            throw pVarCreateServerRunnable.f47562f0;
        }
    }

    public static SSLServerSocketFactory makeSSLSocketFactory(KeyStore keyStore, KeyManagerFactory keyManagerFactory) throws IOException {
        try {
            return makeSSLSocketFactory(keyStore, keyManagerFactory.getKeyManagers());
        } catch (Exception e7) {
            throw new IOException(e7.getMessage());
        }
    }

    public static m newFixedLengthResponse(String str) {
        return newFixedLengthResponse(m.c.OK, MIME_HTML, str);
    }

    public static SSLServerSocketFactory makeSSLSocketFactory(String str, char[] cArr) throws IOException {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(a.class.getResourceAsStream(str), cArr);
            KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            keyManagerFactory.init(keyStore, cArr);
            return makeSSLSocketFactory(keyStore, keyManagerFactory);
        } catch (Exception e7) {
            throw new IOException(e7.getMessage());
        }
    }
}
