package p000;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class j64 {

    /* JADX INFO: renamed from: d */
    public static final List f8216d;

    /* JADX INFO: renamed from: e */
    public static final j64 f8217e;

    /* JADX INFO: renamed from: f */
    public static final j64 f8218f;

    /* JADX INFO: renamed from: g */
    public static final j64 f8219g;

    /* JADX INFO: renamed from: h */
    public static final j64 f8220h;

    /* JADX INFO: renamed from: i */
    public static final j64 f8221i;

    /* JADX INFO: renamed from: j */
    public static final j64 f8222j;

    /* JADX INFO: renamed from: k */
    public static final j64 f8223k;

    /* JADX INFO: renamed from: l */
    public static final j64 f8224l;

    /* JADX INFO: renamed from: m */
    public static final j64 f8225m;

    /* JADX INFO: renamed from: n */
    public static final j64 f8226n;

    /* JADX INFO: renamed from: o */
    public static final j64 f8227o;

    /* JADX INFO: renamed from: p */
    public static final dl2 f8228p;

    /* JADX INFO: renamed from: q */
    public static final dl2 f8229q;

    /* JADX INFO: renamed from: a */
    public final i64 f8230a;

    /* JADX INFO: renamed from: b */
    public final String f8231b;

    /* JADX INFO: renamed from: c */
    public final Throwable f8232c;

    static {
        TreeMap treeMap = new TreeMap();
        for (i64 i64Var : i64.values()) {
            j64 j64Var = (j64) treeMap.put(Integer.valueOf(i64Var.f7010a), new j64(i64Var, null, null));
            if (j64Var != null) {
                throw new IllegalStateException("Code value duplication between " + j64Var.f8230a.name() + " & " + i64Var.name());
            }
        }
        f8216d = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        f8217e = i64.OK.m4823a();
        f8218f = i64.CANCELLED.m4823a();
        f8219g = i64.UNKNOWN.m4823a();
        i64.INVALID_ARGUMENT.m4823a();
        f8220h = i64.DEADLINE_EXCEEDED.m4823a();
        i64.NOT_FOUND.m4823a();
        i64.ALREADY_EXISTS.m4823a();
        f8221i = i64.PERMISSION_DENIED.m4823a();
        f8222j = i64.UNAUTHENTICATED.m4823a();
        f8223k = i64.RESOURCE_EXHAUSTED.m4823a();
        f8224l = i64.FAILED_PRECONDITION.m4823a();
        i64.ABORTED.m4823a();
        i64.OUT_OF_RANGE.m4823a();
        f8225m = i64.UNIMPLEMENTED.m4823a();
        f8226n = i64.INTERNAL.m4823a();
        f8227o = i64.UNAVAILABLE.m4823a();
        i64.DATA_LOSS.m4823a();
        f8228p = new dl2("grpc-status", false, new sn5(28));
        f8229q = new dl2("grpc-message", false, new sn5(4));
    }

    public j64(i64 i64Var, String str, Throwable th) {
        jd1.m6448t(i64Var, "code");
        this.f8230a = i64Var;
        this.f8231b = str;
        this.f8232c = th;
    }

    /* JADX INFO: renamed from: c */
    public static String m6327c(j64 j64Var) {
        String str = j64Var.f8231b;
        i64 i64Var = j64Var.f8230a;
        if (str == null) {
            return i64Var.toString();
        }
        return i64Var + ": " + j64Var.f8231b;
    }

    /* JADX INFO: renamed from: d */
    public static j64 m6328d(int i) {
        if (i >= 0) {
            List list = f8216d;
            if (i < list.size()) {
                return (j64) list.get(i);
            }
        }
        return f8219g.m6334h("Unknown code " + i);
    }

    /* JADX INFO: renamed from: e */
    public static j64 m6329e(Throwable th) {
        jd1.m6448t(th, "t");
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof k64) {
                return ((k64) cause).f8974a;
            }
            if (cause instanceof m64) {
                return ((m64) cause).f10377a;
            }
        }
        return f8219g.m6333g(th);
    }

    /* JADX INFO: renamed from: a */
    public final m64 m6330a() {
        return new m64(this, null);
    }

    /* JADX INFO: renamed from: b */
    public final j64 m6331b(String str) {
        Throwable th = this.f8232c;
        String str2 = this.f8231b;
        i64 i64Var = this.f8230a;
        return str2 == null ? new j64(i64Var, str, th) : new j64(i64Var, ba0.m1375n(str2, "\n", str), th);
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6332f() {
        return i64.OK == this.f8230a;
    }

    /* JADX INFO: renamed from: g */
    public final j64 m6333g(Throwable th) {
        return tx3.m10184l(this.f8232c, th) ? this : new j64(this.f8230a, this.f8231b, th);
    }

    /* JADX INFO: renamed from: h */
    public final j64 m6334h(String str) {
        return tx3.m10184l(this.f8231b, str) ? this : new j64(this.f8230a, str, this.f8232c);
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f8230a.name(), "code");
        u11VarM9565A.m10230b(this.f8231b, "description");
        Throwable th = this.f8232c;
        Object string = th;
        if (th != null) {
            Object obj = yd4.f19614a;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
        }
        u11VarM9565A.m10230b(string, "cause");
        return u11VarM9565A.toString();
    }
}
