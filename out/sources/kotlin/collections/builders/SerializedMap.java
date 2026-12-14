package kotlin.collections.builders;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class SerializedMap implements Externalizable {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final Companion f48917f0 = new Companion(null);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f48918b;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lkotlin/collections/builders/SerializedMap$Companion;", "", "()V", "serialVersionUID", "", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SerializedMap(Map map) {
        Intrinsics.j(map, "map");
        this.f48918b = map;
    }

    private final Object readResolve() {
        return this.f48918b;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput input) throws IOException {
        Intrinsics.j(input, "input");
        byte b7 = input.readByte();
        if (b7 != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) b7));
        }
        int i7 = input.readInt();
        if (i7 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i7 + '.');
        }
        Map mapD = s.d(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            mapD.put(input.readObject(), input.readObject());
        }
        this.f48918b = s.b(mapD);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput output) throws IOException {
        Intrinsics.j(output, "output");
        output.writeByte(0);
        output.writeInt(this.f48918b.size());
        for (Map.Entry entry : this.f48918b.entrySet()) {
            output.writeObject(entry.getKey());
            output.writeObject(entry.getValue());
        }
    }
}
