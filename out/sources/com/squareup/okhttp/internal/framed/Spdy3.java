package com.squareup.okhttp.internal.framed;

import androidx.core.view.ViewCompat;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.Util;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.ProtocolException;
import java.util.List;
import java.util.zip.Deflater;
import okio.b0;
import okio.f;
import okio.g;
import okio.h;
import okio.i;
import okio.j;
import okio.q;

/* JADX INFO: loaded from: classes7.dex */
public final class Spdy3 implements Variant {
    static final byte[] DICTIONARY;
    static final int FLAG_FIN = 1;
    static final int FLAG_UNIDIRECTIONAL = 2;
    static final int TYPE_DATA = 0;
    static final int TYPE_GOAWAY = 7;
    static final int TYPE_HEADERS = 8;
    static final int TYPE_PING = 6;
    static final int TYPE_RST_STREAM = 3;
    static final int TYPE_SETTINGS = 4;
    static final int TYPE_SYN_REPLY = 2;
    static final int TYPE_SYN_STREAM = 1;
    static final int TYPE_WINDOW_UPDATE = 9;
    static final int VERSION = 3;

    static final class Reader implements FrameReader {
        private final boolean client;
        private final NameValueBlockReader headerBlockReader;
        private final h source;

        Reader(h hVar, boolean z6) {
            this.source = hVar;
            this.headerBlockReader = new NameValueBlockReader(hVar);
            this.client = z6;
        }

        private static IOException ioException(String str, Object... objArr) throws IOException {
            throw new IOException(String.format(str, objArr));
        }

