package p000;

import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.io.StringReader;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rn0 extends u30 {

    /* JADX INFO: renamed from: o0 */
    public static final Logger f14893o0;

    /* JADX INFO: renamed from: p0 */
    public static final Set f14894p0;

    /* JADX INFO: renamed from: q0 */
    public static final boolean f14895q0;

    /* JADX INFO: renamed from: r0 */
    public static final boolean f14896r0;

    /* JADX INFO: renamed from: s0 */
    public static final boolean f14897s0;

    /* JADX INFO: renamed from: t0 */
    public static String f14898t0;

    /* JADX INFO: renamed from: W */
    public final xh3 f14899W;

    /* JADX INFO: renamed from: Z */
    public final String f14902Z;

    /* JADX INFO: renamed from: a0 */
    public final String f14903a0;

    /* JADX INFO: renamed from: b0 */
    public final int f14904b0;

    /* JADX INFO: renamed from: c0 */
    public final q14 f14905c0;

    /* JADX INFO: renamed from: d0 */
    public final long f14906d0;

    /* JADX INFO: renamed from: e0 */
    public final dd0 f14907e0;

    /* JADX INFO: renamed from: f0 */
    public final p64 f14908f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f14909g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f14910h0;

    /* JADX INFO: renamed from: i0 */
    public Executor f14911i0;

    /* JADX INFO: renamed from: j0 */
    public final boolean f14912j0;

    /* JADX INFO: renamed from: k0 */
    public final st3 f14913k0;

    /* JADX INFO: renamed from: l0 */
    public boolean f14914l0;

    /* JADX INFO: renamed from: m0 */
    public pd6 f14915m0;

    /* JADX INFO: renamed from: X */
    public final Random f14900X = new Random();

    /* JADX INFO: renamed from: n0 */
    public volatile int f14916n0 = 1;

    /* JADX INFO: renamed from: Y */
    public final AtomicReference f14901Y = new AtomicReference();

    static {
        Logger logger = Logger.getLogger(rn0.class.getName());
        f14893o0 = logger;
        f14894p0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        f14895q0 = Boolean.parseBoolean(property);
        f14896r0 = Boolean.parseBoolean(property2);
        f14897s0 = Boolean.parseBoolean(property3);
        try {
            try {
                try {
                    if (Class.forName("e12", true, rn0.class.getClassLoader()).asSubclass(e12.class).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (Exception e) {
                    logger.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e);
                }
            } catch (Exception e2) {
                logger.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e2);
            }
        } catch (ClassCastException e3) {
            logger.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e3);
        } catch (ClassNotFoundException e4) {
            logger.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e4);
        }
    }

    public rn0(String str, ir2 ir2Var, q14 q14Var, p64 p64Var, boolean z) {
        jd1.m6448t(ir2Var, "args");
        this.f14905c0 = q14Var;
        URI uriCreate = URI.create("//".concat(str));
        jd1.m6437l(str, "Invalid DNS name: %s", uriCreate.getHost() != null);
        String authority = uriCreate.getAuthority();
        jd1.m6449u(authority, uriCreate, "nameUri (%s) doesn't have an authority");
        this.f14902Z = authority;
        this.f14903a0 = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this.f14904b0 = ir2Var.f7485a;
        } else {
            this.f14904b0 = uriCreate.getPort();
        }
        xh3 xh3Var = ir2Var.f7486b;
        jd1.m6448t(xh3Var, "proxyDetector");
        this.f14899W = xh3Var;
        long nanos = 0;
        if (!z) {
            String property = System.getProperty("networkaddress.cache.ttl");
            long j = 30;
            if (property != null) {
                try {
                    j = Long.parseLong(property);
                } catch (NumberFormatException unused) {
                    f14893o0.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                }
            }
            nanos = j > 0 ? TimeUnit.SECONDS.toNanos(j) : j;
        }
        this.f14906d0 = nanos;
        this.f14908f0 = p64Var;
        dd0 dd0Var = ir2Var.f7487c;
        jd1.m6448t(dd0Var, "syncContext");
        this.f14907e0 = dd0Var;
        wf2 wf2Var = ir2Var.f7491g;
        this.f14911i0 = wf2Var;
        this.f14912j0 = wf2Var == null;
        st3 st3Var = ir2Var.f7488d;
        jd1.m6448t(st3Var, "serviceConfigParser");
        this.f14913k0 = st3Var;
    }

    /* JADX INFO: renamed from: B0 */
    public static Map m9611B0(Map map, Random random, String str) {
        for (Map.Entry entry : map.entrySet()) {
            oq4.m8579S(entry, "Bad key: %s", f14894p0.contains(entry.getKey()));
        }
        List listM2983Y = dc0.m2983Y("clientLanguage", map);
        if (listM2983Y != null && !listM2983Y.isEmpty()) {
            Iterator it = listM2983Y.iterator();
            while (it.hasNext()) {
                if ("java".equalsIgnoreCase((String) it.next())) {
                }
            }
            return null;
        }
        Double dM2984Z = dc0.m2984Z("percentage", map);
        if (dM2984Z != null) {
            int iIntValue = dM2984Z.intValue();
            oq4.m8579S(dM2984Z, "Bad percentage: %s", iIntValue >= 0 && iIntValue <= 100);
            if (random.nextInt(100) >= iIntValue) {
                return null;
            }
        }
        List listM2983Y2 = dc0.m2983Y("clientHostname", map);
        if (listM2983Y2 != null && !listM2983Y2.isEmpty()) {
            Iterator it2 = listM2983Y2.iterator();
            while (it2.hasNext()) {
                if (((String) it2.next()).equals(str)) {
                }
            }
            return null;
        }
        Map mapM2986b0 = dc0.m2986b0("serviceConfig", map);
        if (mapM2986b0 != null) {
            return mapM2986b0;
        }
        throw new j40(String.format("key '%s' missing in '%s'", map, "serviceConfig"), 10);
    }

    /* JADX INFO: renamed from: C0 */
    public static ArrayList m9612C0() {
        List<String> list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.startsWith("grpc_config=")) {
                String strSubstring = str.substring(12);
                Logger logger = i32.f6942a;
                l32 l32Var = new l32(new StringReader(strSubstring));
                try {
                    Object objM4803a = i32.m4803a(l32Var);
                    try {
                        l32Var.close();
                    } catch (IOException e) {
                        logger.log(Level.WARNING, "Failed to close", (Throwable) e);
                    }
                    if (!(objM4803a instanceof List)) {
                        throw new ClassCastException("wrong type " + objM4803a);
                    }
                    List list2 = (List) objM4803a;
                    dc0.m2971L(list2);
                    arrayList.addAll(list2);
                } catch (Throwable th) {
                    try {
                        l32Var.close();
                    } catch (IOException e2) {
                        logger.log(Level.WARNING, "Failed to close", (Throwable) e2);
                    }
                    throw th;
                }
            } else {
                f14893o0.log(Level.FINE, "Ignoring non service config {0}", new Object[]{str});
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: A0 */
    public final lx4 m9613A0() {
        jr2 jr2Var;
        jr2 jr2Var2;
        List listM10167E;
        jr2 jr2Var3;
        String str = this.f14903a0;
        lx4 lx4Var = new lx4(11);
        try {
            lx4Var.f10256c = m9615E0();
            if (!f14897s0) {
                return lx4Var;
            }
            List list = Collections.EMPTY_LIST;
            boolean z = false;
            if (f14895q0) {
                if ("localhost".equalsIgnoreCase(str)) {
                    z = f14896r0;
                } else if (!str.contains(ServerSentEventKt.COLON)) {
                    boolean z2 = true;
                    for (int i = 0; i < str.length(); i++) {
                        char cCharAt = str.charAt(i);
                        if (cCharAt != '.') {
                            z2 &= cCharAt >= '0' && cCharAt <= '9';
                        }
                    }
                    z = !z2;
                }
            }
            Object jr2Var4 = null;
            if (z && this.f14901Y.get() != null) {
                xh2.m11303i();
                return null;
            }
            if (list.isEmpty()) {
                f14893o0.log(Level.FINE, "No TXT records found for {0}", new Object[]{str});
            } else {
                Random random = this.f14900X;
                if (f14898t0 == null) {
                    try {
                        f14898t0 = InetAddress.getLocalHost().getHostName();
                    } catch (UnknownHostException e) {
                        qg1.m9205m(e);
                        return null;
                    }
                }
                String str2 = f14898t0;
                try {
                    Iterator it = m9612C0().iterator();
                    Map mapM9611B0 = null;
                    while (it.hasNext()) {
                        try {
                            mapM9611B0 = m9611B0((Map) it.next(), random, str2);
                            if (mapM9611B0 != null) {
                                break;
                            }
                        } catch (RuntimeException e2) {
                            jr2Var = new jr2(j64.f8219g.m6334h("failed to pick service config choice").m6333g(e2));
                        }
                    }
                    jr2Var = mapM9611B0 == null ? null : new jr2(mapM9611B0);
                } catch (IOException | RuntimeException e3) {
                    jr2Var = new jr2(j64.f8219g.m6334h("failed to parse TXT records").m6333g(e3));
                }
                if (jr2Var != null) {
                    j64 j64Var = jr2Var.f8631a;
                    if (j64Var != null) {
                        jr2Var4 = new jr2(j64Var);
                    } else {
                        Map map = (Map) jr2Var.f8632b;
                        st3 st3Var = this.f14913k0;
                        st3Var.getClass();
                        try {
                            wx4 wx4Var = st3Var.f15692d;
                            wx4Var.getClass();
                            if (map != null) {
                                try {
                                    listM10167E = tx3.m10167E(tx3.m10187o(map));
                                } catch (RuntimeException e4) {
                                    jr2Var3 = new jr2(j64.f8219g.m6334h("can't parse load balancer configuration").m6333g(e4));
                                }
                            } else {
                                listM10167E = null;
                            }
                            jr2Var3 = (listM10167E == null || listM10167E.isEmpty()) ? null : tx3.m10165C(listM10167E, (q92) wx4Var.f18595b);
                            if (jr2Var3 != null) {
                                j64 j64Var2 = jr2Var3.f8631a;
                                if (j64Var2 != null) {
                                    jr2Var4 = new jr2(j64Var2);
                                } else {
                                    jr2Var4 = jr2Var3.f8632b;
                                }
                            }
                            jr2Var2 = new jr2(lg2.m7191a(map, st3Var.f15689a, st3Var.f15690b, st3Var.f15691c, jr2Var4));
                        } catch (RuntimeException e5) {
                            jr2Var2 = new jr2(j64.f8219g.m6334h("failed to parse service config").m6333g(e5));
                        }
                        jr2Var4 = jr2Var2;
                    }
                }
            }
            lx4Var.f10257d = jr2Var4;
            return lx4Var;
        } catch (Exception e6) {
            lx4Var.f10255b = j64.f8227o.m6334h("Unable to resolve host " + str).m6333g(e6);
            return lx4Var;
        }
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: B */
    public final String mo8925B() {
        return this.f14902Z;
    }

    /* JADX INFO: renamed from: D0 */
    public final void m9614D0() {
        if (this.f14914l0 || this.f14910h0) {
            return;
        }
        if (this.f14909g0) {
            long j = this.f14906d0;
            if (j != 0 && (j <= 0 || this.f14908f0.m8756a() <= j)) {
                return;
            }
        }
        this.f14914l0 = true;
        this.f14911i0.execute(new t45(this, this.f14915m0));
    }

    /* JADX INFO: renamed from: E0 */
    public final List m9615E0() {
        try {
            try {
                int i = this.f14916n0;
                String str = this.f14903a0;
                if (i == 0) {
                    throw null;
                }
                List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
                ArrayList arrayList = new ArrayList(listUnmodifiableList.size());
                Iterator it = listUnmodifiableList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new ls0(new InetSocketAddress((InetAddress) it.next(), this.f14904b0)));
                }
                return Collections.unmodifiableList(arrayList);
            } catch (Exception e) {
                Object obj = yd4.f19614a;
                if (e instanceof RuntimeException) {
                    throw ((RuntimeException) e);
                }
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                f14893o0.log(Level.FINE, "Address resolution failure", (Throwable) null);
            }
            throw th;
        }
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: O */
    public final void mo8926O() {
        jd1.m6401A(this.f14915m0 != null, "not started");
        m9614D0();
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: Q */
    public final void mo8927Q() {
        if (this.f14910h0) {
            return;
        }
        this.f14910h0 = true;
        Executor executor = this.f14911i0;
        if (executor == null || !this.f14912j0) {
            return;
        }
        r14.m9440b(this.f14905c0, executor);
        this.f14911i0 = null;
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: R */
    public final void mo8928R(pd6 pd6Var) {
        jd1.m6401A(this.f14915m0 == null, "already started");
        if (this.f14912j0) {
            this.f14911i0 = (Executor) r14.m9439a(this.f14905c0);
        }
        this.f14915m0 = pd6Var;
        m9614D0();
    }
}
