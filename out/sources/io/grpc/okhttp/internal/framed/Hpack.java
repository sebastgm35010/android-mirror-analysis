package io.grpc.okhttp.internal.framed;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;
import com.mapbox.common.HttpHeaders;
import io.grpc.internal.GrpcUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.easyconn.carman.common.stats.EasyDriveProp;
import okio.d0;
import okio.f;
import okio.h;
import okio.i;
import okio.q;

/* JADX INFO: loaded from: classes7.dex */
final class Hpack {
    private static final Map<i, Integer> NAME_TO_FIRST_INDEX;
    private static final int PREFIX_4_BITS = 15;
    private static final int PREFIX_5_BITS = 31;
    private static final int PREFIX_6_BITS = 63;
    private static final int PREFIX_7_BITS = 127;
    private static final i PSEUDO_PREFIX = i.k(":");
    private static final int SETTINGS_HEADER_TABLE_SIZE = 4096;
    private static final int SETTINGS_HEADER_TABLE_SIZE_LIMIT = 16384;
    private static final Header[] STATIC_HEADER_TABLE;

    static final class Reader {
        Header[] dynamicTable;
        int dynamicTableByteCount;
        int dynamicTableHeaderCount;
        private final List<Header> headerList;
        private int headerTableSizeSetting;
        private int maxDynamicTableByteCount;
        int nextDynamicTableIndex;
        private final h source;

        Reader(int i7, d0 d0Var) {
            this(i7, i7, d0Var);
        }

        private void adjustDynamicTableByteCount() {
            int i7 = this.maxDynamicTableByteCount;
            int i8 = this.dynamicTableByteCount;
            if (i7 < i8) {
                if (i7 == 0) {
                    clearDynamicTable();
                } else {
                    evictToRecoverBytes(i8 - i7);
                }
            }
        }

        private void clearDynamicTable() {
            Arrays.fill(this.dynamicTable, (Object) null);
            this.nextDynamicTableIndex = this.dynamicTable.length - 1;
            this.dynamicTableHeaderCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private int dynamicTableIndex(int i7) {
            return this.nextDynamicTableIndex + 1 + i7;
        }

        private int evictToRecoverBytes(int i7) {
            int i8;
            int i9 = 0;
            if (i7 > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i8 = this.nextDynamicTableIndex;
                    if (length < i8 || i7 <= 0) {
                        break;
                    }
                    int i10 = this.dynamicTable[length].hpackSize;
                    i7 -= i10;
                    this.dynamicTableByteCount -= i10;
                    this.dynamicTableHeaderCount--;
                    i9++;
                }
                Header[] headerArr = this.dynamicTable;
                System.arraycopy(headerArr, i8 + 1, headerArr, i8 + 1 + i9, this.dynamicTableHeaderCount);
                this.nextDynamicTableIndex += i9;
            }
            return i9;
        }

        private i getName(int i7) throws IOException {
            if (isStaticHeader(i7)) {
                return Hpack.STATIC_HEADER_TABLE[i7].name;
            }
            int iDynamicTableIndex = dynamicTableIndex(i7 - Hpack.STATIC_HEADER_TABLE.length);
            if (iDynamicTableIndex >= 0) {
                Header[] headerArr = this.dynamicTable;
                if (iDynamicTableIndex < headerArr.length) {
                    return headerArr[iDynamicTableIndex].name;
                }
            }
            throw new IOException("Header index too large " + (i7 + 1));
        }

        private void insertIntoDynamicTable(int i7, Header header) {
            this.headerList.add(header);
            int i8 = header.hpackSize;
            if (i7 != -1) {
                i8 -= this.dynamicTable[dynamicTableIndex(i7)].hpackSize;
            }
            int i9 = this.maxDynamicTableByteCount;
            if (i8 > i9) {
                clearDynamicTable();
                return;
            }
            int iEvictToRecoverBytes = evictToRecoverBytes((this.dynamicTableByteCount + i8) - i9);
            if (i7 == -1) {
                int i10 = this.dynamicTableHeaderCount + 1;
                Header[] headerArr = this.dynamicTable;
                if (i10 > headerArr.length) {
                    Header[] headerArr2 = new Header[headerArr.length * 2];
                    System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                    this.nextDynamicTableIndex = this.dynamicTable.length - 1;
                    this.dynamicTable = headerArr2;
                }
                int i11 = this.nextDynamicTableIndex;
                this.nextDynamicTableIndex = i11 - 1;
                this.dynamicTable[i11] = header;
                this.dynamicTableHeaderCount++;
            } else {
                this.dynamicTable[i7 + dynamicTableIndex(i7) + iEvictToRecoverBytes] = header;
            }
            this.dynamicTableByteCount += i8;
        }

