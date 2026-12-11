package p000;

import io.ktor.sse.ServerSentEventKt;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class kf1 {

    /* JADX INFO: renamed from: a */
    public static final Logger f9158a = Logger.getLogger(kf1.class.getName());

    /* JADX INFO: renamed from: b */
    public static final Set f9159b = Collections.unmodifiableSet(EnumSet.of(i64.OK, i64.INVALID_ARGUMENT, i64.NOT_FOUND, i64.ALREADY_EXISTS, i64.FAILED_PRECONDITION, i64.ABORTED, i64.OUT_OF_RANGE, i64.DATA_LOSS));

    /* JADX INFO: renamed from: c */
    public static final al2 f9160c;

    /* JADX INFO: renamed from: d */
    public static final al2 f9161d;

    /* JADX INFO: renamed from: e */
    public static final dl2 f9162e;

    /* JADX INFO: renamed from: f */
    public static final al2 f9163f;

    /* JADX INFO: renamed from: g */
    public static final dl2 f9164g;

    /* JADX INFO: renamed from: h */
    public static final al2 f9165h;

    /* JADX INFO: renamed from: i */
    public static final al2 f9166i;

    /* JADX INFO: renamed from: j */
    public static final al2 f9167j;

    /* JADX INFO: renamed from: k */
    public static final al2 f9168k;

    /* JADX INFO: renamed from: l */
    public static final long f9169l;

    /* JADX INFO: renamed from: m */
    public static final xh3 f9170m;

    /* JADX INFO: renamed from: n */
    public static final C3108zu f9171n;

    /* JADX INFO: renamed from: o */
    public static final hf1 f9172o;

    /* JADX INFO: renamed from: p */
    public static final jg1 f9173p;

    /* JADX INFO: renamed from: q */
    public static final jc4 f9174q;

    /* JADX INFO: renamed from: r */
    public static final if1 f9175r;

    static {
        Charset.forName("US-ASCII");
        f9160c = new al2("grpc-timeout", new xp0(18));
        jg1 jg1Var = fl2.f5120d;
        f9161d = new al2("grpc-encoding", jg1Var);
        f9162e = xy1.m11428a("grpc-accept-encoding", new sn5(17));
        f9163f = new al2("content-encoding", jg1Var);
        f9164g = xy1.m11428a("accept-encoding", new sn5(17));
        f9165h = new al2("content-length", jg1Var);
        f9166i = new al2("content-type", jg1Var);
        f9167j = new al2("te", jg1Var);
        f9168k = new al2("user-agent", jg1Var);
        C3113zx.f20802c.getClass();
        f9169l = 20000000000L;
        f9170m = new xh3();
        f9171n = new C3108zu("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
        f9172o = new hf1();
        f9173p = new jg1(17);
        f9174q = new jc4(17);
        f9175r = new if1(0);
    }

    /* JADX INFO: renamed from: a */
    public static URI m6753a(String str) {
        String str2;
        jd1.m6448t(str, "authority");
        try {
            str2 = str;
            try {
                return new URI(null, str2, null, null, null);
            } catch (URISyntaxException e) {
                e = e;
                throw new IllegalArgumentException("Invalid authority: ".concat(str2), e);
            }
        } catch (URISyntaxException e2) {
            e = e2;
            str2 = str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6754b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            f9158a.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: c */
    public static nz1[] m6755c(C0447av c0447av, fl2 fl2Var, int i, boolean z) {
        List list = c0447av.f1117f;
        int size = list.size();
        nz1[] nz1VarArr = new nz1[size + 1];
        C0447av c0447av2 = C0447av.f1111j;
        C1338e c1338e = new C1338e(c0447av, i, z);
        for (int i2 = 0; i2 < list.size(); i2++) {
            nz1VarArr[i2] = ((m00) list.get(i2)).mo1603a(c1338e, fl2Var);
        }
        nz1VarArr[size] = f9172o;
        return nz1VarArr;
    }

    /* JADX INFO: renamed from: d */
    public static String m6756d(InetSocketAddress inetSocketAddress) {
        try {
            return (String) InetSocketAddress.class.getMethod("getHostString", null).invoke(inetSocketAddress, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return inetSocketAddress.getHostName();
        }
    }

    /* JADX INFO: renamed from: e */
    public static ad4 m6757e(String str) {
        Boolean bool = Boolean.TRUE;
        String.format(Locale.ROOT, str, 0);
        return new ad4(Executors.defaultThreadFactory(), str, new AtomicLong(0L), bool);
    }

    /* JADX INFO: renamed from: f */
    public static n00 m6758f(k92 k92Var, boolean z) {
        ez1 ez1Var;
        rl5 rl5Var = k92Var.f9030a;
        j64 j64Var = k92Var.f9032c;
        if (rl5Var == null) {
            ez1Var = null;
        } else {
            iz1 iz1Var = (iz1) rl5Var.mo3080o();
            ez1Var = iz1Var.f7665v;
            if (ez1Var == null) {
                iz1Var.f7654k.execute(new az1(iz1Var, 1));
                ez1Var = null;
            }
        }
        if (ez1Var != null) {
            m00 m00Var = k92Var.f9031b;
            return m00Var == null ? ez1Var : new lw0(m00Var, ez1Var);
        }
        if (!j64Var.m6332f()) {
            if (k92Var.f9033d) {
                return new lw0(m6760h(j64Var), k00.f8819c);
            }
            if (!z) {
                return new lw0(m6760h(j64Var), k00.f8817a);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0029  */
    /* JADX WARN: Code duplicated, block: B:25:0x0035  */
    /* JADX INFO: renamed from: g */
    public static j64 m6759g(int i) {
        i64 i64Var;
        if ((i >= 100 && i < 200) || i == 400) {
            i64Var = i64.INTERNAL;
        } else if (i == 401) {
            i64Var = i64.UNAUTHENTICATED;
        } else if (i == 403) {
            i64Var = i64.PERMISSION_DENIED;
        } else if (i == 404) {
            i64Var = i64.UNIMPLEMENTED;
        } else if (i == 429) {
            i64Var = i64.UNAVAILABLE;
        } else if (i != 431) {
            switch (i) {
                case 502:
                case 503:
                case 504:
                    i64Var = i64.UNAVAILABLE;
                    break;
                default:
                    i64Var = i64.UNKNOWN;
                    break;
            }
        } else {
            i64Var = i64.INTERNAL;
        }
        return i64Var.m4823a().m6334h("HTTP status code " + i);
    }

    /* JADX INFO: renamed from: h */
    public static j64 m6760h(j64 j64Var) {
        jd1.m6441n(j64Var != null);
        if (!f9159b.contains(j64Var.f8230a)) {
            return j64Var;
        }
        return j64.f8226n.m6334h("Inappropriate status code from control plane: " + j64Var.f8230a + ServerSentEventKt.SPACE + j64Var.f8231b).m6333g(j64Var.f8232c);
    }
}
