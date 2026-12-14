package j$.time;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.io.StreamCorruptedException;

/* JADX INFO: loaded from: classes2.dex */
final class v implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f48353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f48354b;

    public v() {
    }

    v(byte b7, Object obj) {
        this.f48353a = b7;
        this.f48354b = obj;
    }

    static Serializable a(ObjectInput objectInput) {
        return b(objectInput.readByte(), objectInput);
    }

    private static Serializable b(byte b7, ObjectInput objectInput) throws StreamCorruptedException {
        switch (b7) {
            case 1:
                Duration duration = Duration.ZERO;
                return Duration.ofSeconds(objectInput.readLong(), objectInput.readInt());
            case 2:
                Instant instant = Instant.f48155c;
                return Instant.ofEpochSecond(objectInput.readLong(), objectInput.readInt());
            case 3:
                i iVar = i.f48280d;
                return i.e0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return m.i0(objectInput);
            case 5:
                k kVar = k.f48286c;
                i iVar2 = i.f48280d;
                return k.e0(i.e0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), m.i0(objectInput));
            case 6:
                return E.K(objectInput);
            case 7:
                int i7 = C.f48145c;
                return A.x(objectInput.readUTF());
            case 8:
                return B.d0(objectInput);
            case 9:
                return t.H(objectInput);
            case 10:
                return s.J(objectInput);
            case 11:
                int i8 = x.f48357b;
                return x.v(objectInput.readInt());
            case 12:
                return z.K(objectInput);
            case 13:
                return q.v(objectInput);
            case 14:
                return u.a(objectInput);
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.f48354b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        byte b7 = objectInput.readByte();
        this.f48353a = b7;
        this.f48354b = b(b7, objectInput);
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b7 = this.f48353a;
        Object obj = this.f48354b;
        objectOutput.writeByte(b7);
        switch (b7) {
            case 1:
                ((Duration) obj).H(objectOutput);
                return;
            case 2:
                ((Instant) obj).K(objectOutput);
                return;
            case 3:
                ((i) obj).q0(objectOutput);
                return;
            case 4:
                ((m) obj).n0(objectOutput);
                return;
            case 5:
                ((k) obj).n0(objectOutput);
                return;
            case 6:
                ((E) obj).Z(objectOutput);
                return;
            case 7:
                ((C) obj).Y(objectOutput);
                return;
            case 8:
                ((B) obj).e0(objectOutput);
                return;
            case 9:
                ((t) obj).writeExternal(objectOutput);
                return;
            case 10:
                ((s) obj).writeExternal(objectOutput);
                return;
            case 11:
                ((x) obj).K(objectOutput);
                return;
            case 12:
                ((z) obj).Z(objectOutput);
                return;
            case 13:
                ((q) obj).x(objectOutput);
                return;
            case 14:
                ((u) obj).b(objectOutput);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }
}