        private boolean isStaticHeader(int i7) {
            return i7 >= 0 && i7 <= Hpack.STATIC_HEADER_TABLE.length - 1;
        }

        private int readByte() throws IOException {
            return this.source.readByte() & 255;
        }

        private void readIndexedHeader(int i7) throws IOException {
            if (isStaticHeader(i7)) {
                this.headerList.add(Hpack.STATIC_HEADER_TABLE[i7]);
                return;
            }
            int iDynamicTableIndex = dynamicTableIndex(i7 - Hpack.STATIC_HEADER_TABLE.length);
            if (iDynamicTableIndex >= 0) {
                Header[] headerArr = this.dynamicTable;
                if (iDynamicTableIndex <= headerArr.length - 1) {
                    this.headerList.add(headerArr[iDynamicTableIndex]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i7 + 1));
        }

        private void readLiteralHeaderWithIncrementalIndexingIndexedName(int i7) throws IOException {
            insertIntoDynamicTable(-1, new Header(getName(i7), readByteString()));
        }

        private void readLiteralHeaderWithIncrementalIndexingNewName() throws IOException {
            insertIntoDynamicTable(-1, new Header(Hpack.checkLowercase(readByteString()), readByteString()));
        }

        private void readLiteralHeaderWithoutIndexingIndexedName(int i7) throws IOException {
            this.headerList.add(new Header(getName(i7), readByteString()));
        }

        private void readLiteralHeaderWithoutIndexingNewName() throws IOException {
            this.headerList.add(new Header(Hpack.checkLowercase(readByteString()), readByteString()));
        }

        public List<Header> getAndResetHeaderList() {
            ArrayList arrayList = new ArrayList(this.headerList);
            this.headerList.clear();
            return arrayList;
        }

        void headerTableSizeSetting(int i7) {
            this.headerTableSizeSetting = i7;
            this.maxDynamicTableByteCount = i7;
            adjustDynamicTableByteCount();
        }

        int maxDynamicTableByteCount() {
            return this.maxDynamicTableByteCount;
        }

        i readByteString() throws IOException {
            int i7 = readByte();
            boolean z6 = (i7 & 128) == 128;
            int i8 = readInt(i7, 127);
            return z6 ? i.I(Huffman.get().decode(this.source.Y(i8))) : this.source.o(i8);
        }

        void readHeaders() throws IOException {
            while (!this.source.a0()) {
                byte b7 = this.source.readByte();
                int i7 = b7 & 255;
                if (i7 == 128) {
                    throw new IOException("index == 0");
                }
                if ((b7 & UnsignedBytes.MAX_POWER_OF_TWO) == 128) {
                    readIndexedHeader(readInt(i7, 127) - 1);
                } else if (i7 == 64) {
                    readLiteralHeaderWithIncrementalIndexingNewName();
                } else if ((b7 & SignedBytes.MAX_POWER_OF_TWO) == 64) {
                    readLiteralHeaderWithIncrementalIndexingIndexedName(readInt(i7, 63) - 1);
                } else if ((b7 & 32) == 32) {
                    int i8 = readInt(i7, 31);
                    this.maxDynamicTableByteCount = i8;
                    if (i8 < 0 || i8 > this.headerTableSizeSetting) {
                        throw new IOException("Invalid dynamic table size update " + this.maxDynamicTableByteCount);
                    }
                    adjustDynamicTableByteCount();
                } else if (i7 == 16 || i7 == 0) {
                    readLiteralHeaderWithoutIndexingNewName();
                } else {
                    readLiteralHeaderWithoutIndexingIndexedName(readInt(i7, 15) - 1);
                }
            }
        }

        int readInt(int i7, int i8) throws IOException {
            int i9 = i7 & i8;
            if (i9 < i8) {
                return i9;
            }
            int i10 = 0;
            while (true) {
                int i11 = readByte();
                if ((i11 & 128) == 0) {
                    return i8 + (i11 << i10);
                }
                i8 += (i11 & 127) << i10;
                i10 += 7;
            }
        }

        Reader(int i7, int i8, d0 d0Var) {
            this.headerList = new ArrayList();
            Header[] headerArr = new Header[8];
            this.dynamicTable = headerArr;
            this.nextDynamicTableIndex = headerArr.length - 1;
            this.dynamicTableHeaderCount = 0;
            this.dynamicTableByteCount = 0;
            this.headerTableSizeSetting = i7;
            this.maxDynamicTableByteCount = i8;
            this.source = q.d(d0Var);
        }
    }

