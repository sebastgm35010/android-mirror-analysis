package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class LazyFieldLite {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteString f51550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExtensionRegistryLite f51551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f51552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected volatile MessageLite f51553d;

    protected void a(MessageLite messageLite) {
        if (this.f51553d != null) {
            return;
        }
        synchronized (this) {
            if (this.f51553d != null) {
                return;
            }
            try {
                if (this.f51550a != null) {
                    this.f51553d = (MessageLite) messageLite.getParserForType().c(this.f51550a, this.f51551b);
                } else {
                    this.f51553d = messageLite;
                }
            } catch (IOException unused) {
            }
        }
    }

    public int b() {
        return this.f51552c ? this.f51553d.getSerializedSize() : this.f51550a.size();
    }

    public MessageLite c(MessageLite messageLite) {
        a(messageLite);
        return this.f51553d;
    }

    public MessageLite d(MessageLite messageLite) {
        MessageLite messageLite2 = this.f51553d;
        this.f51553d = messageLite;
        this.f51550a = null;
        this.f51552c = true;
        return messageLite2;
    }
}
