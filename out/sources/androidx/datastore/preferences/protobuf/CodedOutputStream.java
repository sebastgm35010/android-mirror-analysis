package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes.dex */
public abstract class CodedOutputStream extends ByteOutput {
    public static final int DEFAULT_BUFFER_SIZE = 4096;

    @Deprecated
    public static final int LITTLE_ENDIAN_32_SIZE = 4;
    private boolean serializationDeterministic;
    CodedOutputStreamWriter wrapper;
    private static final Logger logger = Logger.getLogger(CodedOutputStream.class.getName());
    private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS = UnsafeUtil.hasUnsafeArrayOperations();

    private static abstract class AbstractBufferedEncoder extends CodedOutputStream {
        final byte[] buffer;
        final int limit;
        int position;
        int totalBytesWritten;

        AbstractBufferedEncoder(int i7) {
            super();
            if (i7 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i7, 20)];
            this.buffer = bArr;
            this.limit = bArr.length;
        }

        final void buffer(byte b7) {
            byte[] bArr = this.buffer;
            int i7 = this.position;
            this.position = i7 + 1;
            bArr[i7] = b7;
            this.totalBytesWritten++;
        }

        final void bufferFixed32NoTag(int i7) {
            byte[] bArr = this.buffer;
            int i8 = this.position;
            bArr[i8] = (byte) (i7 & 255);
            bArr[i8 + 1] = (byte) ((i7 >> 8) & 255);
            bArr[i8 + 2] = (byte) ((i7 >> 16) & 255);
            this.position = i8 + 4;
            bArr[i8 + 3] = (byte) ((i7 >> 24) & 255);
            this.totalBytesWritten += 4;
        }

        final void bufferFixed64NoTag(long j7) {
            byte[] bArr = this.buffer;
            int i7 = this.position;
            bArr[i7] = (byte) (j7 & 255);
            bArr[i7 + 1] = (byte) ((j7 >> 8) & 255);
            bArr[i7 + 2] = (byte) ((j7 >> 16) & 255);
            bArr[i7 + 3] = (byte) (255 & (j7 >> 24));
            bArr[i7 + 4] = (byte) (((int) (j7 >> 32)) & 255);
            bArr[i7 + 5] = (byte) (((int) (j7 >> 40)) & 255);
            bArr[i7 + 6] = (byte) (((int) (j7 >> 48)) & 255);
            this.position = i7 + 8;
            bArr[i7 + 7] = (byte) (((int) (j7 >> 56)) & 255);
            this.totalBytesWritten += 8;
        }

        final void bufferInt32NoTag(int i7) {
            if (i7 >= 0) {
                bufferUInt32NoTag(i7);
            } else {
                bufferUInt64NoTag(i7);
            }
        }

        final void bufferTag(int i7, int i8) {
            bufferUInt32NoTag(WireFormat.makeTag(i7, i8));
        }

