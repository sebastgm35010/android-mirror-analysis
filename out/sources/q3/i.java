package q3;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f60033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f60034b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f60035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f60036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f60037c;

        public String a() {
            return this.f60036b;
        }

        public String b() {
            return this.f60037c;
        }

        public void c(String str) {
            this.f60036b = str;
        }

        public void d(String str) {
            this.f60037c = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f60035a.equals(aVar.f60035a) && this.f60036b.equals(aVar.f60036b) && this.f60037c.equals(aVar.f60037c);
        }

        public int hashCode() {
            return Objects.hash(this.f60035a, this.f60036b, this.f60037c);
        }
    }

    public List a() {
        return this.f60034b;
    }

    public String b() {
        return this.f60033a;
    }

    public void c(List list) {
        this.f60034b = list;
    }

    public void d(String str) {
        this.f60033a = str;
    }
}