        private void readGoAway(FrameReader.Handler handler, int i7, int i8) throws IOException {
            if (i8 != 8) {
                throw ioException("TYPE_GOAWAY length: %d != 8", Integer.valueOf(i8));
            }
            int i9 = this.source.readInt() & Integer.MAX_VALUE;
            int i10 = this.source.readInt();
            ErrorCode errorCodeFromSpdyGoAway = ErrorCode.fromSpdyGoAway(i10);
            if (errorCodeFromSpdyGoAway == null) {
                throw ioException("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i10));
            }
            handler.goAway(i9, errorCodeFromSpdyGoAway, i.f59221h0);
        }

        private void readHeaders(FrameReader.Handler handler, int i7, int i8) throws IOException {
            handler.headers(false, false, this.source.readInt() & Integer.MAX_VALUE, -1, this.headerBlockReader.readNameValueBlock(i8 - 4), HeadersMode.SPDY_HEADERS);
        }

        private void readPing(FrameReader.Handler handler, int i7, int i8) throws IOException {
            if (i8 != 4) {
                throw ioException("TYPE_PING length: %d != 4", Integer.valueOf(i8));
            }
            int i9 = this.source.readInt();
            handler.ping(this.client == ((i9 & 1) == 1), i9, 0);
        }

        private void readRstStream(FrameReader.Handler handler, int i7, int i8) throws IOException {
            if (i8 != 8) {
                throw ioException("TYPE_RST_STREAM length: %d != 8", Integer.valueOf(i8));
            }
            int i9 = this.source.readInt() & Integer.MAX_VALUE;
            int i10 = this.source.readInt();
            ErrorCode errorCodeFromSpdy3Rst = ErrorCode.fromSpdy3Rst(i10);
            if (errorCodeFromSpdy3Rst == null) {
                throw ioException("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i10));
            }
            handler.rstStream(i9, errorCodeFromSpdy3Rst);
        }

        private void readSettings(FrameReader.Handler handler, int i7, int i8) throws IOException {
            int i9 = this.source.readInt();
            if (i8 != (i9 * 8) + 4) {
                throw ioException("TYPE_SETTINGS length: %d != 4 + 8 * %d", Integer.valueOf(i8), Integer.valueOf(i9));
            }
            Settings settings = new Settings();
            for (int i10 = 0; i10 < i9; i10++) {
                int i11 = this.source.readInt();
                settings.set(i11 & ViewCompat.MEASURED_SIZE_MASK, ((-16777216) & i11) >>> 24, this.source.readInt());
            }
            handler.settings((i7 & 1) != 0, settings);
        }

        private void readSynReply(FrameReader.Handler handler, int i7, int i8) throws IOException {
            handler.headers(false, (i7 & 1) != 0, this.source.readInt() & Integer.MAX_VALUE, -1, this.headerBlockReader.readNameValueBlock(i8 - 4), HeadersMode.SPDY_REPLY);
        }

        private void readSynStream(FrameReader.Handler handler, int i7, int i8) throws IOException {
            int i9 = this.source.readInt() & Integer.MAX_VALUE;
            int i10 = this.source.readInt() & Integer.MAX_VALUE;
            this.source.readShort();
            handler.headers((i7 & 2) != 0, (i7 & 1) != 0, i9, i10, this.headerBlockReader.readNameValueBlock(i8 - 10), HeadersMode.SPDY_SYN_STREAM);
        }

        private void readWindowUpdate(FrameReader.Handler handler, int i7, int i8) throws IOException {
            if (i8 != 8) {
                throw ioException("TYPE_WINDOW_UPDATE length: %d != 8", Integer.valueOf(i8));
            }
            int i9 = this.source.readInt() & Integer.MAX_VALUE;
            long j7 = this.source.readInt() & Integer.MAX_VALUE;
            if (j7 == 0) {
                throw ioException("windowSizeIncrement was 0", Long.valueOf(j7));
            }
            handler.windowUpdate(i9, j7);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.headerBlockReader.close();
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader
        public boolean nextFrame(FrameReader.Handler handler) throws IOException {
            try {
                int i7 = this.source.readInt();
                int i8 = this.source.readInt();
                boolean z6 = (Integer.MIN_VALUE & i7) != 0;
                int i9 = ((-16777216) & i8) >>> 24;
                int i10 = i8 & ViewCompat.MEASURED_SIZE_MASK;
                if (!z6) {
                    handler.data((i9 & 1) != 0, i7 & Integer.MAX_VALUE, this.source, i10);
                    return true;
                }
                int i11 = (2147418112 & i7) >>> 16;
                int i12 = i7 & 65535;
                if (i11 != 3) {
                    throw new ProtocolException("version != 3: " + i11);
                }
                switch (i12) {
                    case 1:
                        readSynStream(handler, i9, i10);
                        return true;
                    case 2:
                        readSynReply(handler, i9, i10);
                        return true;
                    case 3:
                        readRstStream(handler, i9, i10);
                        return true;
                    case 4:
                        readSettings(handler, i9, i10);
                        return true;
                    case 5:
                    default:
                        this.source.skip(i10);
                        return true;
                    case 6:
                        readPing(handler, i9, i10);
                        return true;
                    case 7:
                        readGoAway(handler, i9, i10);
                        return true;
                    case 8:
                        readHeaders(handler, i9, i10);
                        return true;
                    case 9:
                        readWindowUpdate(handler, i9, i10);
                        return true;
                }
            } catch (IOException unused) {
                return false;
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameReader
        public void readConnectionPreface() {
        }
    }

    static final class Writer implements FrameWriter {
        private final boolean client;
        private boolean closed;
        private final f headerBlockBuffer;
        private final g headerBlockOut;
        private final g sink;

        Writer(g gVar, boolean z6) {
            this.sink = gVar;
            this.client = z6;
            Deflater deflater = new Deflater();
            deflater.setDictionary(Spdy3.DICTIONARY);
            f fVar = new f();
            this.headerBlockBuffer = fVar;
            this.headerBlockOut = q.c(new j((b0) fVar, deflater));
        }

        private void writeNameValueBlockToBuffer(List<Header> list) throws IOException {
            this.headerBlockOut.writeInt(list.size());
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                i iVar = list.get(i7).name;
                this.headerBlockOut.writeInt(iVar.Q());
                this.headerBlockOut.K(iVar);
                i iVar2 = list.get(i7).value;
                this.headerBlockOut.writeInt(iVar2.Q());
                this.headerBlockOut.K(iVar2);
            }
            this.headerBlockOut.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public void ackSettings(Settings settings) {
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            this.closed = true;
            Util.closeAll(this.sink, this.headerBlockOut);
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void connectionPreface() {
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void data(boolean z6, int i7, f fVar, int i8) throws IOException {
            sendDataFrame(i7, z6 ? 1 : 0, fVar, i8);
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void flush() throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            this.sink.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void goAway(int i7, ErrorCode errorCode, byte[] bArr) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            if (errorCode.spdyGoAwayCode == -1) {
                throw new IllegalArgumentException("errorCode.spdyGoAwayCode == -1");
            }
            this.sink.writeInt(-2147287033);
            this.sink.writeInt(8);
            this.sink.writeInt(i7);
            this.sink.writeInt(errorCode.spdyGoAwayCode);
            this.sink.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void headers(int i7, List<Header> list) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            writeNameValueBlockToBuffer(list);
            int iG0 = (int) (this.headerBlockBuffer.g0() + 4);
            this.sink.writeInt(-2147287032);
            this.sink.writeInt(iG0 & ViewCompat.MEASURED_SIZE_MASK);
            this.sink.writeInt(i7 & Integer.MAX_VALUE);
            this.sink.W(this.headerBlockBuffer);
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public int maxDataLength() {
            return 16383;
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void ping(boolean z6, int i7, int i8) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            if (z6 != (this.client != ((i7 & 1) == 1))) {
                throw new IllegalArgumentException("payload != reply");
            }
            this.sink.writeInt(-2147287034);
            this.sink.writeInt(4);
            this.sink.writeInt(i7);
            this.sink.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public void pushPromise(int i7, int i8, List<Header> list) throws IOException {
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void rstStream(int i7, ErrorCode errorCode) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            if (errorCode.spdyRstCode == -1) {
                throw new IllegalArgumentException();
            }
            this.sink.writeInt(-2147287037);
            this.sink.writeInt(8);
            this.sink.writeInt(i7 & Integer.MAX_VALUE);
            this.sink.writeInt(errorCode.spdyRstCode);
            this.sink.flush();
        }

        void sendDataFrame(int i7, int i8, f fVar, int i9) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            long j7 = i9;
            if (j7 > 16777215) {
                throw new IllegalArgumentException("FRAME_TOO_LARGE max size is 16Mib: " + i9);
            }
            this.sink.writeInt(i7 & Integer.MAX_VALUE);
            this.sink.writeInt(((i8 & 255) << 24) | (16777215 & i9));
            if (i9 > 0) {
                this.sink.write(fVar, j7);
            }
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void settings(Settings settings) throws IOException {
            try {
                if (this.closed) {
                    throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
                }
                int size = settings.size();
                this.sink.writeInt(-2147287036);
                this.sink.writeInt(((size * 8) + 4) & ViewCompat.MEASURED_SIZE_MASK);
                this.sink.writeInt(size);
                for (int i7 = 0; i7 <= 10; i7++) {
                    if (settings.isSet(i7)) {
                        this.sink.writeInt(((settings.flags(i7) & 255) << 24) | (i7 & ViewCompat.MEASURED_SIZE_MASK));
                        this.sink.writeInt(settings.get(i7));
                    }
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
            writeNameValueBlockToBuffer(list);
            int iG0 = (int) (this.headerBlockBuffer.g0() + 4);
            this.sink.writeInt(-2147287038);
            this.sink.writeInt((((z6 ? 1 : 0) & 255) << 24) | (iG0 & ViewCompat.MEASURED_SIZE_MASK));
            this.sink.writeInt(i7 & Integer.MAX_VALUE);
            this.sink.W(this.headerBlockBuffer);
            this.sink.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void synStream(boolean z6, boolean z7, int i7, int i8, List<Header> list) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            writeNameValueBlockToBuffer(list);
            int iG0 = (int) (this.headerBlockBuffer.g0() + 10);
            int i9 = (z6 ? 1 : 0) | (z7 ? 2 : 0);
            this.sink.writeInt(-2147287039);
            this.sink.writeInt(((i9 & 255) << 24) | (iG0 & ViewCompat.MEASURED_SIZE_MASK));
            this.sink.writeInt(i7 & Integer.MAX_VALUE);
            this.sink.writeInt(Integer.MAX_VALUE & i8);
            this.sink.writeShort(0);
            this.sink.W(this.headerBlockBuffer);
            this.sink.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.FrameWriter
        public synchronized void windowUpdate(int i7, long j7) throws IOException {
            if (this.closed) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            if (j7 == 0 || j7 > 2147483647L) {
                throw new IllegalArgumentException("windowSizeIncrement must be between 1 and 0x7fffffff: " + j7);
            }
            this.sink.writeInt(-2147287031);
            this.sink.writeInt(8);
            this.sink.writeInt(i7);
            this.sink.writeInt((int) j7);
            this.sink.flush();
        }
    }

    static {
        try {
            DICTIONARY = "\u0000\u0000\u0000\u0007options\u0000\u0000\u0000\u0004head\u0000\u0000\u0000\u0004post\u0000\u0000\u0000\u0003put\u0000\u0000\u0000\u0006delete\u0000\u0000\u0000\u0005trace\u0000\u0000\u0000\u0006accept\u0000\u0000\u0000\u000eaccept-charset\u0000\u0000\u0000\u000faccept-encoding\u0000\u0000\u0000\u000faccept-language\u0000\u0000\u0000\raccept-ranges\u0000\u0000\u0000\u0003age\u0000\u0000\u0000\u0005allow\u0000\u0000\u0000\rauthorization\u0000\u0000\u0000\rcache-control\u0000\u0000\u0000\nconnection\u0000\u0000\u0000\fcontent-base\u0000\u0000\u0000\u0010content-encoding\u0000\u0000\u0000\u0010content-language\u0000\u0000\u0000\u000econtent-length\u0000\u0000\u0000\u0010content-location\u0000\u0000\u0000\u000bcontent-md5\u0000\u0000\u0000\rcontent-range\u0000\u0000\u0000\fcontent-type\u0000\u0000\u0000\u0004date\u0000\u0000\u0000\u0004etag\u0000\u0000\u0000\u0006expect\u0000\u0000\u0000\u0007expires\u0000\u0000\u0000\u0004from\u0000\u0000\u0000\u0004host\u0000\u0000\u0000\bif-match\u0000\u0000\u0000\u0011if-modified-since\u0000\u0000\u0000\rif-none-match\u0000\u0000\u0000\bif-range\u0000\u0000\u0000\u0013if-unmodified-since\u0000\u0000\u0000\rlast-modified\u0000\u0000\u0000\blocation\u0000\u0000\u0000\fmax-forwards\u0000\u0000\u0000\u0006pragma\u0000\u0000\u0000\u0012proxy-authenticate\u0000\u0000\u0000\u0013proxy-authorization\u0000\u0000\u0000\u0005range\u0000\u0000\u0000\u0007referer\u0000\u0000\u0000\u000bretry-after\u0000\u0000\u0000\u0006server\u0000\u0000\u0000\u0002te\u0000\u0000\u0000\u0007trailer\u0000\u0000\u0000\u0011transfer-encoding\u0000\u0000\u0000\u0007upgrade\u0000\u0000\u0000\nuser-agent\u0000\u0000\u0000\u0004vary\u0000\u0000\u0000\u0003via\u0000\u0000\u0000\u0007warning\u0000\u0000\u0000\u0010www-authenticate\u0000\u0000\u0000\u0006method\u0000\u0000\u0000\u0003get\u0000\u0000\u0000\u0006status\u0000\u0000\u0000\u0006200 OK\u0000\u0000\u0000\u0007version\u0000\u0000\u0000\bHTTP/1.1\u0000\u0000\u0000\u0003url\u0000\u0000\u0000\u0006public\u0000\u0000\u0000\nset-cookie\u0000\u0000\u0000\nkeep-alive\u0000\u0000\u0000\u0006origin100101201202205206300302303304305306307402405406407408409410411412413414415416417502504505203 Non-Authoritative Information204 No Content301 Moved Permanently400 Bad Request401 Unauthorized403 Forbidden404 Not Found500 Internal Server Error501 Not Implemented503 Service UnavailableJan Feb Mar Apr May Jun Jul Aug Sept Oct Nov Dec 00:00:00 Mon, Tue, Wed, Thu, Fri, Sat, Sun, GMTchunked,text/html,image/png,image/jpg,image/gif,application/xml,application/xhtml+xml,text/plain,text/javascript,publicprivatemax-age=gzip,deflate,sdchcharset=utf-8charset=iso-8859-1,utf-,*,enq=0.".getBytes(Util.UTF_8.name());
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }

    @Override // com.squareup.okhttp.internal.framed.Variant
    public Protocol getProtocol() {
        return Protocol.SPDY_3;
    }

    @Override // com.squareup.okhttp.internal.framed.Variant
    public FrameReader newReader(h hVar, boolean z6) {
        return new Reader(hVar, z6);
    }

    @Override // com.squareup.okhttp.internal.framed.Variant
    public FrameWriter newWriter(g gVar, boolean z6) {
        return new Writer(gVar, z6);
    }
}