        final void bufferUInt32NoTag(int i7) {
            if (!CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS) {
                while ((i7 & (-128)) != 0) {
                    byte[] bArr = this.buffer;
                    int i8 = this.position;
                    this.position = i8 + 1;
                    bArr[i8] = (byte) ((i7 & 127) | 128);
                    this.totalBytesWritten++;
                    i7 >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i9 = this.position;
                this.position = i9 + 1;
                bArr2[i9] = (byte) i7;
                this.totalBytesWritten++;
                return;
            }
            long j7 = this.position;
            while ((i7 & (-128)) != 0) {
                byte[] bArr3 = this.buffer;
                int i10 = this.position;
                this.position = i10 + 1;
                UnsafeUtil.putByte(bArr3, i10, (byte) ((i7 & 127) | 128));
                i7 >>>= 7;
            }
            byte[] bArr4 = this.buffer;
            int i11 = this.position;
            this.position = i11 + 1;
            UnsafeUtil.putByte(bArr4, i11, (byte) i7);
            this.totalBytesWritten += (int) (((long) this.position) - j7);
        }

        final void bufferUInt64NoTag(long j7) {
            if (!CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS) {
                while ((j7 & (-128)) != 0) {
                    byte[] bArr = this.buffer;
                    int i7 = this.position;
                    this.position = i7 + 1;
                    bArr[i7] = (byte) ((((int) j7) & 127) | 128);
                    this.totalBytesWritten++;
                    j7 >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i8 = this.position;
                this.position = i8 + 1;
                bArr2[i8] = (byte) j7;
                this.totalBytesWritten++;
                return;
            }
            long j8 = this.position;
            while ((j7 & (-128)) != 0) {
                byte[] bArr3 = this.buffer;
                int i9 = this.position;
                this.position = i9 + 1;
                UnsafeUtil.putByte(bArr3, i9, (byte) ((((int) j7) & 127) | 128));
                j7 >>>= 7;
            }
            byte[] bArr4 = this.buffer;
            int i10 = this.position;
            this.position = i10 + 1;
            UnsafeUtil.putByte(bArr4, i10, (byte) j7);
            this.totalBytesWritten += (int) (((long) this.position) - j8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
            return this.totalBytesWritten;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int spaceLeft() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    private static class ArrayEncoder extends CodedOutputStream {
        private final byte[] buffer;
        private final int limit;
        private final int offset;
        private int position;

        ArrayEncoder(byte[] bArr, int i7, int i8) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i9 = i7 + i8;
            if ((i7 | i8 | (bArr.length - i9)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i7), Integer.valueOf(i8)));
            }
            this.buffer = bArr;
            this.offset = i7;
            this.position = i7;
            this.limit = i9;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void flush() {
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
            return this.position - this.offset;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int spaceLeft() {
            return this.limit - this.position;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public final void write(byte b7) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i7 = this.position;
                this.position = i7 + 1;
                bArr[i7] = b7;
            } catch (IndexOutOfBoundsException e7) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeBool(int i7, boolean z6) throws IOException {
            writeTag(i7, 0);
            write(z6 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeByteArray(int i7, byte[] bArr) throws IOException {
            writeByteArray(i7, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeByteArrayNoTag(byte[] bArr, int i7, int i8) throws IOException {
            writeUInt32NoTag(i8);
            write(bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeByteBuffer(int i7, ByteBuffer byteBuffer) throws IOException {
            writeTag(i7, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeBytes(int i7, ByteString byteString) throws IOException {
            writeTag(i7, 2);
            writeBytesNoTag(byteString);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeFixed32(int i7, int i8) throws IOException {
            writeTag(i7, 5);
            writeFixed32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeFixed32NoTag(int i7) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i8 = this.position;
                bArr[i8] = (byte) (i7 & 255);
                bArr[i8 + 1] = (byte) ((i7 >> 8) & 255);
                bArr[i8 + 2] = (byte) ((i7 >> 16) & 255);
                this.position = i8 + 4;
                bArr[i8 + 3] = (byte) ((i7 >> 24) & 255);
            } catch (IndexOutOfBoundsException e7) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeFixed64(int i7, long j7) throws IOException {
            writeTag(i7, 1);
            writeFixed64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeFixed64NoTag(long j7) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i7 = this.position;
                bArr[i7] = (byte) (((int) j7) & 255);
                bArr[i7 + 1] = (byte) (((int) (j7 >> 8)) & 255);
                bArr[i7 + 2] = (byte) (((int) (j7 >> 16)) & 255);
                bArr[i7 + 3] = (byte) (((int) (j7 >> 24)) & 255);
                bArr[i7 + 4] = (byte) (((int) (j7 >> 32)) & 255);
                bArr[i7 + 5] = (byte) (((int) (j7 >> 40)) & 255);
                bArr[i7 + 6] = (byte) (((int) (j7 >> 48)) & 255);
                this.position = i7 + 8;
                bArr[i7 + 7] = (byte) (((int) (j7 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e7) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeInt32(int i7, int i8) throws IOException {
            writeTag(i7, 0);
            writeInt32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeInt32NoTag(int i7) throws IOException {
            if (i7 >= 0) {
                writeUInt32NoTag(i7);
            } else {
                writeUInt64NoTag(i7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public final void writeLazy(byte[] bArr, int i7, int i8) throws IOException {
            write(bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeMessage(int i7, MessageLite messageLite) throws IOException {
            writeTag(i7, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeMessageSetExtension(int i7, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i7);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            write(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeRawMessageSetExtension(int i7, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i7);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeString(int i7, String str) throws IOException {
            writeTag(i7, 2);
            writeStringNoTag(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeStringNoTag(String str) throws IOException {
            int i7 = this.position;
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int i8 = i7 + iComputeUInt32SizeNoTag2;
                    this.position = i8;
                    int iEncode = Utf8.encode(str, this.buffer, i8, spaceLeft());
                    this.position = i7;
                    writeUInt32NoTag((iEncode - i7) - iComputeUInt32SizeNoTag2);
                    this.position = iEncode;
                } else {
                    writeUInt32NoTag(Utf8.encodedLength(str));
                    this.position = Utf8.encode(str, this.buffer, this.position, spaceLeft());
                }
            } catch (Utf8.UnpairedSurrogateException e7) {
                this.position = i7;
                inefficientWriteStringNoTag(str, e7);
            } catch (IndexOutOfBoundsException e8) {
                throw new OutOfSpaceException(e8);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeTag(int i7, int i8) throws IOException {
            writeUInt32NoTag(WireFormat.makeTag(i7, i8));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeUInt32(int i7, int i8) throws IOException {
            writeTag(i7, 0);
            writeUInt32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeUInt32NoTag(int i7) throws IOException {
            if (!CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS || Android.isOnAndroidDevice() || spaceLeft() < 5) {
                while ((i7 & (-128)) != 0) {
                    try {
                        byte[] bArr = this.buffer;
                        int i8 = this.position;
                        this.position = i8 + 1;
                        bArr[i8] = (byte) ((i7 & 127) | 128);
                        i7 >>>= 7;
                    } catch (IndexOutOfBoundsException e7) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e7);
                    }
                }
                byte[] bArr2 = this.buffer;
                int i9 = this.position;
                this.position = i9 + 1;
                bArr2[i9] = (byte) i7;
                return;
            }
            if ((i7 & (-128)) == 0) {
                byte[] bArr3 = this.buffer;
                int i10 = this.position;
                this.position = i10 + 1;
                UnsafeUtil.putByte(bArr3, i10, (byte) i7);
                return;
            }
            byte[] bArr4 = this.buffer;
            int i11 = this.position;
            this.position = i11 + 1;
            UnsafeUtil.putByte(bArr4, i11, (byte) (i7 | 128));
            int i12 = i7 >>> 7;
            if ((i12 & (-128)) == 0) {
                byte[] bArr5 = this.buffer;
                int i13 = this.position;
                this.position = i13 + 1;
                UnsafeUtil.putByte(bArr5, i13, (byte) i12);
                return;
            }
            byte[] bArr6 = this.buffer;
            int i14 = this.position;
            this.position = i14 + 1;
            UnsafeUtil.putByte(bArr6, i14, (byte) (i12 | 128));
            int i15 = i7 >>> 14;
            if ((i15 & (-128)) == 0) {
                byte[] bArr7 = this.buffer;
                int i16 = this.position;
                this.position = i16 + 1;
                UnsafeUtil.putByte(bArr7, i16, (byte) i15);
                return;
            }
            byte[] bArr8 = this.buffer;
            int i17 = this.position;
            this.position = i17 + 1;
            UnsafeUtil.putByte(bArr8, i17, (byte) (i15 | 128));
            int i18 = i7 >>> 21;
            if ((i18 & (-128)) == 0) {
                byte[] bArr9 = this.buffer;
                int i19 = this.position;
                this.position = i19 + 1;
                UnsafeUtil.putByte(bArr9, i19, (byte) i18);
                return;
            }
            byte[] bArr10 = this.buffer;
            int i20 = this.position;
            this.position = i20 + 1;
            UnsafeUtil.putByte(bArr10, i20, (byte) (i18 | 128));
            byte[] bArr11 = this.buffer;
            int i21 = this.position;
            this.position = i21 + 1;
            UnsafeUtil.putByte(bArr11, i21, (byte) (i7 >>> 28));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeUInt64(int i7, long j7) throws IOException {
            writeTag(i7, 0);
            writeUInt64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeUInt64NoTag(long j7) throws IOException {
            if (CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS && spaceLeft() >= 10) {
                while ((j7 & (-128)) != 0) {
                    byte[] bArr = this.buffer;
                    int i7 = this.position;
                    this.position = i7 + 1;
                    UnsafeUtil.putByte(bArr, i7, (byte) ((((int) j7) & 127) | 128));
                    j7 >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i8 = this.position;
                this.position = i8 + 1;
                UnsafeUtil.putByte(bArr2, i8, (byte) j7);
                return;
            }
            while ((j7 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.buffer;
                    int i9 = this.position;
                    this.position = i9 + 1;
                    bArr3[i9] = (byte) ((((int) j7) & 127) | 128);
                    j7 >>>= 7;
                } catch (IndexOutOfBoundsException e7) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e7);
                }
            }
            byte[] bArr4 = this.buffer;
            int i10 = this.position;
            this.position = i10 + 1;
            bArr4[i10] = (byte) j7;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeByteArray(int i7, byte[] bArr, int i8, int i9) throws IOException {
            writeTag(i7, 2);
            writeByteArrayNoTag(bArr, i8, i9);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public final void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        final void writeMessage(int i7, MessageLite messageLite, Schema schema) throws IOException {
            writeTag(i7, 2);
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.writeTo(messageLite, this.wrapper);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        final void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.writeTo(messageLite, this.wrapper);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public final void write(byte[] bArr, int i7, int i8) throws IOException {
            try {
                System.arraycopy(bArr, i7, this.buffer, this.position, i8);
                this.position += i8;
            } catch (IndexOutOfBoundsException e7) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(i8)), e7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public final void write(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.buffer, this.position, iRemaining);
                this.position += iRemaining;
            } catch (IndexOutOfBoundsException e7) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(iRemaining)), e7);
            }
        }
    }

    private static final class ByteOutputEncoder extends AbstractBufferedEncoder {
        private final ByteOutput out;

        ByteOutputEncoder(ByteOutput byteOutput, int i7) {
            super(i7);
            if (byteOutput == null) {
                throw new NullPointerException("out");
            }
            this.out = byteOutput;
        }

        private void doFlush() throws IOException {
            this.out.write(this.buffer, 0, this.position);
            this.position = 0;
        }

        private void flushIfNotAvailable(int i7) throws IOException {
            if (this.limit - this.position < i7) {
                doFlush();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void flush() throws IOException {
            if (this.position > 0) {
                doFlush();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void write(byte b7) throws IOException {
            if (this.position == this.limit) {
                doFlush();
            }
            buffer(b7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBool(int i7, boolean z6) throws IOException {
            flushIfNotAvailable(11);
            bufferTag(i7, 0);
            buffer(z6 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i7, byte[] bArr) throws IOException {
            writeByteArray(i7, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i7, int i8) throws IOException {
            writeUInt32NoTag(i8);
            write(bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteBuffer(int i7, ByteBuffer byteBuffer) throws IOException {
            writeTag(i7, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytes(int i7, ByteString byteString) throws IOException {
            writeTag(i7, 2);
            writeBytesNoTag(byteString);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32(int i7, int i8) throws IOException {
            flushIfNotAvailable(14);
            bufferTag(i7, 5);
            bufferFixed32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i7) throws IOException {
            flushIfNotAvailable(4);
            bufferFixed32NoTag(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64(int i7, long j7) throws IOException {
            flushIfNotAvailable(18);
            bufferTag(i7, 1);
            bufferFixed64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j7) throws IOException {
            flushIfNotAvailable(8);
            bufferFixed64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32(int i7, int i8) throws IOException {
            flushIfNotAvailable(20);
            bufferTag(i7, 0);
            bufferInt32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i7) throws IOException {
            if (i7 >= 0) {
                writeUInt32NoTag(i7);
            } else {
                writeUInt64NoTag(i7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i7, int i8) throws IOException {
            flush();
            this.out.writeLazy(bArr, i7, i8);
            this.totalBytesWritten += i8;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessage(int i7, MessageLite messageLite) throws IOException {
            writeTag(i7, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i7, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i7);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            write(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i7, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i7);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeString(int i7, String str) throws IOException {
            writeTag(i7, 2);
            writeStringNoTag(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            int length = str.length() * 3;
            int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(length);
            int i7 = iComputeUInt32SizeNoTag + length;
            int i8 = this.limit;
            if (i7 > i8) {
                byte[] bArr = new byte[length];
                int iEncode = Utf8.encode(str, bArr, 0, length);
                writeUInt32NoTag(iEncode);
                writeLazy(bArr, 0, iEncode);
                return;
            }
            if (i7 > i8 - this.position) {
                doFlush();
            }
            int i9 = this.position;
            try {
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int i10 = i9 + iComputeUInt32SizeNoTag2;
                    this.position = i10;
                    int iEncode2 = Utf8.encode(str, this.buffer, i10, this.limit - i10);
                    this.position = i9;
                    int i11 = (iEncode2 - i9) - iComputeUInt32SizeNoTag2;
                    bufferUInt32NoTag(i11);
                    this.position = iEncode2;
                    this.totalBytesWritten += i11;
                } else {
                    int iEncodedLength = Utf8.encodedLength(str);
                    bufferUInt32NoTag(iEncodedLength);
                    this.position = Utf8.encode(str, this.buffer, this.position, iEncodedLength);
                    this.totalBytesWritten += iEncodedLength;
                }
            } catch (Utf8.UnpairedSurrogateException e7) {
                this.totalBytesWritten -= this.position - i9;
                this.position = i9;
                inefficientWriteStringNoTag(str, e7);
            } catch (IndexOutOfBoundsException e8) {
                throw new OutOfSpaceException(e8);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeTag(int i7, int i8) throws IOException {
            writeUInt32NoTag(WireFormat.makeTag(i7, i8));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32(int i7, int i8) throws IOException {
            flushIfNotAvailable(20);
            bufferTag(i7, 0);
            bufferUInt32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i7) throws IOException {
            flushIfNotAvailable(5);
            bufferUInt32NoTag(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64(int i7, long j7) throws IOException {
            flushIfNotAvailable(20);
            bufferTag(i7, 0);
            bufferUInt64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j7) throws IOException {
            flushIfNotAvailable(10);
            bufferUInt64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i7, byte[] bArr, int i8, int i9) throws IOException {
            writeTag(i7, 2);
            writeByteArrayNoTag(bArr, i8, i9);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void writeMessage(int i7, MessageLite messageLite, Schema schema) throws IOException {
            writeTag(i7, 2);
            writeMessageNoTag(messageLite, schema);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.writeTo(messageLite, this.wrapper);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void write(byte[] bArr, int i7, int i8) throws IOException {
            flush();
            this.out.write(bArr, i7, i8);
            this.totalBytesWritten += i8;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            flush();
            int iRemaining = byteBuffer.remaining();
            this.out.writeLazy(byteBuffer);
            this.totalBytesWritten += iRemaining;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) throws IOException {
            flush();
            int iRemaining = byteBuffer.remaining();
            this.out.write(byteBuffer);
            this.totalBytesWritten += iRemaining;
        }
    }

    private static final class HeapNioEncoder extends ArrayEncoder {
        private final ByteBuffer byteBuffer;
        private int initialPosition;

        HeapNioEncoder(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            this.byteBuffer = byteBuffer;
            this.initialPosition = byteBuffer.position();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream.ArrayEncoder, androidx.datastore.preferences.protobuf.CodedOutputStream
        public void flush() {
            this.byteBuffer.position(this.initialPosition + getTotalBytesWritten());
        }
    }

    public static class OutOfSpaceException extends IOException {
        private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        private static final long serialVersionUID = -6947486886997889499L;

        OutOfSpaceException() {
            super(MESSAGE);
        }

        OutOfSpaceException(String str) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str);
        }

        OutOfSpaceException(Throwable th) {
            super(MESSAGE, th);
        }

        OutOfSpaceException(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }
    }

    private static final class OutputStreamEncoder extends AbstractBufferedEncoder {
        private final OutputStream out;

        OutputStreamEncoder(OutputStream outputStream, int i7) {
            super(i7);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.out = outputStream;
        }

        private void doFlush() throws IOException {
            this.out.write(this.buffer, 0, this.position);
            this.position = 0;
        }

        private void flushIfNotAvailable(int i7) throws IOException {
            if (this.limit - this.position < i7) {
                doFlush();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void flush() throws IOException {
            if (this.position > 0) {
                doFlush();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void write(byte b7) throws IOException {
            if (this.position == this.limit) {
                doFlush();
            }
            buffer(b7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBool(int i7, boolean z6) throws IOException {
            flushIfNotAvailable(11);
            bufferTag(i7, 0);
            buffer(z6 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i7, byte[] bArr) throws IOException {
            writeByteArray(i7, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i7, int i8) throws IOException {
            writeUInt32NoTag(i8);
            write(bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteBuffer(int i7, ByteBuffer byteBuffer) throws IOException {
            writeTag(i7, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytes(int i7, ByteString byteString) throws IOException {
            writeTag(i7, 2);
            writeBytesNoTag(byteString);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32(int i7, int i8) throws IOException {
            flushIfNotAvailable(14);
            bufferTag(i7, 5);
            bufferFixed32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i7) throws IOException {
            flushIfNotAvailable(4);
            bufferFixed32NoTag(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64(int i7, long j7) throws IOException {
            flushIfNotAvailable(18);
            bufferTag(i7, 1);
            bufferFixed64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j7) throws IOException {
            flushIfNotAvailable(8);
            bufferFixed64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32(int i7, int i8) throws IOException {
            flushIfNotAvailable(20);
            bufferTag(i7, 0);
            bufferInt32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i7) throws IOException {
            if (i7 >= 0) {
                writeUInt32NoTag(i7);
            } else {
                writeUInt64NoTag(i7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i7, int i8) throws IOException {
            write(bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessage(int i7, MessageLite messageLite) throws IOException {
            writeTag(i7, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i7, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i7);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            write(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i7, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i7);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeString(int i7, String str) throws IOException {
            writeTag(i7, 2);
            writeStringNoTag(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            int iEncodedLength;
            try {
                int length = str.length() * 3;
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(length);
                int i7 = iComputeUInt32SizeNoTag + length;
                int i8 = this.limit;
                if (i7 > i8) {
                    byte[] bArr = new byte[length];
                    int iEncode = Utf8.encode(str, bArr, 0, length);
                    writeUInt32NoTag(iEncode);
                    writeLazy(bArr, 0, iEncode);
                    return;
                }
                if (i7 > i8 - this.position) {
                    doFlush();
                }
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                int i9 = this.position;
                try {
                    if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                        int i10 = i9 + iComputeUInt32SizeNoTag2;
                        this.position = i10;
                        int iEncode2 = Utf8.encode(str, this.buffer, i10, this.limit - i10);
                        this.position = i9;
                        iEncodedLength = (iEncode2 - i9) - iComputeUInt32SizeNoTag2;
                        bufferUInt32NoTag(iEncodedLength);
                        this.position = iEncode2;
                    } else {
                        iEncodedLength = Utf8.encodedLength(str);
                        bufferUInt32NoTag(iEncodedLength);
                        this.position = Utf8.encode(str, this.buffer, this.position, iEncodedLength);
                    }
                    this.totalBytesWritten += iEncodedLength;
                } catch (Utf8.UnpairedSurrogateException e7) {
                    this.totalBytesWritten -= this.position - i9;
                    this.position = i9;
                    throw e7;
                } catch (ArrayIndexOutOfBoundsException e8) {
                    throw new OutOfSpaceException(e8);
                }
            } catch (Utf8.UnpairedSurrogateException e9) {
                inefficientWriteStringNoTag(str, e9);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeTag(int i7, int i8) throws IOException {
            writeUInt32NoTag(WireFormat.makeTag(i7, i8));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32(int i7, int i8) throws IOException {
            flushIfNotAvailable(20);
            bufferTag(i7, 0);
            bufferUInt32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i7) throws IOException {
            flushIfNotAvailable(5);
            bufferUInt32NoTag(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64(int i7, long j7) throws IOException {
            flushIfNotAvailable(20);
            bufferTag(i7, 0);
            bufferUInt64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j7) throws IOException {
            flushIfNotAvailable(10);
            bufferUInt64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i7, byte[] bArr, int i8, int i9) throws IOException {
            writeTag(i7, 2);
            writeByteArrayNoTag(bArr, i8, i9);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void writeMessage(int i7, MessageLite messageLite, Schema schema) throws IOException {
            writeTag(i7, 2);
            writeMessageNoTag(messageLite, schema);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.writeTo(messageLite, this.wrapper);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void write(byte[] bArr, int i7, int i8) throws IOException {
            int i9 = this.limit;
            int i10 = this.position;
            if (i9 - i10 >= i8) {
                System.arraycopy(bArr, i7, this.buffer, i10, i8);
                this.position += i8;
                this.totalBytesWritten += i8;
                return;
            }
            int i11 = i9 - i10;
            System.arraycopy(bArr, i7, this.buffer, i10, i11);
            int i12 = i7 + i11;
            int i13 = i8 - i11;
            this.position = this.limit;
            this.totalBytesWritten += i11;
            doFlush();
            if (i13 <= this.limit) {
                System.arraycopy(bArr, i12, this.buffer, 0, i13);
                this.position = i13;
            } else {
                this.out.write(bArr, i12, i13);
            }
            this.totalBytesWritten += i13;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i7 = this.limit;
            int i8 = this.position;
            if (i7 - i8 >= iRemaining) {
                byteBuffer.get(this.buffer, i8, iRemaining);
                this.position += iRemaining;
                this.totalBytesWritten += iRemaining;
                return;
            }
            int i9 = i7 - i8;
            byteBuffer.get(this.buffer, i8, i9);
            int i10 = iRemaining - i9;
            this.position = this.limit;
            this.totalBytesWritten += i9;
            doFlush();
            while (true) {
                int i11 = this.limit;
                if (i10 > i11) {
                    byteBuffer.get(this.buffer, 0, i11);
                    this.out.write(this.buffer, 0, this.limit);
                    int i12 = this.limit;
                    i10 -= i12;
                    this.totalBytesWritten += i12;
                } else {
                    byteBuffer.get(this.buffer, 0, i10);
                    this.position = i10;
                    this.totalBytesWritten += i10;
                    return;
                }
            }
        }
    }

    private static final class SafeDirectNioEncoder extends CodedOutputStream {
        private final ByteBuffer buffer;
        private final int initialPosition;
        private final ByteBuffer originalBuffer;

        SafeDirectNioEncoder(ByteBuffer byteBuffer) {
            super();
            this.originalBuffer = byteBuffer;
            this.buffer = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            this.initialPosition = byteBuffer.position();
        }

        private void encode(String str) throws IOException {
            try {
                Utf8.encodeUtf8(str, this.buffer);
            } catch (IndexOutOfBoundsException e7) {
                throw new OutOfSpaceException(e7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void flush() {
            this.originalBuffer.position(this.buffer.position());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
            return this.buffer.position() - this.initialPosition;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public int spaceLeft() {
            return this.buffer.remaining();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void write(byte b7) throws IOException {
            try {
                this.buffer.put(b7);
            } catch (BufferOverflowException e7) {
                throw new OutOfSpaceException(e7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBool(int i7, boolean z6) throws IOException {
            writeTag(i7, 0);
            write(z6 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i7, byte[] bArr) throws IOException {
            writeByteArray(i7, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i7, int i8) throws IOException {
            writeUInt32NoTag(i8);
            write(bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteBuffer(int i7, ByteBuffer byteBuffer) throws IOException {
            writeTag(i7, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytes(int i7, ByteString byteString) throws IOException {
            writeTag(i7, 2);
            writeBytesNoTag(byteString);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32(int i7, int i8) throws IOException {
            writeTag(i7, 5);
            writeFixed32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i7) throws IOException {
            try {
                this.buffer.putInt(i7);
            } catch (BufferOverflowException e7) {
                throw new OutOfSpaceException(e7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64(int i7, long j7) throws IOException {
            writeTag(i7, 1);
            writeFixed64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j7) throws IOException {
            try {
                this.buffer.putLong(j7);
            } catch (BufferOverflowException e7) {
                throw new OutOfSpaceException(e7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32(int i7, int i8) throws IOException {
            writeTag(i7, 0);
            writeInt32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i7) throws IOException {
            if (i7 >= 0) {
                writeUInt32NoTag(i7);
            } else {
                writeUInt64NoTag(i7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i7, int i8) throws IOException {
            write(bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessage(int i7, MessageLite messageLite) throws IOException {
            writeTag(i7, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i7, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i7);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            write(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i7, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i7);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeString(int i7, String str) throws IOException {
            writeTag(i7, 2);
            writeStringNoTag(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            int iPosition = this.buffer.position();
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int iPosition2 = this.buffer.position() + iComputeUInt32SizeNoTag2;
                    this.buffer.position(iPosition2);
                    encode(str);
                    int iPosition3 = this.buffer.position();
                    this.buffer.position(iPosition);
                    writeUInt32NoTag(iPosition3 - iPosition2);
                    this.buffer.position(iPosition3);
                } else {
                    writeUInt32NoTag(Utf8.encodedLength(str));
                    encode(str);
                }
            } catch (Utf8.UnpairedSurrogateException e7) {
                this.buffer.position(iPosition);
                inefficientWriteStringNoTag(str, e7);
            } catch (IllegalArgumentException e8) {
                throw new OutOfSpaceException(e8);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeTag(int i7, int i8) throws IOException {
            writeUInt32NoTag(WireFormat.makeTag(i7, i8));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32(int i7, int i8) throws IOException {
            writeTag(i7, 0);
            writeUInt32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i7) throws IOException {
            while ((i7 & (-128)) != 0) {
                try {
                    this.buffer.put((byte) ((i7 & 127) | 128));
                    i7 >>>= 7;
                } catch (BufferOverflowException e7) {
                    throw new OutOfSpaceException(e7);
                }
            }
            this.buffer.put((byte) i7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64(int i7, long j7) throws IOException {
            writeTag(i7, 0);
            writeUInt64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j7) throws IOException {
            while (((-128) & j7) != 0) {
                try {
                    this.buffer.put((byte) ((((int) j7) & 127) | 128));
                    j7 >>>= 7;
                } catch (BufferOverflowException e7) {
                    throw new OutOfSpaceException(e7);
                }
            }
            this.buffer.put((byte) j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i7, byte[] bArr, int i8, int i9) throws IOException {
            writeTag(i7, 2);
            writeByteArrayNoTag(bArr, i8, i9);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void write(byte[] bArr, int i7, int i8) throws IOException {
            try {
                this.buffer.put(bArr, i7, i8);
            } catch (IndexOutOfBoundsException e7) {
                throw new OutOfSpaceException(e7);
            } catch (BufferOverflowException e8) {
                throw new OutOfSpaceException(e8);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void writeMessage(int i7, MessageLite messageLite, Schema schema) throws IOException {
            writeTag(i7, 2);
            writeMessageNoTag(messageLite, schema);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.writeTo(messageLite, this.wrapper);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) throws IOException {
            try {
                this.buffer.put(byteBuffer);
            } catch (BufferOverflowException e7) {
                throw new OutOfSpaceException(e7);
            }
        }
    }

    private static final class UnsafeDirectNioEncoder extends CodedOutputStream {
        private final long address;
        private final ByteBuffer buffer;
        private final long initialPosition;
        private final long limit;
        private final long oneVarintLimit;
        private final ByteBuffer originalBuffer;
        private long position;

        UnsafeDirectNioEncoder(ByteBuffer byteBuffer) {
            super();
            this.originalBuffer = byteBuffer;
            this.buffer = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long jAddressOffset = UnsafeUtil.addressOffset(byteBuffer);
            this.address = jAddressOffset;
            long jPosition = ((long) byteBuffer.position()) + jAddressOffset;
            this.initialPosition = jPosition;
            long jLimit = jAddressOffset + ((long) byteBuffer.limit());
            this.limit = jLimit;
            this.oneVarintLimit = jLimit - 10;
            this.position = jPosition;
        }

        private int bufferPos(long j7) {
            return (int) (j7 - this.address);
        }

        static boolean isSupported() {
            return UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        private void repositionBuffer(long j7) {
            this.buffer.position(bufferPos(j7));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void flush() {
            this.originalBuffer.position(bufferPos(this.position));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
            return (int) (this.position - this.initialPosition);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public int spaceLeft() {
            return (int) (this.limit - this.position);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void write(byte b7) throws IOException {
            long j7 = this.position;
            if (j7 >= this.limit) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.position), Long.valueOf(this.limit), 1));
            }
            this.position = 1 + j7;
            UnsafeUtil.putByte(j7, b7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBool(int i7, boolean z6) throws IOException {
            writeTag(i7, 0);
            write(z6 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i7, byte[] bArr) throws IOException {
            writeByteArray(i7, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i7, int i8) throws IOException {
            writeUInt32NoTag(i8);
            write(bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteBuffer(int i7, ByteBuffer byteBuffer) throws IOException {
            writeTag(i7, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytes(int i7, ByteString byteString) throws IOException {
            writeTag(i7, 2);
            writeBytesNoTag(byteString);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32(int i7, int i8) throws IOException {
            writeTag(i7, 5);
            writeFixed32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i7) throws IOException {
            this.buffer.putInt(bufferPos(this.position), i7);
            this.position += 4;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64(int i7, long j7) throws IOException {
            writeTag(i7, 1);
            writeFixed64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j7) throws IOException {
            this.buffer.putLong(bufferPos(this.position), j7);
            this.position += 8;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32(int i7, int i8) throws IOException {
            writeTag(i7, 0);
            writeInt32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i7) throws IOException {
            if (i7 >= 0) {
                writeUInt32NoTag(i7);
            } else {
                writeUInt64NoTag(i7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i7, int i8) throws IOException {
            write(bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessage(int i7, MessageLite messageLite) throws IOException {
            writeTag(i7, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i7, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i7);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            write(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i7, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i7);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeString(int i7, String str) throws IOException {
            writeTag(i7, 2);
            writeStringNoTag(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            long j7 = this.position;
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int iBufferPos = bufferPos(this.position) + iComputeUInt32SizeNoTag2;
                    this.buffer.position(iBufferPos);
                    Utf8.encodeUtf8(str, this.buffer);
                    int iPosition = this.buffer.position() - iBufferPos;
                    writeUInt32NoTag(iPosition);
                    this.position += (long) iPosition;
                } else {
                    int iEncodedLength = Utf8.encodedLength(str);
                    writeUInt32NoTag(iEncodedLength);
                    repositionBuffer(this.position);
                    Utf8.encodeUtf8(str, this.buffer);
                    this.position += (long) iEncodedLength;
                }
            } catch (Utf8.UnpairedSurrogateException e7) {
                this.position = j7;
                repositionBuffer(j7);
                inefficientWriteStringNoTag(str, e7);
            } catch (IllegalArgumentException e8) {
                throw new OutOfSpaceException(e8);
            } catch (IndexOutOfBoundsException e9) {
                throw new OutOfSpaceException(e9);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeTag(int i7, int i8) throws IOException {
            writeUInt32NoTag(WireFormat.makeTag(i7, i8));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32(int i7, int i8) throws IOException {
            writeTag(i7, 0);
            writeUInt32NoTag(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i7) throws IOException {
            if (this.position <= this.oneVarintLimit) {
                while ((i7 & (-128)) != 0) {
                    long j7 = this.position;
                    this.position = j7 + 1;
                    UnsafeUtil.putByte(j7, (byte) ((i7 & 127) | 128));
                    i7 >>>= 7;
                }
                long j8 = this.position;
                this.position = 1 + j8;
                UnsafeUtil.putByte(j8, (byte) i7);
                return;
            }
            while (true) {
                long j9 = this.position;
                if (j9 >= this.limit) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.position), Long.valueOf(this.limit), 1));
                }
                if ((i7 & (-128)) == 0) {
                    this.position = 1 + j9;
                    UnsafeUtil.putByte(j9, (byte) i7);
                    return;
                } else {
                    this.position = j9 + 1;
                    UnsafeUtil.putByte(j9, (byte) ((i7 & 127) | 128));
                    i7 >>>= 7;
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64(int i7, long j7) throws IOException {
            writeTag(i7, 0);
            writeUInt64NoTag(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j7) throws IOException {
            if (this.position <= this.oneVarintLimit) {
                while ((j7 & (-128)) != 0) {
                    long j8 = this.position;
                    this.position = j8 + 1;
                    UnsafeUtil.putByte(j8, (byte) ((((int) j7) & 127) | 128));
                    j7 >>>= 7;
                }
                long j9 = this.position;
                this.position = 1 + j9;
                UnsafeUtil.putByte(j9, (byte) j7);
                return;
            }
            while (true) {
                long j10 = this.position;
                if (j10 >= this.limit) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.position), Long.valueOf(this.limit), 1));
                }
                if ((j7 & (-128)) == 0) {
                    this.position = 1 + j10;
                    UnsafeUtil.putByte(j10, (byte) j7);
                    return;
                } else {
                    this.position = j10 + 1;
                    UnsafeUtil.putByte(j10, (byte) ((((int) j7) & 127) | 128));
                    j7 >>>= 7;
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i7, byte[] bArr, int i8, int i9) throws IOException {
            writeTag(i7, 2);
            writeByteArrayNoTag(bArr, i8, i9);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void writeMessage(int i7, MessageLite messageLite, Schema schema) throws IOException {
            writeTag(i7, 2);
            writeMessageNoTag(messageLite, schema);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.writeTo(messageLite, this.wrapper);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void write(byte[] bArr, int i7, int i8) throws IOException {
            if (bArr != null && i7 >= 0 && i8 >= 0 && bArr.length - i8 >= i7) {
                long j7 = i8;
                long j8 = this.limit - j7;
                long j9 = this.position;
                if (j8 >= j9) {
                    UnsafeUtil.copyMemory(bArr, i7, j9, j7);
                    this.position += j7;
                    return;
                }
            }
            if (bArr == null) {
                throw new NullPointerException(EasyDriveProp.VALUE);
            }
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.position), Long.valueOf(this.limit), Integer.valueOf(i8)));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) throws IOException {
            try {
                int iRemaining = byteBuffer.remaining();
                repositionBuffer(this.position);
                this.buffer.put(byteBuffer);
                this.position += (long) iRemaining;
            } catch (BufferOverflowException e7) {
                throw new OutOfSpaceException(e7);
            }
        }
    }

    public static int computeBoolSize(int i7, boolean z6) {
        return computeTagSize(i7) + computeBoolSizeNoTag(z6);
    }

    public static int computeBoolSizeNoTag(boolean z6) {
        return 1;
    }

    public static int computeByteArraySize(int i7, byte[] bArr) {
        return computeTagSize(i7) + computeByteArraySizeNoTag(bArr);
    }

    public static int computeByteArraySizeNoTag(byte[] bArr) {
        return computeLengthDelimitedFieldSize(bArr.length);
    }

    public static int computeByteBufferSize(int i7, ByteBuffer byteBuffer) {
        return computeTagSize(i7) + computeByteBufferSizeNoTag(byteBuffer);
    }

    public static int computeByteBufferSizeNoTag(ByteBuffer byteBuffer) {
        return computeLengthDelimitedFieldSize(byteBuffer.capacity());
    }

    public static int computeBytesSize(int i7, ByteString byteString) {
        return computeTagSize(i7) + computeBytesSizeNoTag(byteString);
    }

    public static int computeBytesSizeNoTag(ByteString byteString) {
        return computeLengthDelimitedFieldSize(byteString.size());
    }

    public static int computeDoubleSize(int i7, double d7) {
        return computeTagSize(i7) + computeDoubleSizeNoTag(d7);
    }

    public static int computeDoubleSizeNoTag(double d7) {
        return 8;
    }

    public static int computeEnumSize(int i7, int i8) {
        return computeTagSize(i7) + computeEnumSizeNoTag(i8);
    }

    public static int computeEnumSizeNoTag(int i7) {
        return computeInt32SizeNoTag(i7);
    }

    public static int computeFixed32Size(int i7, int i8) {
        return computeTagSize(i7) + computeFixed32SizeNoTag(i8);
    }

    public static int computeFixed32SizeNoTag(int i7) {
        return 4;
    }

    public static int computeFixed64Size(int i7, long j7) {
        return computeTagSize(i7) + computeFixed64SizeNoTag(j7);
    }

    public static int computeFixed64SizeNoTag(long j7) {
        return 8;
    }

    public static int computeFloatSize(int i7, float f7) {
        return computeTagSize(i7) + computeFloatSizeNoTag(f7);
    }

    public static int computeFloatSizeNoTag(float f7) {
        return 4;
    }

    @Deprecated
    public static int computeGroupSize(int i7, MessageLite messageLite) {
        return (computeTagSize(i7) * 2) + computeGroupSizeNoTag(messageLite);
    }

    @Deprecated
    public static int computeGroupSizeNoTag(MessageLite messageLite) {
        return messageLite.getSerializedSize();
    }

    public static int computeInt32Size(int i7, int i8) {
        return computeTagSize(i7) + computeInt32SizeNoTag(i8);
    }

    public static int computeInt32SizeNoTag(int i7) {
        if (i7 >= 0) {
            return computeUInt32SizeNoTag(i7);
        }
        return 10;
    }

    public static int computeInt64Size(int i7, long j7) {
        return computeTagSize(i7) + computeInt64SizeNoTag(j7);
    }

    public static int computeInt64SizeNoTag(long j7) {
        return computeUInt64SizeNoTag(j7);
    }

    public static int computeLazyFieldMessageSetExtensionSize(int i7, LazyFieldLite lazyFieldLite) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, i7) + computeLazyFieldSize(3, lazyFieldLite);
    }

    public static int computeLazyFieldSize(int i7, LazyFieldLite lazyFieldLite) {
        return computeTagSize(i7) + computeLazyFieldSizeNoTag(lazyFieldLite);
    }

    public static int computeLazyFieldSizeNoTag(LazyFieldLite lazyFieldLite) {
        return computeLengthDelimitedFieldSize(lazyFieldLite.getSerializedSize());
    }

    static int computeLengthDelimitedFieldSize(int i7) {
        return computeUInt32SizeNoTag(i7) + i7;
    }

    public static int computeMessageSetExtensionSize(int i7, MessageLite messageLite) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, i7) + computeMessageSize(3, messageLite);
    }

    public static int computeMessageSize(int i7, MessageLite messageLite) {
        return computeTagSize(i7) + computeMessageSizeNoTag(messageLite);
    }

    public static int computeMessageSizeNoTag(MessageLite messageLite) {
        return computeLengthDelimitedFieldSize(messageLite.getSerializedSize());
    }

    static int computePreferredBufferSize(int i7) {
        if (i7 > 4096) {
            return 4096;
        }
        return i7;
    }

    public static int computeRawMessageSetExtensionSize(int i7, ByteString byteString) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, i7) + computeBytesSize(3, byteString);
    }

    @Deprecated
    public static int computeRawVarint32Size(int i7) {
        return computeUInt32SizeNoTag(i7);
    }

    @Deprecated
    public static int computeRawVarint64Size(long j7) {
        return computeUInt64SizeNoTag(j7);
    }

    public static int computeSFixed32Size(int i7, int i8) {
        return computeTagSize(i7) + computeSFixed32SizeNoTag(i8);
    }

    public static int computeSFixed32SizeNoTag(int i7) {
        return 4;
    }

    public static int computeSFixed64Size(int i7, long j7) {
        return computeTagSize(i7) + computeSFixed64SizeNoTag(j7);
    }

    public static int computeSFixed64SizeNoTag(long j7) {
        return 8;
    }

    public static int computeSInt32Size(int i7, int i8) {
        return computeTagSize(i7) + computeSInt32SizeNoTag(i8);
    }

    public static int computeSInt32SizeNoTag(int i7) {
        return computeUInt32SizeNoTag(encodeZigZag32(i7));
    }

    public static int computeSInt64Size(int i7, long j7) {
        return computeTagSize(i7) + computeSInt64SizeNoTag(j7);
    }

    public static int computeSInt64SizeNoTag(long j7) {
        return computeUInt64SizeNoTag(encodeZigZag64(j7));
    }

    public static int computeStringSize(int i7, String str) {
        return computeTagSize(i7) + computeStringSizeNoTag(str);
    }

    public static int computeStringSizeNoTag(String str) {
        int length;
        try {
            length = Utf8.encodedLength(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(Internal.UTF_8).length;
        }
        return computeLengthDelimitedFieldSize(length);
    }

    public static int computeTagSize(int i7) {
        return computeUInt32SizeNoTag(WireFormat.makeTag(i7, 0));
    }

    public static int computeUInt32Size(int i7, int i8) {
        return computeTagSize(i7) + computeUInt32SizeNoTag(i8);
    }

    public static int computeUInt32SizeNoTag(int i7) {
        if ((i7 & (-128)) == 0) {
            return 1;
        }
        if ((i7 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i7) == 0) {
            return 3;
        }
        return (i7 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int computeUInt64Size(int i7, long j7) {
        return computeTagSize(i7) + computeUInt64SizeNoTag(j7);
    }

    public static int computeUInt64SizeNoTag(long j7) {
        int i7;
        if (((-128) & j7) == 0) {
            return 1;
        }
        if (j7 < 0) {
            return 10;
        }
        if (((-34359738368L) & j7) != 0) {
            j7 >>>= 28;
            i7 = 6;
        } else {
            i7 = 2;
        }
        if (((-2097152) & j7) != 0) {
            i7 += 2;
            j7 >>>= 14;
        }
        return (j7 & (-16384)) != 0 ? i7 + 1 : i7;
    }

    public static int encodeZigZag32(int i7) {
        return (i7 >> 31) ^ (i7 << 1);
    }

    public static long encodeZigZag64(long j7) {
        return (j7 >> 63) ^ (j7 << 1);
    }

    public static CodedOutputStream newInstance(OutputStream outputStream) {
        return newInstance(outputStream, 4096);
    }

    static CodedOutputStream newSafeInstance(ByteBuffer byteBuffer) {
        return new SafeDirectNioEncoder(byteBuffer);
    }

    static CodedOutputStream newUnsafeInstance(ByteBuffer byteBuffer) {
        return new UnsafeDirectNioEncoder(byteBuffer);
    }

    public final void checkNoSpaceLeft() {
        if (spaceLeft() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void flush() throws IOException;

    public abstract int getTotalBytesWritten();

    final void inefficientWriteStringNoTag(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws IOException {
        logger.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(Internal.UTF_8);
        try {
            writeUInt32NoTag(bytes.length);
            writeLazy(bytes, 0, bytes.length);
        } catch (OutOfSpaceException e7) {
            throw e7;
        } catch (IndexOutOfBoundsException e8) {
            throw new OutOfSpaceException(e8);
        }
    }

    boolean isSerializationDeterministic() {
        return this.serializationDeterministic;
    }

    public abstract int spaceLeft();

    public void useDeterministicSerialization() {
        this.serializationDeterministic = true;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteOutput
    public abstract void write(byte b7) throws IOException;

    @Override // androidx.datastore.preferences.protobuf.ByteOutput
    public abstract void write(ByteBuffer byteBuffer) throws IOException;

    @Override // androidx.datastore.preferences.protobuf.ByteOutput
    public abstract void write(byte[] bArr, int i7, int i8) throws IOException;

    public abstract void writeBool(int i7, boolean z6) throws IOException;

    public final void writeBoolNoTag(boolean z6) throws IOException {
        write(z6 ? (byte) 1 : (byte) 0);
    }

    public abstract void writeByteArray(int i7, byte[] bArr) throws IOException;

    public abstract void writeByteArray(int i7, byte[] bArr, int i8, int i9) throws IOException;

    public final void writeByteArrayNoTag(byte[] bArr) throws IOException {
        writeByteArrayNoTag(bArr, 0, bArr.length);
    }

    abstract void writeByteArrayNoTag(byte[] bArr, int i7, int i8) throws IOException;

    public abstract void writeByteBuffer(int i7, ByteBuffer byteBuffer) throws IOException;

    public abstract void writeBytes(int i7, ByteString byteString) throws IOException;

    public abstract void writeBytesNoTag(ByteString byteString) throws IOException;

    public final void writeDouble(int i7, double d7) throws IOException {
        writeFixed64(i7, Double.doubleToRawLongBits(d7));
    }

    public final void writeDoubleNoTag(double d7) throws IOException {
        writeFixed64NoTag(Double.doubleToRawLongBits(d7));
    }

    public final void writeEnum(int i7, int i8) throws IOException {
        writeInt32(i7, i8);
    }

    public final void writeEnumNoTag(int i7) throws IOException {
        writeInt32NoTag(i7);
    }

    public abstract void writeFixed32(int i7, int i8) throws IOException;

    public abstract void writeFixed32NoTag(int i7) throws IOException;

    public abstract void writeFixed64(int i7, long j7) throws IOException;

    public abstract void writeFixed64NoTag(long j7) throws IOException;

    public final void writeFloat(int i7, float f7) throws IOException {
        writeFixed32(i7, Float.floatToRawIntBits(f7));
    }

    public final void writeFloatNoTag(float f7) throws IOException {
        writeFixed32NoTag(Float.floatToRawIntBits(f7));
    }

    @Deprecated
    public final void writeGroup(int i7, MessageLite messageLite) throws IOException {
        writeTag(i7, 3);
        writeGroupNoTag(messageLite);
        writeTag(i7, 4);
    }

    @Deprecated
    public final void writeGroupNoTag(MessageLite messageLite) throws IOException {
        messageLite.writeTo(this);
    }

    public abstract void writeInt32(int i7, int i8) throws IOException;

    public abstract void writeInt32NoTag(int i7) throws IOException;

    public final void writeInt64(int i7, long j7) throws IOException {
        writeUInt64(i7, j7);
    }

    public final void writeInt64NoTag(long j7) throws IOException {
        writeUInt64NoTag(j7);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteOutput
    public abstract void writeLazy(ByteBuffer byteBuffer) throws IOException;

    @Override // androidx.datastore.preferences.protobuf.ByteOutput
    public abstract void writeLazy(byte[] bArr, int i7, int i8) throws IOException;

    public abstract void writeMessage(int i7, MessageLite messageLite) throws IOException;

    abstract void writeMessage(int i7, MessageLite messageLite, Schema schema) throws IOException;

    public abstract void writeMessageNoTag(MessageLite messageLite) throws IOException;

    abstract void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException;

    public abstract void writeMessageSetExtension(int i7, MessageLite messageLite) throws IOException;

    public final void writeRawByte(byte b7) throws IOException {
        write(b7);
    }

    public abstract void writeRawBytes(ByteBuffer byteBuffer) throws IOException;

    public final void writeRawBytes(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Deprecated
    public final void writeRawLittleEndian32(int i7) throws IOException {
        writeFixed32NoTag(i7);
    }

    @Deprecated
    public final void writeRawLittleEndian64(long j7) throws IOException {
        writeFixed64NoTag(j7);
    }

    public abstract void writeRawMessageSetExtension(int i7, ByteString byteString) throws IOException;

    @Deprecated
    public final void writeRawVarint32(int i7) throws IOException {
        writeUInt32NoTag(i7);
    }

    @Deprecated
    public final void writeRawVarint64(long j7) throws IOException {
        writeUInt64NoTag(j7);
    }

    public final void writeSFixed32(int i7, int i8) throws IOException {
        writeFixed32(i7, i8);
    }

    public final void writeSFixed32NoTag(int i7) throws IOException {
        writeFixed32NoTag(i7);
    }

    public final void writeSFixed64(int i7, long j7) throws IOException {
        writeFixed64(i7, j7);
    }

    public final void writeSFixed64NoTag(long j7) throws IOException {
        writeFixed64NoTag(j7);
    }

    public final void writeSInt32(int i7, int i8) throws IOException {
        writeUInt32(i7, encodeZigZag32(i8));
    }

    public final void writeSInt32NoTag(int i7) throws IOException {
        writeUInt32NoTag(encodeZigZag32(i7));
    }

    public final void writeSInt64(int i7, long j7) throws IOException {
        writeUInt64(i7, encodeZigZag64(j7));
    }

    public final void writeSInt64NoTag(long j7) throws IOException {
        writeUInt64NoTag(encodeZigZag64(j7));
    }

    public abstract void writeString(int i7, String str) throws IOException;

    public abstract void writeStringNoTag(String str) throws IOException;

    public abstract void writeTag(int i7, int i8) throws IOException;

    public abstract void writeUInt32(int i7, int i8) throws IOException;

    public abstract void writeUInt32NoTag(int i7) throws IOException;

    public abstract void writeUInt64(int i7, long j7) throws IOException;

    public abstract void writeUInt64NoTag(long j7) throws IOException;

    private CodedOutputStream() {
    }

    @Deprecated
    static int computeGroupSize(int i7, MessageLite messageLite, Schema schema) {
        return (computeTagSize(i7) * 2) + computeGroupSizeNoTag(messageLite, schema);
    }

    @Deprecated
    static int computeGroupSizeNoTag(MessageLite messageLite, Schema schema) {
        return ((AbstractMessageLite) messageLite).getSerializedSize(schema);
    }

    static int computeMessageSize(int i7, MessageLite messageLite, Schema schema) {
        return computeTagSize(i7) + computeMessageSizeNoTag(messageLite, schema);
    }

    static int computeMessageSizeNoTag(MessageLite messageLite, Schema schema) {
        return computeLengthDelimitedFieldSize(((AbstractMessageLite) messageLite).getSerializedSize(schema));
    }

    public static CodedOutputStream newInstance(OutputStream outputStream, int i7) {
        return new OutputStreamEncoder(outputStream, i7);
    }

    @Deprecated
    final void writeGroupNoTag(MessageLite messageLite, Schema schema) throws IOException {
        schema.writeTo(messageLite, this.wrapper);
    }

    public final void writeRawByte(int i7) throws IOException {
        write((byte) i7);
    }

    public final void writeRawBytes(byte[] bArr, int i7, int i8) throws IOException {
        write(bArr, i7, i8);
    }

    public static CodedOutputStream newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public final void writeRawBytes(ByteString byteString) throws IOException {
        byteString.writeTo(this);
    }

    public static CodedOutputStream newInstance(byte[] bArr, int i7, int i8) {
        return new ArrayEncoder(bArr, i7, i8);
    }

    @Deprecated
    final void writeGroup(int i7, MessageLite messageLite, Schema schema) throws IOException {
        writeTag(i7, 3);
        writeGroupNoTag(messageLite, schema);
        writeTag(i7, 4);
    }

    public static CodedOutputStream newInstance(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new HeapNioEncoder(byteBuffer);
        }
        if (byteBuffer.isDirect() && !byteBuffer.isReadOnly()) {
            if (UnsafeDirectNioEncoder.isSupported()) {
                return newUnsafeInstance(byteBuffer);
            }
            return newSafeInstance(byteBuffer);
        }
        throw new IllegalArgumentException("ByteBuffer is read-only");
    }

    @Deprecated
    public static CodedOutputStream newInstance(ByteBuffer byteBuffer, int i7) {
        return newInstance(byteBuffer);
    }

    static CodedOutputStream newInstance(ByteOutput byteOutput, int i7) {
        if (i7 >= 0) {
            return new ByteOutputEncoder(byteOutput, i7);
        }
        throw new IllegalArgumentException("bufferSize must be positive");
    }
}
