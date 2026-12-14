package io.grpc;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Charsets;
import com.google.common.base.Preconditions;
import com.google.common.io.BaseEncoding;
import com.google.common.io.ByteStreams;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;
import javax.annotation.concurrent.NotThreadSafe;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public final class Metadata {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String BINARY_HEADER_SUFFIX = "-bin";
    private Object[] namesAndValues;
    private int size;
    public static final BinaryMarshaller<byte[]> BINARY_BYTE_MARSHALLER = new BinaryMarshaller<byte[]>() { // from class: io.grpc.Metadata.1
        @Override // io.grpc.Metadata.BinaryMarshaller
        public byte[] parseBytes(byte[] bArr) {
            return bArr;
        }

        @Override // io.grpc.Metadata.BinaryMarshaller
        public byte[] toBytes(byte[] bArr) {
            return bArr;
        }
    };
    public static final AsciiMarshaller<String> ASCII_STRING_MARSHALLER = new AsciiMarshaller<String>() { // from class: io.grpc.Metadata.2
        @Override // io.grpc.Metadata.AsciiMarshaller
        public String parseAsciiString(String str) {
            return str;
        }

        @Override // io.grpc.Metadata.AsciiMarshaller
        public String toAsciiString(String str) {
            return str;
        }
    };
    static final BaseEncoding BASE64_ENCODING_OMIT_PADDING = BaseEncoding.base64().omitPadding();

    private static class AsciiKey<T> extends Key<T> {
        private final AsciiMarshaller<T> marshaller;

        @Override // io.grpc.Metadata.Key
        T parseBytes(byte[] bArr) {
            return this.marshaller.parseAsciiString(new String(bArr, Charsets.US_ASCII));
        }

        @Override // io.grpc.Metadata.Key
        byte[] toBytes(T t6) {
            return this.marshaller.toAsciiString(t6).getBytes(Charsets.US_ASCII);
        }

        private AsciiKey(String str, boolean z6, AsciiMarshaller<T> asciiMarshaller) {
            super(str, z6, asciiMarshaller);
            Preconditions.checkArgument(!str.endsWith(Metadata.BINARY_HEADER_SUFFIX), "ASCII header is named %s.  Only binary headers may end with %s", str, Metadata.BINARY_HEADER_SUFFIX);
            this.marshaller = (AsciiMarshaller) Preconditions.checkNotNull(asciiMarshaller, "marshaller");
        }
    }

    public interface AsciiMarshaller<T> {
        T parseAsciiString(String str);

        String toAsciiString(T t6);
    }

    private static class BinaryKey<T> extends Key<T> {
        private final BinaryMarshaller<T> marshaller;

        @Override // io.grpc.Metadata.Key
        T parseBytes(byte[] bArr) {
            return this.marshaller.parseBytes(bArr);
        }

        @Override // io.grpc.Metadata.Key
        byte[] toBytes(T t6) {
            return this.marshaller.toBytes(t6);
        }

        private BinaryKey(String str, BinaryMarshaller<T> binaryMarshaller) {
            super(str, false, binaryMarshaller);
            Preconditions.checkArgument(str.endsWith(Metadata.BINARY_HEADER_SUFFIX), "Binary header is named %s. It must end with %s", str, Metadata.BINARY_HEADER_SUFFIX);
            Preconditions.checkArgument(str.length() > 4, "empty key name");
            this.marshaller = (BinaryMarshaller) Preconditions.checkNotNull(binaryMarshaller, "marshaller is null");
        }
    }

    public interface BinaryMarshaller<T> {
        T parseBytes(byte[] bArr);

        byte[] toBytes(T t6);
    }

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/6575")
    public interface BinaryStreamMarshaller<T> {
        T parseStream(InputStream inputStream);

        InputStream toStream(T t6);
    }

    private final class IterableAt<T> implements Iterable<T> {
        private final Key<T> key;
        private int startIdx;

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new Iterator<T>() { // from class: io.grpc.Metadata.IterableAt.1
                private boolean hasNext = true;
                private int idx;

                {
                    this.idx = IterableAt.this.startIdx;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    if (this.hasNext) {
                        return true;
                    }
                    while (this.idx < Metadata.this.size) {
                        IterableAt iterableAt = IterableAt.this;
                        if (Metadata.this.bytesEqual(iterableAt.key.asciiName(), Metadata.this.name(this.idx))) {
                            this.hasNext = true;
                            return true;
                        }
                        this.idx++;
                    }
                    return false;
                }

                @Override // java.util.Iterator
                public T next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    this.hasNext = false;
                    IterableAt iterableAt = IterableAt.this;
                    Metadata metadata = Metadata.this;
                    int i7 = this.idx;
                    this.idx = i7 + 1;
                    return (T) metadata.valueAsT(i7, iterableAt.key);
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException();
                }
            };
        }

        private IterableAt(Key<T> key, int i7) {
            this.key = key;
            this.startIdx = i7;
        }
    }

    @Immutable
    public static abstract class Key<T> {
        private static final BitSet VALID_T_CHARS = generateValidTChars();
        private final Object marshaller;
        private final String name;
        private final byte[] nameBytes;
        private final String originalName;

        private static BitSet generateValidTChars() {
            BitSet bitSet = new BitSet(127);
            bitSet.set(45);
            bitSet.set(95);
            bitSet.set(46);
            for (char c7 = '0'; c7 <= '9'; c7 = (char) (c7 + 1)) {
                bitSet.set(c7);
            }
            for (char c8 = 'a'; c8 <= 'z'; c8 = (char) (c8 + 1)) {
                bitSet.set(c8);
            }
            return bitSet;
        }

        public static <T> Key<T> of(String str, BinaryMarshaller<T> binaryMarshaller) {
            return new BinaryKey(str, binaryMarshaller);
        }

        private static String validateName(String str, boolean z6) {
            Preconditions.checkNotNull(str, "name");
            Preconditions.checkArgument(!str.isEmpty(), "token must have at least 1 tchar");
            for (int i7 = 0; i7 < str.length(); i7++) {
                char cCharAt = str.charAt(i7);
                if (!z6 || cCharAt != ':' || i7 != 0) {
                    Preconditions.checkArgument(VALID_T_CHARS.get(cCharAt), "Invalid character '%s' in key name '%s'", cCharAt, (Object) str);
                }
            }
            return str;
        }

        @VisibleForTesting
        byte[] asciiName() {
            return this.nameBytes;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.name.equals(((Key) obj).name);
        }

        @Nullable
        final <M> M getMarshaller(Class<M> cls) {
            if (cls.isInstance(this.marshaller)) {
                return cls.cast(this.marshaller);
            }
            return null;
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        public final String name() {
            return this.name;
        }

        public final String originalName() {
            return this.originalName;
        }

        abstract T parseBytes(byte[] bArr);

        boolean serializesToStreams() {
            return false;
        }

        abstract byte[] toBytes(T t6);

        public String toString() {
            return "Key{name='" + this.name + "'}";
        }

        private Key(String str, boolean z6, Object obj) {
            String str2 = (String) Preconditions.checkNotNull(str, "name");
            this.originalName = str2;
            String strValidateName = validateName(str2.toLowerCase(Locale.ROOT), z6);
            this.name = strValidateName;
            this.nameBytes = strValidateName.getBytes(Charsets.US_ASCII);
            this.marshaller = obj;
        }

        @ExperimentalApi("https://github.com/grpc/grpc-java/issues/6575")
        public static <T> Key<T> of(String str, BinaryStreamMarshaller<T> binaryStreamMarshaller) {
            return new LazyStreamBinaryKey(str, binaryStreamMarshaller);
        }

        public static <T> Key<T> of(String str, AsciiMarshaller<T> asciiMarshaller) {
            return of(str, false, (AsciiMarshaller) asciiMarshaller);
        }

        static <T> Key<T> of(String str, boolean z6, AsciiMarshaller<T> asciiMarshaller) {
            return new AsciiKey(str, z6, asciiMarshaller);
        }

        static <T> Key<T> of(String str, boolean z6, TrustedAsciiMarshaller<T> trustedAsciiMarshaller) {
            return new TrustedAsciiKey(str, z6, trustedAsciiMarshaller);
        }
    }

    private static class LazyStreamBinaryKey<T> extends Key<T> {
        private final BinaryStreamMarshaller<T> marshaller;

        @Override // io.grpc.Metadata.Key
        T parseBytes(byte[] bArr) {
            return this.marshaller.parseStream(new ByteArrayInputStream(bArr));
        }

        @Override // io.grpc.Metadata.Key
        boolean serializesToStreams() {
            return true;
        }

        @Override // io.grpc.Metadata.Key
        byte[] toBytes(T t6) {
            return Metadata.streamToBytes(this.marshaller.toStream(t6));
        }

        private LazyStreamBinaryKey(String str, BinaryStreamMarshaller<T> binaryStreamMarshaller) {
            super(str, false, binaryStreamMarshaller);
            Preconditions.checkArgument(str.endsWith(Metadata.BINARY_HEADER_SUFFIX), "Binary header is named %s. It must end with %s", str, Metadata.BINARY_HEADER_SUFFIX);
            Preconditions.checkArgument(str.length() > 4, "empty key name");
            this.marshaller = (BinaryStreamMarshaller) Preconditions.checkNotNull(binaryStreamMarshaller, "marshaller is null");
        }
    }

    static final class LazyValue<T> {
        private final BinaryStreamMarshaller<T> marshaller;
        private volatile byte[] serialized;
        private final T value;

        LazyValue(BinaryStreamMarshaller<T> binaryStreamMarshaller, T t6) {
            this.marshaller = binaryStreamMarshaller;
            this.value = t6;
        }

        static <T> LazyValue<T> create(Key<T> key, T t6) {
            return new LazyValue<>((BinaryStreamMarshaller) Preconditions.checkNotNull(getBinaryStreamMarshaller(key)), t6);
        }

        @Nullable
        private static <T> BinaryStreamMarshaller<T> getBinaryStreamMarshaller(Key<T> key) {
            return (BinaryStreamMarshaller) key.getMarshaller(BinaryStreamMarshaller.class);
        }

        byte[] toBytes() {
            if (this.serialized == null) {
                synchronized (this) {
                    try {
                        if (this.serialized == null) {
                            this.serialized = Metadata.streamToBytes(toStream());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.serialized;
        }

        <T2> T2 toObject(Key<T2> key) {
            BinaryStreamMarshaller binaryStreamMarshaller;
            return (!key.serializesToStreams() || (binaryStreamMarshaller = getBinaryStreamMarshaller(key)) == null) ? key.parseBytes(toBytes()) : (T2) binaryStreamMarshaller.parseStream(toStream());
        }

        InputStream toStream() {
            return this.marshaller.toStream(this.value);
        }
    }

    private static final class TrustedAsciiKey<T> extends Key<T> {
        private final TrustedAsciiMarshaller<T> marshaller;

        @Override // io.grpc.Metadata.Key
        T parseBytes(byte[] bArr) {
            return this.marshaller.parseAsciiString(bArr);
        }

        @Override // io.grpc.Metadata.Key
        byte[] toBytes(T t6) {
            return this.marshaller.toAsciiString(t6);
        }

        private TrustedAsciiKey(String str, boolean z6, TrustedAsciiMarshaller<T> trustedAsciiMarshaller) {
            super(str, z6, trustedAsciiMarshaller);
            Preconditions.checkArgument(!str.endsWith(Metadata.BINARY_HEADER_SUFFIX), "ASCII header is named %s.  Only binary headers may end with %s", str, Metadata.BINARY_HEADER_SUFFIX);
            this.marshaller = (TrustedAsciiMarshaller) Preconditions.checkNotNull(trustedAsciiMarshaller, "marshaller");
        }
    }

    @Immutable
    interface TrustedAsciiMarshaller<T> {
        T parseAsciiString(byte[] bArr);

        byte[] toAsciiString(T t6);
    }

    Metadata(byte[]... bArr) {
        this(bArr.length / 2, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bytesEqual(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    private int cap() {
        Object[] objArr = this.namesAndValues;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    private void expand(int i7) {
        Object[] objArr = new Object[i7];
        if (!isEmpty()) {
            System.arraycopy(this.namesAndValues, 0, objArr, 0, len());
        }
        this.namesAndValues = objArr;
    }

    private boolean isEmpty() {
        return this.size == 0;
    }

    private int len() {
        return this.size * 2;
    }

    private void maybeExpand() {
        if (len() == 0 || len() == cap()) {
            expand(Math.max(len() * 2, 8));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] name(int i7) {
        return (byte[]) this.namesAndValues[i7 * 2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] streamToBytes(InputStream inputStream) {
        try {
            return ByteStreams.toByteArray(inputStream);
        } catch (IOException e7) {
            throw new RuntimeException("failure reading serialized stream", e7);
        }
    }

    private Object value(int i7) {
        return this.namesAndValues[(i7 * 2) + 1];
    }

    private byte[] valueAsBytes(int i7) {
        Object objValue = value(i7);
        return objValue instanceof byte[] ? (byte[]) objValue : ((LazyValue) objValue).toBytes();
    }

    private Object valueAsBytesOrStream(int i7) {
        Object objValue = value(i7);
        return objValue instanceof byte[] ? objValue : ((LazyValue) objValue).toStream();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> T valueAsT(int i7, Key<T> key) {
        Object objValue = value(i7);
        return objValue instanceof byte[] ? key.parseBytes((byte[]) objValue) : (T) ((LazyValue) objValue).toObject(key);
    }

    public boolean containsKey(Key<?> key) {
        for (int i7 = 0; i7 < this.size; i7++) {
            if (bytesEqual(key.asciiName(), name(i7))) {
                return true;
            }
        }
        return false;
    }

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4691")
    public <T> void discardAll(Key<T> key) {
        if (isEmpty()) {
            return;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.size; i8++) {
            if (!bytesEqual(key.asciiName(), name(i8))) {
                name(i7, name(i8));
                value(i7, value(i8));
                i7++;
            }
        }
        Arrays.fill(this.namesAndValues, i7 * 2, len(), (Object) null);
        this.size = i7;
    }

    @Nullable
    public <T> T get(Key<T> key) {
        for (int i7 = this.size - 1; i7 >= 0; i7--) {
            if (bytesEqual(key.asciiName(), name(i7))) {
                return (T) valueAsT(i7, key);
            }
        }
        return null;
    }

    @Nullable
    public <T> Iterable<T> getAll(Key<T> key) {
        int i7 = 0;
        while (true) {
            if (i7 >= this.size) {
                return null;
            }
            if (bytesEqual(key.asciiName(), name(i7))) {
                return new IterableAt(key, i7);
            }
            i7++;
        }
    }

    int headerCount() {
        return this.size;
    }

    public Set<String> keys() {
        if (isEmpty()) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(this.size);
        for (int i7 = 0; i7 < this.size; i7++) {
            hashSet.add(new String(name(i7), 0));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public void merge(Metadata metadata) {
        if (metadata.isEmpty()) {
            return;
        }
        int iCap = cap() - len();
        if (isEmpty() || iCap < metadata.len()) {
            expand(len() + metadata.len());
        }
        System.arraycopy(metadata.namesAndValues, 0, this.namesAndValues, len(), metadata.len());
        this.size += metadata.size;
    }

    public <T> void put(Key<T> key, T t6) {
        Preconditions.checkNotNull(key, "key");
        Preconditions.checkNotNull(t6, EasyDriveProp.VALUE);
        maybeExpand();
        name(this.size, key.asciiName());
        if (key.serializesToStreams()) {
            value(this.size, LazyValue.create(key, t6));
        } else {
            value(this.size, key.toBytes(t6));
        }
        this.size++;
    }

    public <T> boolean remove(Key<T> key, T t6) {
        Preconditions.checkNotNull(key, "key");
        Preconditions.checkNotNull(t6, EasyDriveProp.VALUE);
        for (int i7 = 0; i7 < this.size; i7++) {
            if (bytesEqual(key.asciiName(), name(i7)) && t6.equals(valueAsT(i7, key))) {
                int i8 = i7 * 2;
                int i9 = (i7 + 1) * 2;
                int iLen = len() - i9;
                Object[] objArr = this.namesAndValues;
                System.arraycopy(objArr, i9, objArr, i8, iLen);
                int i10 = this.size - 1;
                this.size = i10;
                name(i10, null);
                value(this.size, (byte[]) null);
                return true;
            }
        }
        return false;
    }

    public <T> Iterable<T> removeAll(Key<T> key) {
        if (isEmpty()) {
            return null;
        }
        int i7 = 0;
        ArrayList arrayList = null;
        for (int i8 = 0; i8 < this.size; i8++) {
            if (bytesEqual(key.asciiName(), name(i8))) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(valueAsT(i8, key));
            } else {
                name(i7, name(i8));
                value(i7, value(i8));
                i7++;
            }
        }
        Arrays.fill(this.namesAndValues, i7 * 2, len(), (Object) null);
        this.size = i7;
        return arrayList;
    }

    @Nullable
    byte[][] serialize() {
        byte[][] bArr = new byte[len()][];
        Object[] objArr = this.namesAndValues;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, len());
        } else {
            for (int i7 = 0; i7 < this.size; i7++) {
                int i8 = i7 * 2;
                bArr[i8] = name(i7);
                bArr[i8 + 1] = valueAsBytes(i7);
            }
        }
        return bArr;
    }

    @Nullable
    Object[] serializePartial() {
        Object[] objArr = new Object[len()];
        for (int i7 = 0; i7 < this.size; i7++) {
            int i8 = i7 * 2;
            objArr[i8] = name(i7);
            objArr[i8 + 1] = valueAsBytesOrStream(i7);
        }
        return objArr;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i7 = 0; i7 < this.size; i7++) {
            if (i7 != 0) {
                sb.append(',');
            }
            byte[] bArrName = name(i7);
            Charset charset = Charsets.US_ASCII;
            String str = new String(bArrName, charset);
            sb.append(str);
            sb.append('=');
            if (str.endsWith(BINARY_HEADER_SUFFIX)) {
                sb.append(BASE64_ENCODING_OMIT_PADDING.encode(valueAsBytes(i7)));
            } else {
                sb.append(new String(valueAsBytes(i7), charset));
            }
        }
        sb.append(')');
        return sb.toString();
    }

    Metadata(int i7, byte[]... bArr) {
        this(i7, (Object[]) bArr);
    }

    private void name(int i7, byte[] bArr) {
        this.namesAndValues[i7 * 2] = bArr;
    }

    private void value(int i7, byte[] bArr) {
        this.namesAndValues[(i7 * 2) + 1] = bArr;
    }

    Metadata(int i7, Object[] objArr) {
        this.size = i7;
        this.namesAndValues = objArr;
    }

    private void value(int i7, Object obj) {
        if (this.namesAndValues instanceof byte[][]) {
            expand(cap());
        }
        this.namesAndValues[(i7 * 2) + 1] = obj;
    }

    public Metadata() {
    }

    public void merge(Metadata metadata, Set<Key<?>> set) {
        Preconditions.checkNotNull(metadata, "other");
        HashMap map = new HashMap(set.size());
        for (Key<?> key : set) {
            map.put(ByteBuffer.wrap(key.asciiName()), key);
        }
        for (int i7 = 0; i7 < metadata.size; i7++) {
            if (map.containsKey(ByteBuffer.wrap(metadata.name(i7)))) {
                maybeExpand();
                name(this.size, metadata.name(i7));
                value(this.size, metadata.value(i7));
                this.size++;
            }
        }
    }
}
