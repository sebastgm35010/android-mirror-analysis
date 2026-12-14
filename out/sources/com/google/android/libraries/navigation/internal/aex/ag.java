package com.google.android.libraries.navigation.internal.aex;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ag {
    public static ah a(final ah ahVar, final ah ahVar2) {
        Objects.requireNonNull(ahVar2);
        return new ah() { // from class: com.google.android.libraries.navigation.internal.aex.af
            @Override // com.google.android.libraries.navigation.internal.aex.ah
            public final /* synthetic */ ah a(ah ahVar3) {
                return ag.a(this, ahVar3);
            }

            @Override // java.util.function.IntConsumer
            public final /* synthetic */ void accept(int i7) {
                ag.d(this, i7);
            }

            @Override // java.util.function.Consumer
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                ag.g();
                return null;
            }

            @Override // com.google.android.libraries.navigation.internal.aex.ah
            public final /* synthetic */ ah b(IntConsumer intConsumer) {
                return ag.b(this, intConsumer);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.ah
            public final void c(byte b7) {
                ahVar.c(b7);
                ahVar2.c(b7);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.ah
            public final /* synthetic */ void d(Byte b7) {
                ag.e(this, b7);
            }

            @Override // java.util.function.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
                d((Byte) obj);
            }

            @Override // java.util.function.IntConsumer
            public final /* bridge */ /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return b(intConsumer);
            }
        };
    }

    public static ah b(ah ahVar, final IntConsumer intConsumer) {
        ah ahVar2;
        if (intConsumer instanceof ah) {
            ahVar2 = (ah) intConsumer;
        } else {
            Objects.requireNonNull(intConsumer);
            ahVar2 = new ah() { // from class: com.google.android.libraries.navigation.internal.aex.ae
                @Override // com.google.android.libraries.navigation.internal.aex.ah
                public final /* synthetic */ ah a(ah ahVar3) {
                    return ag.a(this, ahVar3);
                }

                @Override // java.util.function.IntConsumer
                public final /* synthetic */ void accept(int i7) {
                    ag.d(this, i7);
                }

                @Override // java.util.function.Consumer
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    ag.g();
                    return null;
                }

                @Override // com.google.android.libraries.navigation.internal.aex.ah
                public final /* synthetic */ ah b(IntConsumer intConsumer2) {
                    return ag.b(this, intConsumer2);
                }

                @Override // com.google.android.libraries.navigation.internal.aex.ah
                public final void c(byte b7) {
                    intConsumer.accept(b7);
                }

                @Override // com.google.android.libraries.navigation.internal.aex.ah
                public final /* synthetic */ void d(Byte b7) {
                    ag.e(this, b7);
                }

                @Override // java.util.function.Consumer
                public final /* bridge */ /* synthetic */ void accept(Object obj) {
                    d((Byte) obj);
                }

                @Override // java.util.function.IntConsumer
                public final /* bridge */ /* synthetic */ IntConsumer andThen(IntConsumer intConsumer2) {
                    return b(intConsumer2);
                }
            };
        }
        return ahVar.a(ahVar2);
    }

    @Deprecated
    public static void d(ah ahVar, int i7) {
        ahVar.c(com.google.android.libraries.navigation.internal.aew.f.a(i7));
    }

    @Deprecated
    public static void e(ah ahVar, Byte b7) {
        ahVar.c(b7.byteValue());
    }

    @Deprecated
    public static void g() {
        throw new NoSuchMethodError();
    }
}
