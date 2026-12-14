package com.squareup.okhttp.internal.framed;

import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.squareup.okhttp.Protocol;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.d0;
import okio.e0;
import okio.f;
import okio.g;
import okio.h;
import okio.i;

/* JADX INFO: loaded from: classes7.dex */
public final class Http2 implements Variant {
    static final byte FLAG_ACK = 1;
    static final byte FLAG_COMPRESSED = 32;
    static final byte FLAG_END_HEADERS = 4;
    static final byte FLAG_END_PUSH_PROMISE = 4;
    static final byte FLAG_END_STREAM = 1;
    static final byte FLAG_NONE = 0;
    static final byte FLAG_PADDED = 8;
    static final byte FLAG_PRIORITY = 32;
    static final int INITIAL_MAX_FRAME_SIZE = 16384;
    static final byte TYPE_CONTINUATION = 9;
    static final byte TYPE_DATA = 0;
    static final byte TYPE_GOAWAY = 7;
    static final byte TYPE_HEADERS = 1;
    static final byte TYPE_PING = 6;
    static final byte TYPE_PRIORITY = 2;
    static final byte TYPE_PUSH_PROMISE = 5;
    static final byte TYPE_RST_STREAM = 3;
    static final byte TYPE_SETTINGS = 4;
    static final byte TYPE_WINDOW_UPDATE = 8;
    private static final Logger logger = Logger.getLogger(FrameLogger.class.getName());
    private static final i CONNECTION_PREFACE = i.k("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    static final class ContinuationSource implements d0 {
        byte flags;
        int left;
        int length;
        short padding;
        private final h source;
        int streamId;

        public ContinuationSource(h hVar) {
            this.source = hVar;
        }

        private void readContinuationHeader() throws IOException {
            int i7 = this.streamId;
            int medium = Http2.readMedium(this.source);
            this.left = medium;
            this.length = medium;
            byte b7 = (byte) (this.source.readByte() & 255);
            this.flags = (byte) (this.source.readByte() & 255);
            if (Http2.logger.isLoggable(Level.FINE)) {
                Http2.logger.fine(FrameLogger.formatHeader(true, this.streamId, this.length, b7, this.flags));
            }
            int i8 = this.source.readInt() & Integer.MAX_VALUE;
            this.streamId = i8;
            if (b7 != 9) {
                throw Http2.ioException("%s != TYPE_CONTINUATION", Byte.valueOf(b7));
            }
            if (i8 != i7) {
                throw Http2.ioException("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // okio.d0
        public long read(f fVar, long j7) throws IOException {
            while (true) {
                int i7 = this.left;
                if (i7 != 0) {
                    long j8 = this.source.read(fVar, Math.min(j7, i7));
                    if (j8 == -1) {
                        return -1L;
                    }
                    this.left = (int) (((long) this.left) - j8);
                    return j8;
                }
                this.source.skip(this.padding);
                this.padding = (short) 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                readContinuationHeader();
            }
        }

        @Override // okio.d0
        public e0 timeout() {
            return this.source.timeout();
        }
    }

    static final class FrameLogger {
        private static final String[] TYPES = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        private static final String[] FLAGS = new String[64];
        private static final String[] BINARY = new String[256];

        static {
            int i7 = 0;
            int i8 = 0;
            while (true) {
                String[] strArr = BINARY;
                if (i8 >= strArr.length) {
                    break;
                }
                strArr[i8] = String.format("%8s", Integer.toBinaryString(i8)).replace(' ', '0');
                i8++;
            }
            String[] strArr2 = FLAGS;
            strArr2[0] = "";
            strArr2[1] = "END_STREAM";
            int[] iArr = {1};
            strArr2[8] = "PADDED";
            int i9 = iArr[0];
            strArr2[i9 | 8] = strArr2[i9] + "|PADDED";
            strArr2[4] = "END_HEADERS";
            strArr2[32] = "PRIORITY";
            strArr2[36] = "END_HEADERS|PRIORITY";
            int[] iArr2 = {4, 32, 36};
            for (int i10 = 0; i10 < 3; i10++) {
                int i11 = iArr2[i10];
                int i12 = iArr[0];
                String[] strArr3 = FLAGS;
                int i13 = i12 | i11;
                strArr3[i13] = strArr3[i12] + '|' + strArr3[i11];
                strArr3[i13 | 8] = strArr3[i12] + '|' + strArr3[i11] + "|PADDED";
            }
            while (true) {
                String[] strArr4 = FLAGS;
                if (i7 >= strArr4.length) {
                    return;
                }
                if (strArr4[i7] == null) {
                    strArr4[i7] = BINARY[i7];
                }
                i7++;
            }
        }

        FrameLogger() {
        }

        static String formatFlags(byte b7, byte b8) {
            if (b8 == 0) {
                return "";
            }
            if (b7 != 2 && b7 != 3) {
                if (b7 == 4 || b7 == 6) {
                    return b8 == 1 ? "ACK" : BINARY[b8];
                }
                if (b7 != 7 && b7 != 8) {
                    String[] strArr = FLAGS;
                    String str = b8 < strArr.length ? strArr[b8] : BINARY[b8];
                    if (b7 != 5 || (b8 & 4) == 0) {
                        return (b7 != 0 || (b8 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                    }
                    return str.replace("HEADERS", "PUSH_PROMISE");
                }
            }
            return BINARY[b8];
        }

        static String formatHeader(boolean z6, int i7, int i8, byte b7, byte b8) {
            String[] strArr = TYPES;
            String str = b7 < strArr.length ? strArr[b7] : String.format("0x%02x", Byte.valueOf(b7));
            String flags = formatFlags(b7, b8);
            Object[] objArr = new Object[5];
            objArr[0] = z6 ? "<<" : ">>";
            objArr[1] = Integer.valueOf(i7);
            objArr[2] = Integer.valueOf(i8);
            objArr[3] = str;
            objArr[4] = flags;
            return String.format("%s 0x%08x %5d %-13s %s", objArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IllegalArgumentException illegalArgument(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IOException ioException(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lengthWithoutPadding(int i7, byte b7, short s6) throws IOException {
        if ((b7 & 8) != 0) {
            i7--;
        }
        if (s6 <= i7) {
            return (short) (i7 - s6);
        }
        throw ioException("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s6), Integer.valueOf(i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int readMedium(h hVar) throws IOException {
        return (hVar.readByte() & 255) | ((hVar.readByte() & 255) << 16) | ((hVar.readByte() & 255) << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void writeMedium(g gVar, int i7) throws IOException {
        gVar.writeByte((i7 >>> 16) & 255);
        gVar.writeByte((i7 >>> 8) & 255);
        gVar.writeByte(i7 & 255);
    }

    @Override // com.squareup.okhttp.internal.framed.Variant
    public Protocol getProtocol() {
        return Protocol.HTTP_2;
    }

    @Override // com.squareup.okhttp.internal.framed.Variant
    public FrameReader newReader(h hVar, boolean z6) {
        return new Reader(hVar, 4096, z6);
    }

    @Override // com.squareup.okhttp.internal.framed.Variant
    public FrameWriter newWriter(g gVar, boolean z6) {
        return new Writer(gVar, z6);
    }

    static final class Reader implements FrameReader {
        private final boolean client;
        private final ContinuationSource continuation;
        final Hpack.Reader hpackReader;
        private final h source;

        Reader(h hVar, int i7, boolean z6) {
            this.source = hVar;
            this.client = z6;
            ContinuationSource continuationSource = new ContinuationSource(hVar);
            this.continuation = continuationSource;
            this.hpackReader = new Hpack.Reader(i7, continuationSource);
        }

        private void readData(FrameReader.Handler handler, int i7, byte b7, int i8) throws IOException {
            boolean z6 = (b7 & 1) != 0;
            if ((b7 & 32) != 0) {
                throw Http2.ioException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
            }
            short s6 = (b7 & 8) != 0 ? (short) (this.source.readByte() & 255) : (short) 0;
            handler.data(z6, i8, this.source, Http2.lengthWithoutPadding(i7, b7, s6));
            this.source.skip(s6);
        }

        private void readGoAway(FrameReader.Handler handler, int i7, byte b7, int i8) throws IOException {
            if (i7 < 8) {
                throw Http2.ioException("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i7));
            }
            if (i8 != 0) {
                throw Http2.ioException("TYPE_GOAWAY streamId != 0", new Object[0]);
            }
            int i9 = this.source.readInt();
            int i10 = this.source.readInt();
            int i11 = i7 - 8;
            ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(i10);
            if (errorCodeFromHttp2 == null) {
                throw Http2.ioException("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i10));
            }
            i iVarO = i.f59221h0;
            if (i11 > 0) {
                iVarO = this.source.o(i11);
            }
            handler.goAway(i9, errorCodeFromHttp2, iVarO);
        }

        private List<Header> readHeaderBlock(int i7, short s6, byte b7, int i8) throws IOException {
            ContinuationSource continuationSource = this.continuation;
            continuationSource.left = i7;
            continuationSource.length = i7;
            continuationSource.padding = s6;
            continuationSource.flags = b7;
            continuationSource.streamId = i8;
            this.hpackReader.readHeaders();
            return this.hpackReader.getAndResetHeaderList();
        }

        private void readHeaders(FrameReader.Handler handler, int i7, byte b7, int i8) throws IOException {
            if (i8 == 0) {
                throw Http2.ioException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
            }
            boolean z6 = (b7 & 1) != 0;
            short s6 = (b7 & 8) != 0 ? (short) (this.source.readByte() & 255) : (short) 0;
            if ((b7 & 32) != 0) {
                readPriority(handler, i8);
                i7 -= 5;
            }
            handler.headers(false, z6, i8, -1, readHeaderBlock(Http2.lengthWithoutPadding(i7, b7, s6), s6, b7, i8), HeadersMode.HTTP_20_HEADERS);
        }

        private void readPing(FrameReader.Handler handler, int i7, byte b7, int i8) throws IOException {
            if (i7 != 8) {
                throw Http2.ioException("TYPE_PING length != 8: %s", Integer.valueOf(i7));
            }
            if (i8 != 0) {
                throw Http2.ioException("TYPE_PING streamId != 0", new Object[0]);
            }
            handler.ping((b7 & 1) != 0, this.source.readInt(), this.source.readInt());
        }

        private void readPriority(FrameReader.Handler handler, int i7, byte b7, int i8) throws IOException {
            if (i7 != 5) {
                throw Http2.ioException("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i7));
            }
            if (i8 == 0) {
                throw Http2.ioException("TYPE_PRIORITY streamId == 0", new Object[0]);
            }
            readPriority(handler, i8);
        }

        private void readPushPromise(FrameReader.Handler handler, int i7, byte b7, int i8) throws IOException {
            if (i8 == 0) {
                throw Http2.ioException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            }
            short s6 = (b7 & 8) != 0 ? (short) (this.source.readByte() & 255) : (short) 0;
            handler.pushPromise(i8, this.source.readInt() & Integer.MAX_VALUE, readHeaderBlock(Http2.lengthWithoutPadding(i7 - 4, b7, s6), s6, b7, i8));
        }

        private void readRstStream(FrameReader.Handler handler, int i7, byte b7, int i8) throws IOException {
            if (i7 != 4) {
                throw Http2.ioException("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i7));
            }
            if (i8 == 0) {
                throw Http2.ioException("TYPE_RST_STREAM streamId == 0", new Object[0]);
            }
            int i9 = this.source.readInt();
            ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(i9);
            if (errorCodeFromHttp2 == null) {
                throw Http2.ioException("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i9));
            }
            handler.rstStream(i8, errorCodeFromHttp2);
        }

        private void readSettings(FrameReader.Handler handler, int i7, byte b7, int i8) throws IOException {
            if (i8 != 0) {
                throw Http2.ioException("TYPE_SETTINGS streamId != 0", new Object[0]);
            }
            if ((b7 & 1) != 0) {
                if (i7 != 0) {
                    throw Http2.ioException("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                }
                handler.ackSettings();
                return;
            }
            if (i7 % 6 != 0) {
                throw Http2.ioException("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i7));
            }
            Settings settings = new Settings();
            for (int i9 = 0; i9 < i7; i9 += 6) {
                short s6 = this.source.readShort();
                int i10 = this.source.readInt();
                switch (s6) {
                    case 1:
                    case 6:
                        break;
                    case 2:
                        if (i10 != 0 && i10 != 1) {
                            throw Http2.ioException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        }
                        break;
                        break;
                    case 3:
                        s6 = 4;
                        break;
                    case 4:
                        if (i10 < 0) {
                            throw Http2.ioException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        }
                        s6 = 7;
                        break;
                        break;
                    case 5:
                        if (i10 < 16384 || i10 > 16777215) {
                            throw Http2.ioException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i10));
                        }
                        break;
                        break;
                    default:
                        throw Http2.ioException("PROTOCOL_ERROR invalid settings id: %s", Short.valueOf(s6));
                }
                settings.set(s6, 0, i10);
            }
            handler.settings(false, settings);
            if (settings.getHeaderTableSize() >= 0) {
                this.hpackReader.headerTableSizeSetting(settings.getHeaderTableSize());
            }
        }

        private void readWindowUpdate(FrameReader.Handler handler, int i7, byte b7, int i8) throws IOException {
            if (i7 != 4) {
                throw Http2.ioException("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i7));
            }
            long j7 = ((long) this.source.readInt()) & 2147483647L;
            if (j7 == 0) {
                throw Http2.ioException("windowSizeIncrement was 0", Long.valueOf(j7));
            }
            handler.windowUpdate(i8, j7);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.source.close();
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader
        public boolean nextFrame(FrameReader.Handler handler) throws IOException {
            try {
                this.source.Z(9L);
                int medium = Http2.readMedium(this.source);
                if (medium < 0 || medium > 16384) {
                    throw Http2.ioException("FRAME_SIZE_ERROR: %s", Integer.valueOf(medium));
                }
                byte b7 = (byte) (this.source.readByte() & 255);
                byte b8 = (byte) (this.source.readByte() & 255);
                int i7 = this.source.readInt() & Integer.MAX_VALUE;
                if (Http2.logger.isLoggable(Level.FINE)) {
                    Http2.logger.fine(FrameLogger.formatHeader(true, i7, medium, b7, b8));
                }
                switch (b7) {
                    case 0:
                        readData(handler, medium, b8, i7);
                        return true;
                    case 1:
                        readHeaders(handler, medium, b8, i7);
                        return true;
                    case 2:
                        readPriority(handler, medium, b8, i7);
                        return true;
                    case 3:
                        readRstStream(handler, medium, b8, i7);
                        return true;
                    case 4:
                        readSettings(handler, medium, b8, i7);
                        return true;
                    case 5:
                        readPushPromise(handler, medium, b8, i7);
                        return true;
                    case 6:
                        readPing(handler, medium, b8, i7);
                        return true;
                    case 7:
                        readGoAway(handler, medium, b8, i7);
                        return true;
                    case 8:
                        readWindowUpdate(handler, medium, b8, i7);
                        return true;
                    default:
                        this.source.skip(medium);
                        return true;
                }
            } catch (IOException unused) {
                return false;
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader
        public void readConnectionPreface() throws IOException {
            if (this.client) {
                return;
            }
            i iVarO = this.source.o(Http2.CONNECTION_PREFACE.Q());
            if (Http2.logger.isLoggable(Level.FINE)) {
                Http2.logger.fine(String.format("<< CONNECTION %s", iVarO.B()));
            }
            if (!Http2.CONNECTION_PREFACE.equals(iVarO)) {
                throw Http2.ioException("Expected a connection header but was %s", iVarO.U());
            }
        }

        private void readPriority(FrameReader.Handler handler, int i7) throws IOException {
            int i8 = this.source.readInt();
            handler.priority(i7, i8 & Integer.MAX_VALUE, (this.source.readByte() & 255) + 1, (Integer.MIN_VALUE & i8) != 0);
        }
    }

    static final class Writer implements FrameWriter {
        private final boolean client;
        private boolean closed;
        private final f hpackBuffer;
        private final Hpack.Writer hpackWriter;
        private int maxFrameSize;
        private final g sink;

        Writer(g gVar, boolean z6) {
            this.sink = gVar;
            this.client = z6;
            f fVar = new f();
            this.hpackBuffer = fVar;
            this.hpackWriter = new Hpack.Writer(fVar);
            this.maxFrameSize = 16384;
        }

        private void writeContinuationFrames(int i7, long j7) throws IOException {
            while (j7 > 0) {
                int iMin = (int) Math.min(this.maxFrameSize, j7);
                long j8 = iMin;
                j7 -= j8;
                frameHeader(i7, iMin, (byte) 9, j7 == 0 ? (byte) 4 : (byte) 0);
                this.sink.write(this.hpackBuffer, j8);
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void ackSettings(Settings settings) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            this.maxFrameSize = settings.getMaxFrameSize(this.maxFrameSize);
            frameHeader(0, 0, (byte) 4, (byte) 1);
            this.sink.flush();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            this.closed = true;
            this.sink.close();
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void connectionPreface() throws IOException {
            try {
                if (this.closed) {
                    throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
                }
                if (this.client) {
                    if (Http2.logger.isLoggable(Level.FINE)) {
                        Http2.logger.fine(String.format(">> CONNECTION %s", Http2.CONNECTION_PREFACE.B()));
                    }
                    this.sink.write(Http2.CONNECTION_PREFACE.T());
                    this.sink.flush();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void data(boolean z6, int i7, f fVar, int i8) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            dataFrame(i7, z6 ? (byte) 1 : (byte) 0, fVar, i8);
        }

        void dataFrame(int i7, byte b7, f fVar, int i8) throws IOException {
            frameHeader(i7, i8, (byte) 0, b7);
            if (i8 > 0) {
                this.sink.write(fVar, i8);
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void flush() throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            this.sink.flush();
        }

        void frameHeader(int i7, int i8, byte b7, byte b8) throws IOException {
            if (Http2.logger.isLoggable(Level.FINE)) {
                Http2.logger.fine(FrameLogger.formatHeader(false, i7, i8, b7, b8));
            }
            int i9 = this.maxFrameSize;
            if (i8 > i9) {
                throw Http2.illegalArgument("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i9), Integer.valueOf(i8));
            }
            if ((Integer.MIN_VALUE & i7) != 0) {
                throw Http2.illegalArgument("reserved bit set: %s", Integer.valueOf(i7));
            }
            Http2.writeMedium(this.sink, i8);
            this.sink.writeByte(b7 & 255);
            this.sink.writeByte(b8 & 255);
            this.sink.writeInt(i7 & Integer.MAX_VALUE);
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void goAway(int i7, ErrorCode errorCode, byte[] bArr) throws IOException {
            try {
                if (this.closed) {
                    throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
                }
                if (errorCode.httpCode == -1) {
                    throw Http2.illegalArgument("errorCode.httpCode == -1", new Object[0]);
                }
                frameHeader(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.sink.writeInt(i7);
                this.sink.writeInt(errorCode.httpCode);
                if (bArr.length > 0) {
                    this.sink.write(bArr);
                }
                this.sink.flush();
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void headers(int i7, List<Header> list) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            headers(false, i7, list);
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public int maxDataLength() {
            return this.maxFrameSize;
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void ping(boolean z6, int i7, int i8) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            frameHeader(0, 8, (byte) 6, z6 ? (byte) 1 : (byte) 0);
            this.sink.writeInt(i7);
            this.sink.writeInt(i8);
            this.sink.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void pushPromise(int i7, int i8, List<Header> list) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            this.hpackWriter.writeHeaders(list);
            long jG0 = this.hpackBuffer.g0();
            int iMin = (int) Math.min(this.maxFrameSize - 4, jG0);
            long j7 = iMin;
            frameHeader(i7, iMin + 4, (byte) 5, jG0 == j7 ? (byte) 4 : (byte) 0);
            this.sink.writeInt(i8 & Integer.MAX_VALUE);
            this.sink.write(this.hpackBuffer, j7);
            if (jG0 > j7) {
                writeContinuationFrames(i7, jG0 - j7);
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void rstStream(int i7, ErrorCode errorCode) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            if (errorCode.httpCode == -1) {
                throw new IllegalArgumentException();
            }
            frameHeader(i7, 4, (byte) 3, (byte) 0);
            this.sink.writeInt(errorCode.httpCode);
            this.sink.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void settings(Settings settings) throws IOException {
            int i7;
            try {
                if (this.closed) {
                    throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
                }
                int i8 = 0;
                frameHeader(0, settings.size() * 6, (byte) 4, (byte) 0);
                while (i8 < 10) {
                    if (settings.isSet(i8)) {
                        if (i8 == 4) {
                            i7 = 3;
                        } else {
                            i7 = i8 == 7 ? 4 : i8;
                        }
                        this.sink.writeShort(i7);
                        this.sink.writeInt(settings.get(i8));
                    }
                    i8++;
                }
                this.sink.flush();
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void synReply(boolean z6, int i7, List<Header> list) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            headers(z6, i7, list);
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void synStream(boolean z6, boolean z7, int i7, int i8, List<Header> list) throws IOException {
            try {
                if (z7) {
                    throw new UnsupportedOperationException();
                }
                if (this.closed) {
                    throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
                }
                headers(z6, i7, list);
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void windowUpdate(int i7, long j7) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            if (j7 == 0 || j7 > 2147483647L) {
                throw Http2.illegalArgument("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j7));
            }
            frameHeader(i7, 4, (byte) 8, (byte) 0);
            this.sink.writeInt((int) j7);
            this.sink.flush();
        }

        void headers(boolean z6, int i7, List<Header> list) throws IOException {
            if (!this.closed) {
                this.hpackWriter.writeHeaders(list);
                long jG0 = this.hpackBuffer.g0();
                int iMin = (int) Math.min(this.maxFrameSize, jG0);
                long j7 = iMin;
                byte b7 = jG0 == j7 ? (byte) 4 : (byte) 0;
                if (z6) {
                    b7 = (byte) (b7 | 1);
                }
                frameHeader(i7, iMin, (byte) 1, b7);
                this.sink.write(this.hpackBuffer, j7);
                if (jG0 > j7) {
                    writeContinuationFrames(i7, jG0 - j7);
                    return;
                }
                return;
            }
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
    }
}
