package j$.time.chrono;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;

/* JADX INFO: loaded from: classes2.dex */
final class F implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f48165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f48166b;

    public F() {
    }

    F(byte b7, Object obj) {
        this.f48165a = b7;
        this.f48166b = obj;
    }

    private Object readResolve() {
        return this.f48166b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object objN;
        byte b7 = objectInput.readByte();
        this.f48165a = b7;
        switch (b7) {
            case 1:
                int i7 = AbstractC0885a.f48174c;
                objN = AbstractC0885a.n(objectInput.readUTF());
                break;
            case 2:
                objN = ((InterfaceC0886b) objectInput.readObject()).S((j$.time.m) objectInput.readObject());
                break;
            case 3:
                objN = ((InterfaceC0889e) objectInput.readObject()).C((j$.time.B) objectInput.readObject()).y((j$.time.A) objectInput.readObject());
                break;
            case 4:
                j$.time.i iVar = y.f48213d;
                int i8 = objectInput.readInt();
                byte b8 = objectInput.readByte();
                byte b9 = objectInput.readByte();
                w.f48211d.getClass();
                objN = new y(j$.time.i.e0(i8, b8, b9));
                break;
            case 5:
                z zVar = z.f48217d;
                objN = z.t(objectInput.readByte());
                break;
            case 6:
                p pVar = (p) objectInput.readObject();
                int i9 = objectInput.readInt();
                byte b10 = objectInput.readByte();
                byte b11 = objectInput.readByte();
                pVar.getClass();
                objN = r.Y(pVar, i9, b10, b11);
                break;
            case 7:
                int i10 = objectInput.readInt();
                byte b12 = objectInput.readByte();
                byte b13 = objectInput.readByte();
                B.f48161d.getClass();
                objN = new D(j$.time.i.e0(i10 + 1911, b12, b13));
                break;
            case 8:
                int i11 = objectInput.readInt();
                byte b14 = objectInput.readByte();
                byte b15 = objectInput.readByte();
                H.f48168d.getClass();
                objN = new J(j$.time.i.e0(i11 - 543, b14, b15));
                break;
            case 9:
                int i12 = C0892h.f48179e;
                objN = new C0892h(AbstractC0885a.n(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.f48166b = objN;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b7 = this.f48165a;
        Object obj = this.f48166b;
        objectOutput.writeByte(b7);
        switch (b7) {
            case 1:
                objectOutput.writeUTF(((AbstractC0885a) obj).L());
                return;
            case 2:
                ((C0891g) obj).writeExternal(objectOutput);
                return;
            case 3:
                ((l) obj).writeExternal(objectOutput);
                return;
            case 4:
                y yVar = (y) obj;
                yVar.getClass();
                objectOutput.writeInt(yVar.h(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(yVar.h(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(yVar.h(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 5:
                ((z) obj).z(objectOutput);
                return;
            case 6:
                ((r) obj).writeExternal(objectOutput);
                return;
            case 7:
                D d7 = (D) obj;
                d7.getClass();
                objectOutput.writeInt(d7.h(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(d7.h(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(d7.h(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 8:
                J j7 = (J) obj;
                j7.getClass();
                objectOutput.writeInt(j7.h(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(j7.h(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(j7.h(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 9:
                ((C0892h) obj).a(objectOutput);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }
}
