package com.google.android.libraries.navigation.internal.adh;

import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class bb<MessageType extends bi<MessageType, BuilderType>, BuilderType extends bb<MessageType, BuilderType>> extends b<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bi f15116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bi f15117b;

    protected bb(MessageType messagetype) {
        this.f15116a = messagetype;
        if (messagetype.G()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f15117b = u();
    }

    private static void c(Object obj, Object obj2) {
        di.f15213a.b(obj).g(obj, obj2);
    }

    public final void A(byte[] bArr, int i7, ar arVar) throws cc {
        if (!this.f15117b.G()) {
            x();
        }
        try {
            di.f15213a.b(this.f15117b).i(this.f15117b, bArr, 0, i7, new h(arVar));
        } catch (cc e7) {
            throw e7;
        } catch (IOException e8) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e8);
        } catch (IndexOutOfBoundsException unused) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cz
    public final /* synthetic */ cy ah() {
        return this.f15116a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cz
    public final boolean al() {
        return bi.F(this.f15117b, false);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.b
    protected final /* synthetic */ b k(c cVar) {
        z((bi) cVar);
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.b
    public final /* bridge */ /* synthetic */ b q(byte[] bArr, int i7, ar arVar) throws cc {
        A(bArr, i7, arVar);
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.b
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final bb j() {
        bb bbVar = (bb) this.f15116a.H(5);
        bbVar.f15117b = w();
        return bbVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cx
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final MessageType v() {
        MessageType messagetype = (MessageType) w();
        if (messagetype.al()) {
            return messagetype;
        }
        throw new ee();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cx
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public MessageType w() {
        if (!this.f15117b.G()) {
            return (MessageType) this.f15117b;
        }
        this.f15117b.C();
        return (MessageType) this.f15117b;
    }

    public final bi u() {
        return this.f15116a.u();
    }

    public void x() {
        bi biVarU = u();
        c(biVarU, this.f15117b);
        this.f15117b = biVarU;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.b, com.google.android.libraries.navigation.internal.adh.cx
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void p(ac acVar, ar arVar) throws IOException {
        if (!this.f15117b.G()) {
            x();
        }
        try {
            di.f15213a.b(this.f15117b).h(this.f15117b, ad.p(acVar), arVar);
        } catch (RuntimeException e7) {
            if (!(e7.getCause() instanceof IOException)) {
                throw e7;
            }
            throw ((IOException) e7.getCause());
        }
    }

    public final void z(bi biVar) {
        if (this.f15116a.equals(biVar)) {
            return;
        }
        if (!this.f15117b.G()) {
            x();
        }
        c(this.f15117b, biVar);
    }
}
