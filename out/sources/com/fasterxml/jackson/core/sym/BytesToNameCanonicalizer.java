package com.fasterxml.jackson.core.sym;

import androidx.core.view.InputDeviceCompat;
import androidx.lifecycle.e;
import com.fasterxml.jackson.core.util.InternCache;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class BytesToNameCanonicalizer {
    protected static final int DEFAULT_TABLE_SIZE = 64;
    static final int INITIAL_COLLISION_LEN = 32;
    static final int LAST_VALID_BUCKET = 254;
    static final int MAX_COLL_CHAIN_FOR_REUSE = 63;
    static final int MAX_COLL_CHAIN_LENGTH = 255;
    static final int MAX_ENTRIES_FOR_REUSE = 6000;
    protected static final int MAX_TABLE_SIZE = 65536;
    static final int MIN_HASH_SIZE = 16;
    private static final int MULT = 33;
    private static final int MULT2 = 65599;
    private static final int MULT3 = 31;
    protected int _collCount;
    protected int _collEnd;
    protected Bucket[] _collList;
    private boolean _collListShared;
    protected int _count;
    private final int _hashSeed;
    protected final boolean _intern;
    protected int _longestCollisionList;
    protected int[] _mainHash;
    protected int _mainHashMask;
    private boolean _mainHashShared;
    protected Name[] _mainNames;
    private boolean _mainNamesShared;
    private transient boolean _needRehash;
    protected final BytesToNameCanonicalizer _parent;
    protected final AtomicReference<TableInfo> _tableInfo;

    private BytesToNameCanonicalizer(int i7, boolean z6, int i8) {
        this._parent = null;
        this._hashSeed = i8;
        this._intern = z6;
        int i9 = 16;
        if (i7 < 16) {
            i7 = i9;
        } else if (((i7 - 1) & i7) != 0) {
            while (i9 < i7) {
                i9 += i9;
            }
            i7 = i9;
        }
        this._tableInfo = new AtomicReference<>(initTableInfo(i7));
    }

    private void _addSymbol(int i7, Name name) {
        int iFindBestBucket;
        if (this._mainHashShared) {
            unshareMain();
        }
        if (this._needRehash) {
            rehash();
        }
        this._count++;
        int i8 = this._mainHashMask & i7;
        if (this._mainNames[i8] == null) {
            this._mainHash[i8] = i7 << 8;
            if (this._mainNamesShared) {
                unshareNames();
            }
            this._mainNames[i8] = name;
        } else {
            if (this._collListShared) {
                unshareCollision();
            }
            this._collCount++;
            int i9 = this._mainHash[i8];
            int i10 = i9 & 255;
            if (i10 == 0) {
                iFindBestBucket = this._collEnd;
                if (iFindBestBucket <= LAST_VALID_BUCKET) {
                    this._collEnd = iFindBestBucket + 1;
                    if (iFindBestBucket >= this._collList.length) {
                        expandCollision();
                    }
                } else {
                    iFindBestBucket = findBestBucket();
                }
                this._mainHash[i8] = (i9 & InputDeviceCompat.SOURCE_ANY) | (iFindBestBucket + 1);
            } else {
                iFindBestBucket = i10 - 1;
            }
            Bucket bucket = new Bucket(name, this._collList[iFindBestBucket]);
            this._collList[iFindBestBucket] = bucket;
            int iMax = Math.max(bucket.length(), this._longestCollisionList);
            this._longestCollisionList = iMax;
            if (iMax > 255) {
                reportTooManyCollisions(255);
            }
        }
        int length = this._mainHash.length;
        int i11 = this._count;
        if (i11 > (length >> 1)) {
            int i12 = length >> 2;
            if (i11 > length - i12) {
                this._needRehash = true;
            } else if (this._collCount >= i12) {
                this._needRehash = true;
            }
        }
    }

    protected static int[] calcQuads(byte[] bArr) {
        int length = bArr.length;
        int[] iArr = new int[(length + 3) / 4];
        int i7 = 0;
        while (i7 < length) {
            int i8 = bArr[i7] & 255;
            int i9 = i7 + 1;
            if (i9 < length) {
                i8 = (i8 << 8) | (bArr[i9] & 255);
                i9 = i7 + 2;
                if (i9 < length) {
                    i8 = (i8 << 8) | (bArr[i9] & 255);
                    i9 = i7 + 3;
                    if (i9 < length) {
                        i8 = (bArr[i9] & 255) | (i8 << 8);
                    }
                }
            }
            iArr[i9 >> 2] = i8;
            i7 = i9 + 1;
        }
        return iArr;
    }

    private static Name constructName(int i7, String str, int i8, int i9) {
        return i9 == 0 ? new Name1(str, i7, i8) : new Name2(str, i7, i8, i9);
    }

    public static BytesToNameCanonicalizer createRoot() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return createRoot((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    private void expandCollision() {
        Bucket[] bucketArr = this._collList;
        int length = bucketArr.length;
        Bucket[] bucketArr2 = new Bucket[length + length];
        this._collList = bucketArr2;
        System.arraycopy(bucketArr, 0, bucketArr2, 0, length);
    }

    private int findBestBucket() {
        Bucket[] bucketArr = this._collList;
        int i7 = this._collEnd;
        int i8 = Integer.MAX_VALUE;
        int i9 = -1;
        for (int i10 = 0; i10 < i7; i10++) {
            int length = bucketArr[i10].length();
            if (length < i8) {
                if (length == 1) {
                    return i10;
                }
                i9 = i10;
                i8 = length;
            }
        }
        return i9;
    }

    public static Name getEmptyName() {
        return Name1.getEmptyName();
    }

    private TableInfo initTableInfo(int i7) {
        return new TableInfo(0, i7 - 1, new int[i7], new Name[i7], null, 0, 0, 0);
    }

    private void mergeChild(TableInfo tableInfo) {
        int i7 = tableInfo.count;
        TableInfo tableInfo2 = this._tableInfo.get();
        if (i7 <= tableInfo2.count) {
            return;
        }
        if (i7 > 6000 || tableInfo.longestCollisionList > 63) {
            tableInfo = initTableInfo(64);
        }
        e.a(this._tableInfo, tableInfo2, tableInfo);
    }

    private void nukeSymbols() {
        this._count = 0;
        this._longestCollisionList = 0;
        Arrays.fill(this._mainHash, 0);
        Arrays.fill(this._mainNames, (Object) null);
        Arrays.fill(this._collList, (Object) null);
        this._collCount = 0;
        this._collEnd = 0;
    }

    private void rehash() {
        int iFindBestBucket;
        this._needRehash = false;
        this._mainNamesShared = false;
        int length = this._mainHash.length;
        int i7 = length + length;
        if (i7 > 65536) {
            nukeSymbols();
            return;
        }
        this._mainHash = new int[i7];
        this._mainHashMask = i7 - 1;
        Name[] nameArr = this._mainNames;
        this._mainNames = new Name[i7];
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            Name name = nameArr[i9];
            if (name != null) {
                i8++;
                int iHashCode = name.hashCode();
                int i10 = this._mainHashMask & iHashCode;
                this._mainNames[i10] = name;
                this._mainHash[i10] = iHashCode << 8;
            }
        }
        int i11 = this._collEnd;
        if (i11 == 0) {
            this._longestCollisionList = 0;
            return;
        }
        this._collCount = 0;
        this._collEnd = 0;
        this._collListShared = false;
        Bucket[] bucketArr = this._collList;
        this._collList = new Bucket[bucketArr.length];
        int iMax = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            for (Bucket bucket = bucketArr[i12]; bucket != null; bucket = bucket._next) {
                i8++;
                Name name2 = bucket._name;
                int iHashCode2 = name2.hashCode();
                int i13 = this._mainHashMask & iHashCode2;
                int[] iArr = this._mainHash;
                int i14 = iArr[i13];
                Name[] nameArr2 = this._mainNames;
                if (nameArr2[i13] == null) {
                    iArr[i13] = iHashCode2 << 8;
                    nameArr2[i13] = name2;
                } else {
                    this._collCount++;
                    int i15 = i14 & 255;
                    if (i15 == 0) {
                        iFindBestBucket = this._collEnd;
                        if (iFindBestBucket <= LAST_VALID_BUCKET) {
                            this._collEnd = iFindBestBucket + 1;
                            if (iFindBestBucket >= this._collList.length) {
                                expandCollision();
                            }
                        } else {
                            iFindBestBucket = findBestBucket();
                        }
                        this._mainHash[i13] = (i14 & InputDeviceCompat.SOURCE_ANY) | (iFindBestBucket + 1);
                    } else {
                        iFindBestBucket = i15 - 1;
                    }
                    Bucket bucket2 = new Bucket(name2, this._collList[iFindBestBucket]);
                    this._collList[iFindBestBucket] = bucket2;
                    iMax = Math.max(iMax, bucket2.length());
                }
            }
        }
        this._longestCollisionList = iMax;
        if (i8 == this._count) {
            return;
        }
        throw new RuntimeException("Internal error: count after rehash " + i8 + "; should be " + this._count);
    }

    private void unshareCollision() {
        Bucket[] bucketArr = this._collList;
        if (bucketArr == null) {
            this._collList = new Bucket[32];
        } else {
            int length = bucketArr.length;
            Bucket[] bucketArr2 = new Bucket[length];
            this._collList = bucketArr2;
            System.arraycopy(bucketArr, 0, bucketArr2, 0, length);
        }
        this._collListShared = false;
    }

    private void unshareMain() {
        int[] iArr = this._mainHash;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        this._mainHash = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, length);
        this._mainHashShared = false;
    }

    private void unshareNames() {
        Name[] nameArr = this._mainNames;
        int length = nameArr.length;
        Name[] nameArr2 = new Name[length];
        this._mainNames = nameArr2;
        System.arraycopy(nameArr, 0, nameArr2, 0, length);
        this._mainNamesShared = false;
    }

    public Name addName(String str, int i7, int i8) {
        if (this._intern) {
            str = InternCache.instance.intern(str);
        }
        int iCalcHash = i8 == 0 ? calcHash(i7) : calcHash(i7, i8);
        Name nameConstructName = constructName(iCalcHash, str, i7, i8);
        _addSymbol(iCalcHash, nameConstructName);
        return nameConstructName;
    }

    public int bucketCount() {
        return this._mainHash.length;
    }

    public int calcHash(int i7) {
        int i8 = i7 ^ this._hashSeed;
        int i9 = i8 + (i8 >>> 15);
        return i9 ^ (i9 >>> 9);
    }

    public int collisionCount() {
        return this._collCount;
    }

    public Name findName(int i7) {
        int iCalcHash = calcHash(i7);
        int i8 = this._mainHashMask & iCalcHash;
        int i9 = this._mainHash[i8];
        if ((((i9 >> 8) ^ iCalcHash) << 8) == 0) {
            Name name = this._mainNames[i8];
            if (name == null) {
                return null;
            }
            if (name.equals(i7)) {
                return name;
            }
        } else if (i9 == 0) {
            return null;
        }
        int i10 = i9 & 255;
        if (i10 > 0) {
            Bucket bucket = this._collList[i10 - 1];
            if (bucket != null) {
                return bucket.find(iCalcHash, i7, 0);
            }
        }
        return null;
    }

    public int hashSeed() {
        return this._hashSeed;
    }

    public BytesToNameCanonicalizer makeChild(boolean z6, boolean z7) {
        return new BytesToNameCanonicalizer(this, z7, this._hashSeed, this._tableInfo.get());
    }

    public int maxCollisionLength() {
        return this._longestCollisionList;
    }

    public boolean maybeDirty() {
        return !this._mainHashShared;
    }

    public void release() {
        if (this._parent == null || !maybeDirty()) {
            return;
        }
        this._parent.mergeChild(new TableInfo(this));
        this._mainHashShared = true;
        this._mainNamesShared = true;
        this._collListShared = true;
    }

    protected void reportTooManyCollisions(int i7) {
        throw new IllegalStateException("Longest collision chain in symbol table (of size " + this._count + ") now exceeds maximum, " + i7 + " -- suspect a DoS attack based on hash collisions");
    }

    public int size() {
        AtomicReference<TableInfo> atomicReference = this._tableInfo;
        return atomicReference != null ? atomicReference.get().count : this._count;
    }

    public int calcHash(int i7, int i8) {
        int i9 = ((i7 ^ (i7 >>> 15)) + (i8 * 33)) ^ this._hashSeed;
        return i9 + (i9 >>> 7);
    }

    private static Name constructName(int i7, String str, int[] iArr, int i8) {
        if (i8 < 4) {
            if (i8 == 1) {
                return new Name1(str, i7, iArr[0]);
            }
            if (i8 == 2) {
                return new Name2(str, i7, iArr[0], iArr[1]);
            }
            if (i8 == 3) {
                return new Name3(str, i7, iArr[0], iArr[1], iArr[2]);
            }
        }
        int[] iArr2 = new int[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            iArr2[i9] = iArr[i9];
        }
        return new NameN(str, i7, iArr2, i8);
    }

    protected static BytesToNameCanonicalizer createRoot(int i7) {
        return new BytesToNameCanonicalizer(64, true, i7);
    }

    public int calcHash(int[] iArr, int i7) {
        if (i7 >= 3) {
            int i8 = iArr[0] ^ this._hashSeed;
            int i9 = (((i8 + (i8 >>> 9)) * 33) + iArr[1]) * MULT2;
            int i10 = (i9 + (i9 >>> 15)) ^ iArr[2];
            int i11 = i10 + (i10 >>> 17);
            for (int i12 = 3; i12 < i7; i12++) {
                int i13 = (i11 * 31) ^ iArr[i12];
                int i14 = i13 + (i13 >>> 3);
                i11 = i14 ^ (i14 << 7);
            }
            int i15 = i11 + (i11 >>> 15);
            return (i15 << 9) ^ i15;
        }
        throw new IllegalArgumentException();
    }

    private BytesToNameCanonicalizer(BytesToNameCanonicalizer bytesToNameCanonicalizer, boolean z6, int i7, TableInfo tableInfo) {
        this._parent = bytesToNameCanonicalizer;
        this._hashSeed = i7;
        this._intern = z6;
        this._tableInfo = null;
        this._count = tableInfo.count;
        this._mainHashMask = tableInfo.mainHashMask;
        this._mainHash = tableInfo.mainHash;
        this._mainNames = tableInfo.mainNames;
        this._collList = tableInfo.collList;
        this._collCount = tableInfo.collCount;
        this._collEnd = tableInfo.collEnd;
        this._longestCollisionList = tableInfo.longestCollisionList;
        this._needRehash = false;
        this._mainHashShared = true;
        this._mainNamesShared = true;
        this._collListShared = true;
    }

    public Name addName(String str, int[] iArr, int i7) {
        int iCalcHash;
        if (this._intern) {
            str = InternCache.instance.intern(str);
        }
        if (i7 < 3) {
            iCalcHash = i7 == 1 ? calcHash(iArr[0]) : calcHash(iArr[0], iArr[1]);
        } else {
            iCalcHash = calcHash(iArr, i7);
        }
        Name nameConstructName = constructName(iCalcHash, str, iArr, i7);
        _addSymbol(iCalcHash, nameConstructName);
        return nameConstructName;
    }

    static final class Bucket {
        private final int _length;
        protected final Name _name;
        protected final Bucket _next;

        Bucket(Name name, Bucket bucket) {
            this._name = name;
            this._next = bucket;
            this._length = bucket != null ? 1 + bucket._length : 1;
        }

        public Name find(int i7, int i8, int i9) {
            if (this._name.hashCode() == i7 && this._name.equals(i8, i9)) {
                return this._name;
            }
            for (Bucket bucket = this._next; bucket != null; bucket = bucket._next) {
                Name name = bucket._name;
                if (name.hashCode() == i7 && name.equals(i8, i9)) {
                    return name;
                }
            }
            return null;
        }

        public int length() {
            return this._length;
        }

        public Name find(int i7, int[] iArr, int i8) {
            if (this._name.hashCode() == i7 && this._name.equals(iArr, i8)) {
                return this._name;
            }
            for (Bucket bucket = this._next; bucket != null; bucket = bucket._next) {
                Name name = bucket._name;
                if (name.hashCode() == i7 && name.equals(iArr, i8)) {
                    return name;
                }
            }
            return null;
        }
    }

    public Name findName(int i7, int i8) {
        int iCalcHash = i8 == 0 ? calcHash(i7) : calcHash(i7, i8);
        int i9 = this._mainHashMask & iCalcHash;
        int i10 = this._mainHash[i9];
        if ((((i10 >> 8) ^ iCalcHash) << 8) == 0) {
            Name name = this._mainNames[i9];
            if (name == null) {
                return null;
            }
            if (name.equals(i7, i8)) {
                return name;
            }
        } else if (i10 == 0) {
            return null;
        }
        int i11 = i10 & 255;
        if (i11 > 0) {
            Bucket bucket = this._collList[i11 - 1];
            if (bucket != null) {
                return bucket.find(iCalcHash, i7, i8);
            }
        }
        return null;
    }

    private static final class TableInfo {
        public final int collCount;
        public final int collEnd;
        public final Bucket[] collList;
        public final int count;
        public final int longestCollisionList;
        public final int[] mainHash;
        public final int mainHashMask;
        public final Name[] mainNames;

        public TableInfo(int i7, int i8, int[] iArr, Name[] nameArr, Bucket[] bucketArr, int i9, int i10, int i11) {
            this.count = i7;
            this.mainHashMask = i8;
            this.mainHash = iArr;
            this.mainNames = nameArr;
            this.collList = bucketArr;
            this.collCount = i9;
            this.collEnd = i10;
            this.longestCollisionList = i11;
        }

        public TableInfo(BytesToNameCanonicalizer bytesToNameCanonicalizer) {
            this.count = bytesToNameCanonicalizer._count;
            this.mainHashMask = bytesToNameCanonicalizer._mainHashMask;
            this.mainHash = bytesToNameCanonicalizer._mainHash;
            this.mainNames = bytesToNameCanonicalizer._mainNames;
            this.collList = bytesToNameCanonicalizer._collList;
            this.collCount = bytesToNameCanonicalizer._collCount;
            this.collEnd = bytesToNameCanonicalizer._collEnd;
            this.longestCollisionList = bytesToNameCanonicalizer._longestCollisionList;
        }
    }

    public Name findName(int[] iArr, int i7) {
        if (i7 < 3) {
            return findName(iArr[0], i7 >= 2 ? iArr[1] : 0);
        }
        int iCalcHash = calcHash(iArr, i7);
        int i8 = this._mainHashMask & iCalcHash;
        int i9 = this._mainHash[i8];
        if ((((i9 >> 8) ^ iCalcHash) << 8) == 0) {
            Name name = this._mainNames[i8];
            if (name == null || name.equals(iArr, i7)) {
                return name;
            }
        } else if (i9 == 0) {
            return null;
        }
        int i10 = i9 & 255;
        if (i10 > 0) {
            Bucket bucket = this._collList[i10 - 1];
            if (bucket != null) {
                return bucket.find(iCalcHash, iArr, i7);
            }
        }
        return null;
    }
}