    static final class Writer {
        Header[] dynamicTable;
        private int dynamicTableByteCount;
        int dynamicTableHeaderCount;
        private boolean emitDynamicTableSizeUpdate;
        int headerTableSizeSetting;
        private int maxDynamicTableByteCount;
        private int nextDynamicTableIndex;
        private final f out;
        private int smallestHeaderTableSizeSetting;
        private boolean useCompression;

        Writer(f fVar) {
            this(4096, false, fVar);
        }

        private void adjustDynamicTableByteCount() {
            int i7 = this.maxDynamicTableByteCount;
            int i8 = this.dynamicTableByteCount;
            if (i7 < i8) {
                if (i7 == 0) {
                    clearDynamicTable();
                } else {
                    evictToRecoverBytes(i8 - i7);
                }
            }
        }

        private void clearDynamicTable() {
            Arrays.fill(this.dynamicTable, (Object) null);
            this.nextDynamicTableIndex = this.dynamicTable.length - 1;
            this.dynamicTableHeaderCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private int evictToRecoverBytes(int i7) {
            int i8;
            int i9 = 0;
            if (i7 > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i8 = this.nextDynamicTableIndex;
                    if (length < i8 || i7 <= 0) {
                        break;
                    }
                    int i10 = this.dynamicTable[length].hpackSize;
                    i7 -= i10;
                    this.dynamicTableByteCount -= i10;
                    this.dynamicTableHeaderCount--;
                    i9++;
                }
                Header[] headerArr = this.dynamicTable;
                System.arraycopy(headerArr, i8 + 1, headerArr, i8 + 1 + i9, this.dynamicTableHeaderCount);
                this.nextDynamicTableIndex += i9;
            }
            return i9;
        }

        private void insertIntoDynamicTable(Header header) {
            int i7 = header.hpackSize;
            int i8 = this.maxDynamicTableByteCount;
            if (i7 > i8) {
                clearDynamicTable();
                return;
            }
            evictToRecoverBytes((this.dynamicTableByteCount + i7) - i8);
            int i9 = this.dynamicTableHeaderCount + 1;
            Header[] headerArr = this.dynamicTable;
            if (i9 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.nextDynamicTableIndex = this.dynamicTable.length - 1;
                this.dynamicTable = headerArr2;
            }
            int i10 = this.nextDynamicTableIndex;
            this.nextDynamicTableIndex = i10 - 1;
            this.dynamicTable[i10] = header;
            this.dynamicTableHeaderCount++;
            this.dynamicTableByteCount += i7;
        }

        int maxDynamicTableByteCount() {
            return this.maxDynamicTableByteCount;
        }

        void resizeHeaderTable(int i7) {
            this.headerTableSizeSetting = i7;
            int iMin = Math.min(i7, 16384);
            int i8 = this.maxDynamicTableByteCount;
            if (i8 == iMin) {
                return;
            }
            if (iMin < i8) {
                this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, iMin);
            }
            this.emitDynamicTableSizeUpdate = true;
            this.maxDynamicTableByteCount = iMin;
            adjustDynamicTableByteCount();
        }

