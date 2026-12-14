package org.joda.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class n extends f6.e implements p, Cloneable, Serializable {
    private static final long serialVersionUID = 2852608688135209575L;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private c f59729g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f59730h0;

    public static final class a extends g6.a {
        private static final long serialVersionUID = -4481126543819298617L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n f59731b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private c f59732f0;

        a(n nVar, c cVar) {
            this.f59731b = nVar;
            this.f59732f0 = cVar;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            this.f59731b = (n) objectInputStream.readObject();
            this.f59732f0 = ((d) objectInputStream.readObject()).K(this.f59731b.O());
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeObject(this.f59731b);
            objectOutputStream.writeObject(this.f59732f0.n());
        }

        @Override // g6.a
        protected org.joda.time.a i() {
            return this.f59731b.O();
        }

        @Override // g6.a
        public c j() {
            return this.f59732f0;
        }

        @Override // g6.a
        protected long n() {
            return this.f59731b.G();
        }

        public n q(int i7) {
            this.f59731b.n(j().x(this.f59731b.G(), i7));
            return this.f59731b;
        }
    }

    public n(long j7, DateTimeZone dateTimeZone) {
        super(j7, dateTimeZone);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError("Clone error");
        }
    }

    @Override // f6.e
    public void n(long j7) {
        int i7 = this.f59730h0;
        if (i7 == 1) {
            j7 = this.f59729g0.t(j7);
        } else if (i7 == 2) {
            j7 = this.f59729g0.s(j7);
        } else if (i7 == 3) {
            j7 = this.f59729g0.w(j7);
        } else if (i7 == 4) {
            j7 = this.f59729g0.u(j7);
        } else if (i7 == 5) {
            j7 = this.f59729g0.v(j7);
        }
        super.n(j7);
    }

    public a o(d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("The DateTimeFieldType must not be null");
        }
        c cVarK = dVar.K(O());
        if (cVarK.q()) {
            return new a(this, cVarK);
        }
        throw new IllegalArgumentException("Field '" + dVar + "' is not supported");
    }
}
