package com.google.android.libraries.navigation.internal.afd;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class af {
    public static ag a(final ag agVar, final ag agVar2) {
        Objects.requireNonNull(agVar2);
        return new ag() { // from class: com.google.android.libraries.navigation.internal.afd.ae
            @Override // com.google.android.libraries.navigation.internal.afd.ag
            public final /* synthetic */ ag a(ag agVar3) {
                return af.a(this, agVar3);
            }

            @Override // java.util.function.IntConsumer
            public final /* synthetic */ void accept(int i7) {
                af.d(this, i7);
            }

            @Override // java.util.function.Consumer
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                af.g();
                return null;
            }

            @Override // com.google.android.libraries.navigation.internal.afd.ag
            public final /* synthetic */ ag b(IntConsumer intConsumer) {
                return af.b(this, intConsumer);
            }

            @Override // com.google.android.libraries.navigation.internal.afd.ag
            public final /* synthetic */ void c(Short sh) {
                af.f(this, sh);
            }

            @Override // com.google.android.libraries.navigation.internal.afd.ag
            public final void d(short s6) {
                agVar.d(s6);
                agVar2.d(s6);
            }

            @Override // java.util.function.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
                c((Short) obj);
            }

            @Override // java.util.function.IntConsumer
            public final /* bridge */ /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return b(intConsumer);
            }
        };
    }

    public static ag b(ag agVar, final IntConsumer intConsumer) {
        ag agVar2;
        if (intConsumer instanceof ag) {
            agVar2 = (ag) intConsumer;
        } else {
            Objects.requireNonNull(intConsumer);
            agVar2 = new ag() { // from class: com.google.android.libraries.navigation.internal.afd.ad
                @Override // com.google.android.libraries.navigation.internal.afd.ag
                public final /* synthetic */ ag a(ag agVar3) {
                    return af.a(this, agVar3);
                }

                @Override // java.util.function.IntConsumer
                public final /* synthetic */ void accept(int i7) {
                    af.d(this, i7);
                }

                @Override // java.util.function.Consumer
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    af.g();
                    return null;
                }

                @Override // com.google.android.libraries.navigation.internal.afd.ag
                public final /* synthetic */ ag b(IntConsumer intConsumer2) {
                    return af.b(this, intConsumer2);
                }

                @Override // com.google.android.libraries.navigation.internal.afd.ag
                public final /* synthetic */ void c(Short sh) {
                    af.f(this, sh);
                }

                @Override // com.google.android.libraries.navigation.internal.afd.ag
                public final void d(short s6) {
                    intConsumer.accept(s6);
                }

                @Override // java.util.function.Consumer
                public final /* bridge */ /* synthetic */ void accept(Object obj) {
                    c((Short) obj);
                }

                @Override // java.util.function.IntConsumer
                public final /* bridge */ /* synthetic */ IntConsumer andThen(IntConsumer intConsumer2) {
                    return b(intConsumer2);
                }
            };
        }
        return agVar.a(agVar2);
    }

    @Deprecated
    public static void d(ag agVar, int i7) {
        agVar.d(com.google.android.libraries.navigation.internal.aew.f.c(i7));
    }

    @Deprecated
    public static void f(ag agVar, Short sh) {
        agVar.d(sh.shortValue());
    }

    @Deprecated
    public static void g() {
        throw new NoSuchMethodError();
    }
}
