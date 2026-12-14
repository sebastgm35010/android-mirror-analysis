package com.google.android.libraries.navigation.internal.adh;

import com.google.android.libraries.navigation.internal.adh.b;
import com.google.android.libraries.navigation.internal.adh.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b<MessageType extends c<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> implements cx {
    public static void n(Iterable iterable, List list) {
        ca.e(iterable);
        if (!(iterable instanceof cj)) {
            if (iterable instanceof dh) {
                list.addAll((Collection) iterable);
                return;
            }
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    int size2 = list.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            throw new NullPointerException(str);
                        }
                        list.remove(size2);
                    }
                } else {
                    list.add(obj);
                }
            }
            return;
        }
        List listA = ((cj) iterable).a();
        cj cjVar = (cj) list;
        int size3 = list.size();
        for (Object obj2 : listA) {
            if (obj2 == null) {
                String str2 = "Element at index " + (cjVar.size() - size3) + " is null.";
                int size4 = cjVar.size();
                while (true) {
                    size4--;
                    if (size4 < size3) {
                        throw new NullPointerException(str2);
                    }
                    cjVar.remove(size4);
                }
            } else if (obj2 instanceof x) {
                cjVar.b();
            } else if (obj2 instanceof byte[]) {
                x.t((byte[]) obj2);
                cjVar.b();
            } else {
                cjVar.add((String) obj2);
            }
        }
    }

    @Override // 
    public abstract b j();

    protected abstract b k(c cVar);

    @Override // com.google.android.libraries.navigation.internal.adh.cx
    public final /* bridge */ /* synthetic */ cx l(cy cyVar) {
        if (ah().getClass().isInstance(cyVar)) {
            return k((c) cyVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cx
    public final /* bridge */ /* synthetic */ cx m(byte[] bArr, ar arVar) throws cc {
        return q(bArr, bArr.length, arVar);
    }

    /* JADX INFO: renamed from: o */
    public abstract void p(ac acVar, ar arVar) throws IOException;

    @Override // com.google.android.libraries.navigation.internal.adh.cx
    public /* bridge */ /* synthetic */ void p(ac acVar, ar arVar) throws IOException {
        throw null;
    }

    public b q(byte[] bArr, int i7, ar arVar) throws cc {
        throw null;
    }
}