        void writeByteString(i iVar) throws IOException {
            if (!this.useCompression || Huffman.get().encodedLength(iVar.T()) >= iVar.Q()) {
                writeInt(iVar.Q(), 127, 0);
                this.out.K(iVar);
                return;
            }
            f fVar = new f();
            Huffman.get().encode(iVar.T(), fVar.x());
            i iVarN = fVar.N();
            writeInt(iVarN.Q(), 127, 128);
            this.out.K(iVarN);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0070  */
        void writeHeaders(List<Header> list) throws IOException {
            int length;
            int length2;
            if (this.emitDynamicTableSizeUpdate) {
                int i7 = this.smallestHeaderTableSizeSetting;
                if (i7 < this.maxDynamicTableByteCount) {
                    writeInt(i7, 31, 32);
                }
                this.emitDynamicTableSizeUpdate = false;
                this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
                writeInt(this.maxDynamicTableByteCount, 31, 32);
            }
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                Header header = list.get(i8);
                i iVarS = header.name.S();
                i iVar = header.value;
                Integer num = (Integer) Hpack.NAME_TO_FIRST_INDEX.get(iVarS);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (length2 < 2 || length2 > 7) {
                        length = length2;
                        length2 = -1;
                    } else if (Hpack.STATIC_HEADER_TABLE[iIntValue].value.equals(iVar)) {
                        length = length2;
                    } else if (Hpack.STATIC_HEADER_TABLE[length2].value.equals(iVar)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int i9 = this.nextDynamicTableIndex;
                    while (true) {
                        i9++;
                        Header[] headerArr = this.dynamicTable;
                        if (i9 >= headerArr.length) {
                            break;
                        }
                        if (headerArr[i9].name.equals(iVarS)) {
                            if (this.dynamicTable[i9].value.equals(iVar)) {
                                length2 = Hpack.STATIC_HEADER_TABLE.length + (i9 - this.nextDynamicTableIndex);
                                break;
                            } else if (length == -1) {
                                length = (i9 - this.nextDynamicTableIndex) + Hpack.STATIC_HEADER_TABLE.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    writeInt(length2, 127, 128);
                } else if (length == -1) {
                    this.out.writeByte(64);
                    writeByteString(iVarS);
                    writeByteString(iVar);
                    insertIntoDynamicTable(header);
                } else if (!iVarS.R(Hpack.PSEUDO_PREFIX) || Header.TARGET_AUTHORITY.equals(iVarS)) {
                    writeInt(length, 63, 64);
                    writeByteString(iVar);
                    insertIntoDynamicTable(header);
                } else {
                    writeInt(length, 15, 0);
                    writeByteString(iVar);
                }
            }
        }

        void writeInt(int i7, int i8, int i9) throws IOException {
            if (i7 < i8) {
                this.out.writeByte(i7 | i9);
                return;
            }
            this.out.writeByte(i9 | i8);
            int i10 = i7 - i8;
            while (i10 >= 128) {
                this.out.writeByte(128 | (i10 & 127));
                i10 >>>= 7;
            }
            this.out.writeByte(i10);
        }

        Writer(int i7, boolean z6, f fVar) {
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            Header[] headerArr = new Header[8];
            this.dynamicTable = headerArr;
            this.nextDynamicTableIndex = headerArr.length - 1;
            this.headerTableSizeSetting = i7;
            this.maxDynamicTableByteCount = i7;
            this.useCompression = z6;
            this.out = fVar;
        }
    }

    static {
        Header header = new Header(Header.TARGET_AUTHORITY, "");
        i iVar = Header.TARGET_METHOD;
        Header header2 = new Header(iVar, "GET");
        Header header3 = new Header(iVar, "POST");
        i iVar2 = Header.TARGET_PATH;
        Header header4 = new Header(iVar2, "/");
        Header header5 = new Header(iVar2, "/index.html");
        i iVar3 = Header.TARGET_SCHEME;
        Header header6 = new Header(iVar3, "http");
        Header header7 = new Header(iVar3, "https");
        i iVar4 = Header.RESPONSE_STATUS;
        STATIC_HEADER_TABLE = new Header[]{header, header2, header3, header4, header5, header6, header7, new Header(iVar4, "200"), new Header(iVar4, "204"), new Header(iVar4, "206"), new Header(iVar4, "304"), new Header(iVar4, "400"), new Header(iVar4, "404"), new Header(iVar4, "500"), new Header("accept-charset", ""), new Header(GrpcUtil.CONTENT_ACCEPT_ENCODING, "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header(HttpHeaders.CACHE_CONTROL, ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header(HttpHeaders.CONTENT_LENGTH, ""), new Header("content-location", ""), new Header("content-range", ""), new Header(HttpHeaders.CONTENT_TYPE, ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header(TypedValues.TransitionType.S_FROM, ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header(HttpHeaders.IF_NONE_MATCH, ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header(HttpHeaders.LAST_MODIFIED, ""), new Header("link", ""), new Header(EasyDriveProp.LOC, ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header(HttpHeaders.USER_AGENT, ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        NAME_TO_FIRST_INDEX = nameToFirstIndex();
    }

    private Hpack() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static i checkLowercase(i iVar) throws IOException {
        int iQ = iVar.Q();
        for (int i7 = 0; i7 < iQ; i7++) {
            byte bR = iVar.r(i7);
            if (bR >= 65 && bR <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + iVar.U());
            }
        }
        return iVar;
    }

    private static Map<i, Integer> nameToFirstIndex() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(STATIC_HEADER_TABLE.length);
        int i7 = 0;
        while (true) {
            Header[] headerArr = STATIC_HEADER_TABLE;
            if (i7 >= headerArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(headerArr[i7].name)) {
                linkedHashMap.put(headerArr[i7].name, Integer.valueOf(i7));
            }
            i7++;
        }
    }
}
