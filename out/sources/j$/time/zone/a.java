package j$.time.zone;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import j$.time.B;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
final class a implements Externalizable {
    private static final long serialVersionUID = -8885321777449118786L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f48363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f48364b;

    public a() {
    }

    a(byte b7, Object obj) {
        this.f48363a = b7;
        this.f48364b = obj;
    }

    static long a(DataInput dataInput) {
        int i7 = dataInput.readByte() & 255;
        if (i7 == 255) {
            return dataInput.readLong();
        }
        return (((long) (((i7 << 16) + ((dataInput.readByte() & 255) << 8)) + (dataInput.readByte() & 255))) * 900) - 4575744000L;
    }

    static B b(DataInput dataInput) throws IOException {
        byte b7 = dataInput.readByte();
        return b7 == 127 ? B.b0(dataInput.readInt()) : B.b0(b7 * 900);
    }

    static void c(long j7, DataOutput dataOutput) {
        if (j7 < -4575744000L || j7 >= 10413792000L || j7 % 900 != 0) {
            dataOutput.writeByte(255);
            dataOutput.writeLong(j7);
        } else {
            int i7 = (int) ((j7 + 4575744000L) / 900);
            dataOutput.writeByte((i7 >>> 16) & 255);
            dataOutput.writeByte((i7 >>> 8) & 255);
            dataOutput.writeByte(i7 & 255);
        }
    }

    static void d(B b7, DataOutput dataOutput) {
        int iY = b7.Y();
        int i7 = iY % TypedValues.Custom.TYPE_INT == 0 ? iY / TypedValues.Custom.TYPE_INT : 127;
        dataOutput.writeByte(i7);
        if (i7 == 127) {
            dataOutput.writeInt(iY);
        }
    }

    private Object readResolve() {
        return this.f48364b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object objK;
        byte b7 = objectInput.readByte();
        this.f48363a = b7;
        if (b7 == 1) {
            objK = f.k(objectInput);
        } else if (b7 == 2) {
            long jA = a(objectInput);
            B b8 = b(objectInput);
            B b9 = b(objectInput);
            if (b8.equals(b9)) {
                throw new IllegalArgumentException("Offsets must not be equal");
            }
            objK = new b(jA, b8, b9);
        } else if (b7 == 3) {
            objK = e.b(objectInput);
        } else {
            if (b7 != 100) {
                throw new StreamCorruptedException("Unknown serialized type");
            }
            objK = new f(TimeZone.getTimeZone(objectInput.readUTF()));
        }
        this.f48364b = objK;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b7 = this.f48363a;
        Object obj = this.f48364b;
        objectOutput.writeByte(b7);
        if (b7 == 1) {
            ((f) obj).l(objectOutput);
            return;
        }
        if (b7 == 2) {
            ((b) obj).Y(objectOutput);
        } else if (b7 == 3) {
            ((e) obj).c(objectOutput);
        } else {
            if (b7 != 100) {
                throw new InvalidClassException("Unknown serialized type");
            }
            ((f) obj).m(objectOutput);
        }
    }
}
