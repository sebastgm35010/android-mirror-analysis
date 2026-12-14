package com.squareup.okhttp.internal.framed;

import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.Internal;
import com.squareup.okhttp.internal.NamedRunnable;
import com.squareup.okhttp.internal.Util;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import okio.f;
import okio.g;
import okio.h;
import okio.i;
import okio.q;

/* JADX INFO: loaded from: classes7.dex */
public final class FramedConnection implements Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int OKHTTP_CLIENT_WINDOW_SIZE = 16777216;
    private static final ExecutorService executor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkHttp FramedConnection", true));
    long bytesLeftInWriteWindow;
    final boolean client;
    private final Set<Integer> currentPushRequests;
    final FrameWriter frameWriter;
    private final String hostName;
    private long idleStartTimeNs;
    private int lastGoodStreamId;
    private final Listener listener;
    private int nextPingId;
    private int nextStreamId;
    Settings okHttpSettings;
    final Settings peerSettings;
    private Map<Integer, Ping> pings;
    final Protocol protocol;
    private final ExecutorService pushExecutor;
    private final PushObserver pushObserver;
    final Reader readerRunnable;
    private boolean receivedInitialPeerSettings;
    private boolean shutdown;
    final Socket socket;
    private final Map<Integer, FramedStream> streams;
    long unacknowledgedBytesRead;
    final Variant variant;

    public static abstract class Listener {
        public static final Listener REFUSE_INCOMING_STREAMS = new Listener() { // from class: com.squareup.okhttp.internal.framed.FramedConnection.Listener.1
            @Override // com.squareup.okhttp.internal.framed.FramedConnection.Listener
            public void onStream(FramedStream framedStream) throws IOException {
                framedStream.close(ErrorCode.REFUSED_STREAM);
            }
        };

        public void onSettings(FramedConnection framedConnection) {
        }

        public abstract void onStream(FramedStream framedStream) throws IOException;
    }

    class Reader extends NamedRunnable implements FrameReader.Handler {
        final FrameReader frameReader;

        private void ackSettingsLater(final Settings settings) {
            FramedConnection.executor.execute(new NamedRunnable("OkHttp %s ACK Settings", new Object[]{FramedConnection.this.hostName}) { // from class: com.squareup.okhttp.internal.framed.FramedConnection.Reader.3
                @Override // com.squareup.okhttp.internal.NamedRunnable
                public void execute() {
                    try {
                        FramedConnection.this.frameWriter.ackSettings(settings);
                    } catch (IOException unused) {
                    }
                }
            });
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader.Handler
        public void ackSettings() {
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader.Handler
        public void alternateService(int i7, String str, i iVar, String str2, int i8, long j7) {
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader.Handler
        public void data(boolean z6, int i7, h hVar, int i8) throws IOException {
            if (FramedConnection.this.pushedStream(i7)) {
                FramedConnection.this.pushDataLater(i7, hVar, i8, z6);
                return;
            }
            FramedStream stream = FramedConnection.this.getStream(i7);
            if (stream == null) {
                FramedConnection.this.writeSynResetLater(i7, ErrorCode.INVALID_STREAM);
                hVar.skip(i8);
            } else {
                stream.receiveData(hVar, i8);
                if (z6) {
                    stream.receiveFin();
                }
            }
        }

        @Override // com.squareup.okhttp.internal.NamedRunnable
        protected void execute() throws Throwable {
            ErrorCode errorCode;
            ErrorCode errorCode2;
            ErrorCode errorCode3 = ErrorCode.INTERNAL_ERROR;
            try {
                try {
                    if (!FramedConnection.this.client) {
                        this.frameReader.readConnectionPreface();
                    }
                    while (this.frameReader.nextFrame(this)) {
                    }
                    errorCode2 = ErrorCode.NO_ERROR;
                    try {
                        try {
                            FramedConnection.this.close(errorCode2, ErrorCode.CANCEL);
                        } catch (IOException unused) {
                            ErrorCode errorCode4 = ErrorCode.PROTOCOL_ERROR;
                            FramedConnection.this.close(errorCode4, errorCode4);
                        }
                    } catch (Throwable th) {
                        errorCode = errorCode2;
                        th = th;
                        try {
                            FramedConnection.this.close(errorCode, errorCode3);
                        } catch (IOException unused2) {
                        }
                        Util.closeQuietly(this.frameReader);
                        throw th;
                    }
                } catch (IOException unused3) {
                }
            } catch (IOException unused4) {
                errorCode2 = errorCode3;
            } catch (Throwable th2) {
                th = th2;
                errorCode = errorCode3;
                FramedConnection.this.close(errorCode, errorCode3);
                Util.closeQuietly(this.frameReader);
                throw th;
            }
            Util.closeQuietly(this.frameReader);
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader.Handler
        public void goAway(int i7, ErrorCode errorCode, i iVar) {
            FramedStream[] framedStreamArr;
            iVar.Q();
            synchronized (FramedConnection.this) {
                framedStreamArr = (FramedStream[]) FramedConnection.this.streams.values().toArray(new FramedStream[FramedConnection.this.streams.size()]);
                FramedConnection.this.shutdown = true;
            }
            for (FramedStream framedStream : framedStreamArr) {
                if (framedStream.getId() > i7 && framedStream.isLocallyInitiated()) {
                    framedStream.receiveRstStream(ErrorCode.REFUSED_STREAM);
                    FramedConnection.this.removeStream(framedStream.getId());
                }
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader.Handler
        public void headers(boolean z6, boolean z7, int i7, int i8, List<Header> list, HeadersMode headersMode) {
            if (FramedConnection.this.pushedStream(i7)) {
                FramedConnection.this.pushHeadersLater(i7, list, z7);
                return;
            }
            synchronized (FramedConnection.this) {
                try {
                    if (FramedConnection.this.shutdown) {
                        return;
                    }
                    FramedStream stream = FramedConnection.this.getStream(i7);
                    if (stream != null) {
                        if (headersMode.failIfStreamPresent()) {
                            stream.closeLater(ErrorCode.PROTOCOL_ERROR);
                            FramedConnection.this.removeStream(i7);
                            return;
                        } else {
                            stream.receiveHeaders(list, headersMode);
                            if (z7) {
                                stream.receiveFin();
                                return;
                            }
                            return;
                        }
                    }
                    if (headersMode.failIfStreamAbsent()) {
                        FramedConnection.this.writeSynResetLater(i7, ErrorCode.INVALID_STREAM);
                        return;
                    }
                    if (i7 <= FramedConnection.this.lastGoodStreamId) {
                        return;
                    }
                    if (i7 % 2 == FramedConnection.this.nextStreamId % 2) {
                        return;
                    }
                    final FramedStream framedStream = new FramedStream(i7, FramedConnection.this, z6, z7, list);
                    FramedConnection.this.lastGoodStreamId = i7;
                    FramedConnection.this.streams.put(Integer.valueOf(i7), framedStream);
                    FramedConnection.executor.execute(new NamedRunnable("OkHttp %s stream %d", new Object[]{FramedConnection.this.hostName, Integer.valueOf(i7)}) { // from class: com.squareup.okhttp.internal.framed.FramedConnection.Reader.1
                        @Override // com.squareup.okhttp.internal.NamedRunnable
                        public void execute() {
                            try {
                                FramedConnection.this.listener.onStream(framedStream);
                            } catch (IOException e7) {
                                Internal.logger.log(Level.INFO, "FramedConnection.Listener failure for " + FramedConnection.this.hostName, (Throwable) e7);
                                try {
                                    framedStream.close(ErrorCode.PROTOCOL_ERROR);
                                } catch (IOException unused) {
                                }
                            }
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader.Handler
        public void ping(boolean z6, int i7, int i8) {
            if (!z6) {
                FramedConnection.this.writePingLater(true, i7, i8, null);
                return;
            }
            Ping pingRemovePing = FramedConnection.this.removePing(i7);
            if (pingRemovePing != null) {
                pingRemovePing.receive();
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader.Handler
        public void priority(int i7, int i8, int i9, boolean z6) {
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader.Handler
        public void pushPromise(int i7, int i8, List<Header> list) {
            FramedConnection.this.pushRequestLater(i8, list);
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader.Handler
        public void rstStream(int i7, ErrorCode errorCode) {
            if (FramedConnection.this.pushedStream(i7)) {
                FramedConnection.this.pushResetLater(i7, errorCode);
                return;
            }
            FramedStream framedStreamRemoveStream = FramedConnection.this.removeStream(i7);
            if (framedStreamRemoveStream != null) {
                framedStreamRemoveStream.receiveRstStream(errorCode);
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader.Handler
        public void settings(boolean z6, Settings settings) {
            FramedStream[] framedStreamArr;
            long j7;
            int i7;
            synchronized (FramedConnection.this) {
                try {
                    int initialWindowSize = FramedConnection.this.peerSettings.getInitialWindowSize(65536);
                    if (z6) {
                        FramedConnection.this.peerSettings.clear();
                    }
                    FramedConnection.this.peerSettings.merge(settings);
                    if (FramedConnection.this.getProtocol() == Protocol.HTTP_2) {
                        ackSettingsLater(settings);
                    }
                    int initialWindowSize2 = FramedConnection.this.peerSettings.getInitialWindowSize(65536);
                    framedStreamArr = null;
                    if (initialWindowSize2 == -1 || initialWindowSize2 == initialWindowSize) {
                        j7 = 0;
                    } else {
                        j7 = initialWindowSize2 - initialWindowSize;
                        if (!FramedConnection.this.receivedInitialPeerSettings) {
                            FramedConnection.this.addBytesToWriteWindow(j7);
                            FramedConnection.this.receivedInitialPeerSettings = true;
                        }
                        if (!FramedConnection.this.streams.isEmpty()) {
                            framedStreamArr = (FramedStream[]) FramedConnection.this.streams.values().toArray(new FramedStream[FramedConnection.this.streams.size()]);
                        }
                    }
                    FramedConnection.executor.execute(new NamedRunnable("OkHttp %s settings", FramedConnection.this.hostName) { // from class: com.squareup.okhttp.internal.framed.FramedConnection.Reader.2
                        @Override // com.squareup.okhttp.internal.NamedRunnable
                        public void execute() {
                            FramedConnection.this.listener.onSettings(FramedConnection.this);
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (framedStreamArr == null || j7 == 0) {
                return;
            }
            for (FramedStream framedStream : framedStreamArr) {
                synchronized (framedStream) {
                    framedStream.addBytesToWriteWindow(j7);
                }
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader.Handler
        public void windowUpdate(int i7, long j7) {
            if (i7 == 0) {
                synchronized (FramedConnection.this) {
                    FramedConnection framedConnection = FramedConnection.this;
                    framedConnection.bytesLeftInWriteWindow += j7;
                    framedConnection.notifyAll();
                }
                return;
            }
            FramedStream stream = FramedConnection.this.getStream(i7);
            if (stream != null) {
                synchronized (stream) {
                    stream.addBytesToWriteWindow(j7);
                }
            }
        }

        private Reader(FrameReader frameReader) {
            super("OkHttp %s", FramedConnection.this.hostName);
            this.frameReader = frameReader;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushDataLater(final int i7, h hVar, final int i8, final boolean z6) throws IOException {
        final f fVar = new f();
        long j7 = i8;
        hVar.Z(j7);
        hVar.read(fVar, j7);
        if (fVar.g0() == j7) {
            this.pushExecutor.execute(new NamedRunnable("OkHttp %s Push Data[%s]", new Object[]{this.hostName, Integer.valueOf(i7)}) { // from class: com.squareup.okhttp.internal.framed.FramedConnection.6
                @Override // com.squareup.okhttp.internal.NamedRunnable
                public void execute() {
                    try {
                        boolean zOnData = FramedConnection.this.pushObserver.onData(i7, fVar, i8, z6);
                        if (zOnData) {
                            FramedConnection.this.frameWriter.rstStream(i7, ErrorCode.CANCEL);
                        }
                        if (zOnData || z6) {
                            synchronized (FramedConnection.this) {
                                try {
                                    FramedConnection.this.currentPushRequests.remove(Integer.valueOf(i7));
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    } catch (IOException unused) {
                    }
                }
            });
        } else {
            throw new IOException(fVar.g0() + " != " + i8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushHeadersLater(final int i7, final List<Header> list, final boolean z6) {
        this.pushExecutor.execute(new NamedRunnable("OkHttp %s Push Headers[%s]", new Object[]{this.hostName, Integer.valueOf(i7)}) { // from class: com.squareup.okhttp.internal.framed.FramedConnection.5
            @Override // com.squareup.okhttp.internal.NamedRunnable
            public void execute() {
                boolean zOnHeaders = FramedConnection.this.pushObserver.onHeaders(i7, list, z6);
                if (zOnHeaders) {
                    try {
                        FramedConnection.this.frameWriter.rstStream(i7, ErrorCode.CANCEL);
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (zOnHeaders || z6) {
                    synchronized (FramedConnection.this) {
                        FramedConnection.this.currentPushRequests.remove(Integer.valueOf(i7));
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushRequestLater(final int i7, final List<Header> list) {
        synchronized (this) {
            try {
                if (this.currentPushRequests.contains(Integer.valueOf(i7))) {
                    writeSynResetLater(i7, ErrorCode.PROTOCOL_ERROR);
                } else {
                    this.currentPushRequests.add(Integer.valueOf(i7));
                    this.pushExecutor.execute(new NamedRunnable("OkHttp %s Push Request[%s]", new Object[]{this.hostName, Integer.valueOf(i7)}) { // from class: com.squareup.okhttp.internal.framed.FramedConnection.4
                        @Override // com.squareup.okhttp.internal.NamedRunnable
                        public void execute() {
                            if (FramedConnection.this.pushObserver.onRequest(i7, list)) {
                                try {
                                    FramedConnection.this.frameWriter.rstStream(i7, ErrorCode.CANCEL);
                                    synchronized (FramedConnection.this) {
                                        FramedConnection.this.currentPushRequests.remove(Integer.valueOf(i7));
                                    }
                                } catch (IOException unused) {
                                }
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushResetLater(final int i7, final ErrorCode errorCode) {
        this.pushExecutor.execute(new NamedRunnable("OkHttp %s Push Reset[%s]", new Object[]{this.hostName, Integer.valueOf(i7)}) { // from class: com.squareup.okhttp.internal.framed.FramedConnection.7
            @Override // com.squareup.okhttp.internal.NamedRunnable
            public void execute() {
                FramedConnection.this.pushObserver.onReset(i7, errorCode);
                synchronized (FramedConnection.this) {
                    FramedConnection.this.currentPushRequests.remove(Integer.valueOf(i7));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean pushedStream(int i7) {
        return this.protocol == Protocol.HTTP_2 && i7 != 0 && (i7 & 1) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized Ping removePing(int i7) {
        Map<Integer, Ping> map;
        map = this.pings;
        return map != null ? map.remove(Integer.valueOf(i7)) : null;
    }

    private synchronized void setIdle(boolean z6) {
        long jNanoTime;
        if (z6) {
            try {
                jNanoTime = System.nanoTime();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            jNanoTime = Long.MAX_VALUE;
        }
        this.idleStartTimeNs = jNanoTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writePing(boolean z6, int i7, int i8, Ping ping) throws IOException {
        synchronized (this.frameWriter) {
            if (ping != null) {
                try {
                    ping.send();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.frameWriter.ping(z6, i7, i8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writePingLater(final boolean z6, final int i7, final int i8, final Ping ping) {
        executor.execute(new NamedRunnable("OkHttp %s ping %08x%08x", new Object[]{this.hostName, Integer.valueOf(i7), Integer.valueOf(i8)}) { // from class: com.squareup.okhttp.internal.framed.FramedConnection.3
            @Override // com.squareup.okhttp.internal.NamedRunnable
            public void execute() {
                try {
                    FramedConnection.this.writePing(z6, i7, i8, ping);
                } catch (IOException unused) {
                }
            }
        });
    }

    void addBytesToWriteWindow(long j7) {
        this.bytesLeftInWriteWindow += j7;
        if (j7 > 0) {
            notifyAll();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        close(ErrorCode.NO_ERROR, ErrorCode.CANCEL);
    }

    public void flush() throws IOException {
        this.frameWriter.flush();
    }

    public synchronized long getIdleStartTimeNs() {
        return this.idleStartTimeNs;
    }

    public Protocol getProtocol() {
        return this.protocol;
    }

    synchronized FramedStream getStream(int i7) {
        return this.streams.get(Integer.valueOf(i7));
    }

    public synchronized boolean isIdle() {
        return this.idleStartTimeNs != Long.MAX_VALUE;
    }

    public synchronized int maxConcurrentStreams() {
        return this.peerSettings.getMaxConcurrentStreams(Integer.MAX_VALUE);
    }

    public FramedStream newStream(List<Header> list, boolean z6, boolean z7) throws IOException {
        return newStream(0, list, z6, z7);
    }

    public synchronized int openStreamCount() {
        return this.streams.size();
    }

    public Ping ping() throws IOException {
        int i7;
        Ping ping = new Ping();
        synchronized (this) {
            try {
                if (this.shutdown) {
                    throw new IOException("shutdown");
                }
                i7 = this.nextPingId;
                this.nextPingId = i7 + 2;
                if (this.pings == null) {
                    this.pings = new HashMap();
                }
                this.pings.put(Integer.valueOf(i7), ping);
            } catch (Throwable th) {
                throw th;
            }
        }
        writePing(false, i7, 1330343787, ping);
        return ping;
    }

    public FramedStream pushStream(int i7, List<Header> list, boolean z6) throws IOException {
        if (this.client) {
            throw new IllegalStateException("Client cannot push requests.");
        }
        if (this.protocol == Protocol.HTTP_2) {
            return newStream(i7, list, z6, false);
        }
        throw new IllegalStateException("protocol != HTTP_2");
    }

    synchronized FramedStream removeStream(int i7) {
        FramedStream framedStreamRemove;
        try {
            framedStreamRemove = this.streams.remove(Integer.valueOf(i7));
            if (framedStreamRemove != null && this.streams.isEmpty()) {
                setIdle(true);
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
        return framedStreamRemove;
    }

    public void sendConnectionPreface() throws IOException {
        this.frameWriter.connectionPreface();
        this.frameWriter.settings(this.okHttpSettings);
        int initialWindowSize = this.okHttpSettings.getInitialWindowSize(65536);
        if (initialWindowSize != 65536) {
            this.frameWriter.windowUpdate(0, initialWindowSize - 65536);
        }
    }

    public void setSettings(Settings settings) throws IOException {
        synchronized (this.frameWriter) {
            synchronized (this) {
                if (this.shutdown) {
                    throw new IOException("shutdown");
                }
                this.okHttpSettings.merge(settings);
                this.frameWriter.settings(settings);
            }
        }
    }

    public void shutdown(ErrorCode errorCode) throws IOException {
        synchronized (this.frameWriter) {
            synchronized (this) {
                if (this.shutdown) {
                    return;
                }
                this.shutdown = true;
                this.frameWriter.goAway(this.lastGoodStreamId, errorCode, Util.EMPTY_BYTE_ARRAY);
            }
        }
    }

    public void writeData(int i7, boolean z6, f fVar, long j7) throws IOException {
        long j8;
        int iMin;
        long j9;
        if (j7 == 0) {
            this.frameWriter.data(z6, i7, fVar, 0);
            return;
        }
        while (j7 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j8 = this.bytesLeftInWriteWindow;
                            if (j8 <= 0) {
                                if (!this.streams.containsKey(Integer.valueOf(i7))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j7, j8), this.frameWriter.maxDataLength());
                j9 = iMin;
                this.bytesLeftInWriteWindow -= j9;
            }
            j7 -= j9;
            this.frameWriter.data(z6 && j7 == 0, i7, fVar, iMin);
        }
    }

    void writeSynReply(int i7, boolean z6, List<Header> list) throws IOException {
        this.frameWriter.synReply(z6, i7, list);
    }

    void writeSynReset(int i7, ErrorCode errorCode) throws IOException {
        this.frameWriter.rstStream(i7, errorCode);
    }

    void writeSynResetLater(final int i7, final ErrorCode errorCode) {
        executor.submit(new NamedRunnable("OkHttp %s stream %d", new Object[]{this.hostName, Integer.valueOf(i7)}) { // from class: com.squareup.okhttp.internal.framed.FramedConnection.1
            @Override // com.squareup.okhttp.internal.NamedRunnable
            public void execute() {
                try {
                    FramedConnection.this.writeSynReset(i7, errorCode);
                } catch (IOException unused) {
                }
            }
        });
    }

    void writeWindowUpdateLater(final int i7, final long j7) {
        executor.execute(new NamedRunnable("OkHttp Window Update %s stream %d", new Object[]{this.hostName, Integer.valueOf(i7)}) { // from class: com.squareup.okhttp.internal.framed.FramedConnection.2
            @Override // com.squareup.okhttp.internal.NamedRunnable
            public void execute() {
                try {
                    FramedConnection.this.frameWriter.windowUpdate(i7, j7);
                } catch (IOException unused) {
                }
            }
        });
    }

    private FramedConnection(Builder builder) throws IOException {
        this.streams = new HashMap();
        this.idleStartTimeNs = System.nanoTime();
        this.unacknowledgedBytesRead = 0L;
        this.okHttpSettings = new Settings();
        Settings settings = new Settings();
        this.peerSettings = settings;
        this.receivedInitialPeerSettings = false;
        this.currentPushRequests = new LinkedHashSet();
        Protocol protocol = builder.protocol;
        this.protocol = protocol;
        this.pushObserver = builder.pushObserver;
        boolean z6 = builder.client;
        this.client = z6;
        this.listener = builder.listener;
        this.nextStreamId = builder.client ? 1 : 2;
        if (builder.client && protocol == Protocol.HTTP_2) {
            this.nextStreamId += 2;
        }
        this.nextPingId = builder.client ? 1 : 2;
        if (builder.client) {
            this.okHttpSettings.set(7, 0, 16777216);
        }
        String str = builder.hostName;
        this.hostName = str;
        if (protocol == Protocol.HTTP_2) {
            this.variant = new Http2();
            this.pushExecutor = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.threadFactory(String.format("OkHttp %s Push Observer", str), true));
            settings.set(7, 0, 65535);
            settings.set(5, 0, 16384);
        } else {
            if (protocol != Protocol.SPDY_3) {
                throw new AssertionError(protocol);
            }
            this.variant = new Spdy3();
            this.pushExecutor = null;
        }
        this.bytesLeftInWriteWindow = settings.getInitialWindowSize(65536);
        this.socket = builder.socket;
        this.frameWriter = this.variant.newWriter(builder.sink, z6);
        Reader reader = new Reader(this.variant.newReader(builder.source, z6));
        this.readerRunnable = reader;
        new Thread(reader).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close(ErrorCode errorCode, ErrorCode errorCode2) throws IOException {
        int i7;
        FramedStream[] framedStreamArr;
        Ping[] pingArr = null;
        try {
            shutdown(errorCode);
            e = null;
        } catch (IOException e7) {
            e = e7;
        }
        synchronized (this) {
            try {
                if (this.streams.isEmpty()) {
                    framedStreamArr = null;
                } else {
                    framedStreamArr = (FramedStream[]) this.streams.values().toArray(new FramedStream[this.streams.size()]);
                    this.streams.clear();
                    setIdle(false);
                }
                Map<Integer, Ping> map = this.pings;
                if (map != null) {
                    Ping[] pingArr2 = (Ping[]) map.values().toArray(new Ping[this.pings.size()]);
                    this.pings = null;
                    pingArr = pingArr2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (framedStreamArr != null) {
            for (FramedStream framedStream : framedStreamArr) {
                try {
                    framedStream.close(errorCode2);
                } catch (IOException e8) {
                    if (e != null) {
                        e = e8;
                    }
                }
            }
        }
        if (pingArr != null) {
            for (Ping ping : pingArr) {
                ping.cancel();
            }
        }
        try {
            this.frameWriter.close();
        } catch (IOException e9) {
            if (e == null) {
                e = e9;
            }
        }
        try {
            this.socket.close();
        } catch (IOException e10) {
            e = e10;
        }
        if (e != null) {
            throw e;
        }
    }

    private FramedStream newStream(int i7, List<Header> list, boolean z6, boolean z7) throws IOException {
        int i8;
        FramedStream framedStream;
        boolean z8 = !z6;
        boolean z9 = !z7;
        synchronized (this.frameWriter) {
            try {
                synchronized (this) {
                    try {
                        if (this.shutdown) {
                            throw new IOException("shutdown");
                        }
                        i8 = this.nextStreamId;
                        this.nextStreamId = i8 + 2;
                        framedStream = new FramedStream(i8, this, z8, z9, list);
                        if (framedStream.isOpen()) {
                            this.streams.put(Integer.valueOf(i8), framedStream);
                            setIdle(false);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i7 == 0) {
                    this.frameWriter.synStream(z8, z9, i8, i7, list);
                } else {
                    if (this.client) {
                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                    }
                    this.frameWriter.pushPromise(i7, i8, list);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z6) {
            this.frameWriter.flush();
        }
        return framedStream;
    }

    public static class Builder {
        private boolean client;
        private String hostName;
        private Listener listener = Listener.REFUSE_INCOMING_STREAMS;
        private Protocol protocol = Protocol.SPDY_3;
        private PushObserver pushObserver = PushObserver.CANCEL;
        private g sink;
        private Socket socket;
        private h source;

        public Builder(boolean z6) throws IOException {
            this.client = z6;
        }

        public FramedConnection build() throws IOException {
            return new FramedConnection(this);
        }

        public Builder listener(Listener listener) {
            this.listener = listener;
            return this;
        }

        public Builder protocol(Protocol protocol) {
            this.protocol = protocol;
            return this;
        }

        public Builder pushObserver(PushObserver pushObserver) {
            this.pushObserver = pushObserver;
            return this;
        }

        public Builder socket(Socket socket) throws IOException {
            return socket(socket, ((InetSocketAddress) socket.getRemoteSocketAddress()).getHostName(), q.d(q.m(socket)), q.c(q.i(socket)));
        }

        public Builder socket(Socket socket, String str, h hVar, g gVar) {
            this.socket = socket;
            this.hostName = str;
            this.source = hVar;
            this.sink = gVar;
            return this;
        }
    }
}
