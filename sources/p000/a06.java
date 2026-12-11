package p000;

import io.ktor.sse.ServerSentEventKt;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a06 implements Comparable {

    /* JADX INFO: renamed from: a */
    public final long f14a;

    /* JADX INFO: renamed from: b */
    public final String f15b;

    /* JADX INFO: renamed from: c */
    public final int f16c;

    /* JADX INFO: renamed from: d */
    public final long f17d;

    /* JADX INFO: renamed from: e */
    public final Object f18e;

    /* JADX INFO: renamed from: f */
    public final RuntimeException f19f;

    public a06(int i, long j, long j2, Object obj, String str) {
        jd1.m6441n(((j > 0L ? 1 : (j == 0L ? 0 : -1)) == 0) == (str != null));
        this.f14a = j;
        this.f15b = str;
        this.f16c = i;
        this.f17d = j2;
        this.f18e = obj;
        if (i != 5) {
            this.f19f = null;
            return;
        }
        if (obj == null) {
            this.f19f = new NullPointerException("Null stringOrBytes");
        } else if ((obj instanceof byte[]) || (obj instanceof v85)) {
            this.f19f = null;
        } else {
            this.f19f = new RuntimeException("Wrong stringOrBytes type: ".concat(String.valueOf(obj.getClass())));
        }
    }

    /* JADX INFO: renamed from: a */
    public final Object m5a() {
        int i = this.f16c;
        if (i == 0) {
            return Boolean.FALSE;
        }
        if (i == 1) {
            return Boolean.TRUE;
        }
        long j = this.f17d;
        if (i == 2) {
            return Long.valueOf(j);
        }
        if (i == 3) {
            return Double.valueOf(Double.longBitsToDouble(j));
        }
        Object obj = this.f18e;
        if (i == 4) {
            obj.getClass();
            return obj;
        }
        if (i != 5) {
            C0522cg.m1948h("Impossible, this was validated when parsed or created");
            return null;
        }
        obj.getClass();
        try {
            return obj instanceof byte[] ? (byte[]) obj : ((v85) obj).m10622j();
        } catch (Throwable th) {
            RuntimeException runtimeException = this.f19f;
            if (runtimeException != null) {
                th.addSuppressed(runtimeException);
            }
            throw th;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a06 a06Var = (a06) obj;
        long j = a06Var.f14a;
        long j2 = this.f14a;
        int iCompare = Long.compare(j2, j);
        if (iCompare != 0) {
            return iCompare;
        }
        if (j2 != 0) {
            return 0;
        }
        String str = this.f15b;
        str.getClass();
        String str2 = a06Var.f15b;
        str2.getClass();
        return str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a06)) {
            return false;
        }
        a06 a06Var = (a06) obj;
        return this.f14a == a06Var.f14a && Objects.equals(this.f15b, a06Var.f15b);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f14a), this.f15b);
    }

    public final String toString() {
        String string = this.f15b;
        if (string == null) {
            string = Long.toString(this.f14a);
        }
        String strValueOf = String.valueOf(m5a());
        return n32.m7636l(new StringBuilder(String.valueOf(string).length() + 1 + strValueOf.length()), string, ServerSentEventKt.COLON, strValueOf);
    }
}
