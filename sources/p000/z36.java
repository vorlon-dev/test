package p000;

import android.content.Context;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Pair;
import com.google.android.gms.internal.measurement.AbstractC0536a;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z36 {

    /* JADX INFO: renamed from: i */
    public static final v45 f20279i = new v45(14, (byte) 0);

    /* JADX INFO: renamed from: j */
    public static final z26 f20280j;

    /* JADX INFO: renamed from: a */
    public volatile C2635p f20281a;

    /* JADX INFO: renamed from: b */
    public final ay5 f20282b;

    /* JADX INFO: renamed from: c */
    public final String f20283c;

    /* JADX INFO: renamed from: d */
    public final String f20284d;

    /* JADX INFO: renamed from: e */
    public final boolean f20285e;

    /* JADX INFO: renamed from: f */
    public final xr1 f20286f;

    /* JADX INFO: renamed from: g */
    public final C2658pf f20287g;

    /* JADX INFO: renamed from: h */
    public final j56 f20288h;

    static {
        wc5 wc5Var = wc5.f18228c;
        int i = xr1.f19133c;
        f20280j = new z26(wc5Var, false, bn3.f1643y);
    }

    public z36(ay5 ay5Var, z26 z26Var) {
        this.f20282b = ay5Var;
        Context context = ay5Var.f1217b;
        String str = z26Var.f20261d;
        if (str == null) {
            str = (String) z26Var.f20258a.apply(context);
            z26Var.f20261d = str;
        }
        this.f20283c = str;
        this.f20284d = "";
        this.f20285e = z26Var.f20259b;
        this.f20286f = z26Var.f20260c;
        this.f20281a = null;
        this.f20287g = new C2658pf(1);
        this.f20288h = new j56(ay5Var, str);
    }

    /* JADX INFO: renamed from: a */
    public final C2635p m11878a() {
        C2635p c2635p;
        C2635p c2635p2 = this.f20281a;
        if (c2635p2 != null) {
            return c2635p2;
        }
        synchronized (this) {
            try {
                c2635p = this.f20281a;
                if (c2635p == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                    try {
                        C2635p c2635pM6312a = this.f20288h.m6312a();
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                        int i = ((tj3) c2635pM6312a.f13042e).f16148c - 2;
                        if (i == 15 || i == 16) {
                            c2635p = c2635pM6312a;
                        } else {
                            ay5 ay5Var = this.f20282b;
                            ay5Var.f1222g.m11490a();
                            if (this.f20285e || this.f20288h.m6313b() || !((String) c2635pM6312a.f13039b).isEmpty()) {
                                final int i2 = 3;
                                ay5Var.m1297a().execute(new Runnable(this) { // from class: e36

                                    /* JADX INFO: renamed from: b */
                                    public final /* synthetic */ z36 f4062b;

                                    {
                                        this.f4062b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z;
                                        jc4 jc4Var;
                                        p16 p16Var;
                                        ListenableFuture listenableFuture;
                                        C2502m c2502mM10542b;
                                        int i3 = i2;
                                        int i4 = 0;
                                        z36 z36Var = this.f4062b;
                                        switch (i3) {
                                            case 0:
                                                z36Var.m11879b();
                                                return;
                                            case 1:
                                                ay5 ay5Var2 = z36Var.f20282b;
                                                String str = z36Var.f20283c;
                                                x96 x96Var = n46.f10971a;
                                                jc4 jc4Var2 = jc4.f8338w;
                                                Context context = ay5Var2.f1217b;
                                                Pattern pattern = r66.f14619a;
                                                C0017ab c0017ab = new C0017ab(context);
                                                c0017ab.m301q("phenotype");
                                                c0017ab.m305u("all_accounts.pb");
                                                Uri uriM306v = c0017ab.m306v();
                                                if (uriM306v == null) {
                                                    C0522cg.m1954n("Null uri");
                                                    return;
                                                }
                                                p16 p16VarM8722u = p16.m8722u();
                                                if (p16VarM8722u == null) {
                                                    C0522cg.m1954n("Null schema");
                                                    return;
                                                }
                                                x96 x96Var2 = n46.f10971a;
                                                x96Var2.getClass();
                                                of3 of3Var = new of3(x96Var2);
                                                fr1 fr1Var = ir1.f7484b;
                                                um3 um3Var = um3.f17079e;
                                                p76 p76Var = new p76(uriM306v, p16VarM8722u, of3Var, um3Var);
                                                w92 w92Var = n46.f10973c;
                                                if (w92Var == null) {
                                                    synchronized (n46.f10972b) {
                                                        try {
                                                            w92Var = n46.f10973c;
                                                            if (w92Var == null) {
                                                                HashMap map = new HashMap();
                                                                um2 um2VarM1297a = ay5Var2.m1297a();
                                                                l66 l66Var = (l66) ay5Var2.f1221f.get();
                                                                z = true;
                                                                m86 m86Var = m86.f10419a;
                                                                jd1.m6437l("singleproc", "There is already a factory registered for the ID %s", !map.containsKey("singleproc"));
                                                                map.put("singleproc", m86Var);
                                                                w92 w92Var2 = new w92(um2VarM1297a, l66Var, map);
                                                                n46.f10973c = w92Var2;
                                                                w92Var = w92Var2;
                                                            } else {
                                                                z = true;
                                                            }
                                                        } catch (Throwable th) {
                                                            throw th;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    ay5Var2 = ay5Var2;
                                                    z = true;
                                                }
                                                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) w92Var.f18165b;
                                                Pair pairCreate = (Pair) concurrentHashMap.get(uriM306v);
                                                if (pairCreate == null) {
                                                    jd1.m6437l(uriM306v, "Uri must be hierarchical: %s", uriM306v.isHierarchical());
                                                    String lastPathSegment = uriM306v.getLastPathSegment();
                                                    if (lastPathSegment == null) {
                                                        lastPathSegment = "";
                                                    }
                                                    int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                                                    jd1.m6437l(uriM306v, "Uri extension must be .pb: %s", (iLastIndexOf == -1 ? "" : lastPathSegment.substring(iLastIndexOf + 1)).equals("pb"));
                                                    m86 m86Var2 = (m86) ((HashMap) w92Var.f18166c).get("singleproc");
                                                    jd1.m6437l("singleproc", "No XDataStoreVariantFactory registered for ID %s", m86Var2 != null ? z : false);
                                                    String lastPathSegment2 = uriM306v.getLastPathSegment();
                                                    String strSubstring = lastPathSegment2 != null ? lastPathSegment2 : "";
                                                    int iLastIndexOf2 = strSubstring.lastIndexOf(46);
                                                    if (iLastIndexOf2 != -1) {
                                                        strSubstring = strSubstring.substring(0, iLastIndexOf2);
                                                    }
                                                    C2505m2 c2505m2M10629g = va1.m10629g(va1.m10626d(uriM306v), (qz5) w92Var.f18169f, vm0.f17763a);
                                                    Executor executor = (Executor) w92Var.f18167d;
                                                    l66 l66Var2 = (l66) w92Var.f18168e;
                                                    m86Var2.getClass();
                                                    z96 z96Var = new z96(p16VarM8722u, o95.m8016a());
                                                    yq1 yq1VarM10626d = va1.m10626d(uriM306v);
                                                    jc4Var = jc4Var2;
                                                    p06 p06Var = new p06(6);
                                                    C0483bl c0483bl = new C0483bl();
                                                    c0483bl.f1614h = new Object();
                                                    p16Var = p16VarM8722u;
                                                    c0483bl.f1615i = new bm0(8);
                                                    c0483bl.f1616j = null;
                                                    c0483bl.f1607a = strSubstring;
                                                    c0483bl.f1608b = va1.m10627e(yq1VarM10626d);
                                                    c0483bl.f1609c = z96Var;
                                                    c0483bl.f1610d = new vw3(executor);
                                                    c0483bl.f1611e = l66Var2;
                                                    c0483bl.f1612f = of3Var;
                                                    c0483bl.f1613g = p06Var;
                                                    d86 d86Var = new d86(c0483bl, c2505m2M10629g);
                                                    if (!um3Var.isEmpty()) {
                                                        u46 u46Var = new u46(z ? 1 : 0, um3Var, executor);
                                                        synchronized (d86Var.f3521g) {
                                                            d86Var.f3523i.add(u46Var);
                                                        }
                                                    }
                                                    pairCreate = Pair.create(d86Var, p76Var);
                                                    Pair pair = (Pair) concurrentHashMap.putIfAbsent(uriM306v, pairCreate);
                                                    if (pair != null) {
                                                        pairCreate = pair;
                                                    }
                                                    break;
                                                } else {
                                                    jc4Var = jc4Var2;
                                                    p16Var = p16VarM8722u;
                                                }
                                                d86 d86Var2 = (d86) pairCreate.first;
                                                p76 p76Var2 = (p76) pairCreate.second;
                                                if (p76Var.equals(p76Var2)) {
                                                    C2547n2 c2547n2M2928a = d86Var2.m2928a(new eh2(str, 3), ay5Var2.m1297a());
                                                    c2547n2M2928a.mo2193a(new l36(z36Var, c2547n2M2928a, 0), ay5Var2.m1297a());
                                                    return;
                                                }
                                                String strM11787p = AbstractC3062yw.m11787p("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", p16.class.getSimpleName(), uriM306v);
                                                jd1.m6437l("uri", strM11787p, uriM306v.equals(p76Var2.f13212a));
                                                jd1.m6437l("schema", strM11787p, p16Var.equals(p76Var2.f13213b));
                                                jd1.m6437l("handler", strM11787p, of3Var.equals(p76Var2.f13214c));
                                                jd1.m6437l("migrations", strM11787p, um3Var.equals(p76Var2.f13215d));
                                                Object obj = jc4Var;
                                                jd1.m6437l("variantConfig", strM11787p, obj.equals(obj));
                                                C0522cg.m1952l(AbstractC3062yw.m11787p(strM11787p, "unknown"));
                                                return;
                                            case 2:
                                                y46 y46Var = z36Var.f20282b.f1224i;
                                                boolean z2 = z36Var.f20285e;
                                                n36 n36Var = n36.f10958a;
                                                f56 f56Var = (f56) y46Var.f19392c.get();
                                                if (f56Var == null && !z2) {
                                                    yq1 yq1Var = yq1.f19927b;
                                                    return;
                                                }
                                                if ((y46Var.f19394e & 64) == 0) {
                                                    CopyOnWriteArrayList copyOnWriteArrayList = y46Var.f19395f;
                                                    synchronized (copyOnWriteArrayList) {
                                                        try {
                                                            int i5 = y46Var.f19394e;
                                                            if ((i5 & 64) == 0) {
                                                                copyOnWriteArrayList.add(n36Var);
                                                                y46Var.f19394e = i5 | 64;
                                                            }
                                                        } catch (Throwable th2) {
                                                            throw th2;
                                                        }
                                                        break;
                                                    }
                                                }
                                                if (y46Var.f19397h == null) {
                                                    synchronized (y46Var.f19396g) {
                                                        try {
                                                            if (y46Var.f19397h == null) {
                                                                if (f56Var == null) {
                                                                    f56Var = w46.f18063a;
                                                                }
                                                                Context context2 = y46Var.f19390a;
                                                                if (AbstractC0536a.m2050b(context2)) {
                                                                    C2502m c2502mM10543a = ((uz5) y46Var.f19393d.get()).m10543a(new kx4(y46Var, f56Var));
                                                                    y46Var.f19397h = c2502mM10543a;
                                                                    listenableFuture = c2502mM10543a;
                                                                } else {
                                                                    RunnableC2539mv runnableC2539mv = RunnableC2539mv.f10816c;
                                                                    x94 x94Var = y46Var.f19391b;
                                                                    C2505m2 c2505m2M10629g2 = va1.m10629g(AbstractC0536a.m2049a(context2, Executors.callable(runnableC2539mv, null), (Executor) x94Var.get()), new u46(i4, y46Var, f56Var), (Executor) x94Var.get());
                                                                    y46Var.f19397h = c2505m2M10629g2;
                                                                    listenableFuture = c2505m2M10629g2;
                                                                }
                                                                listenableFuture.mo2193a(new k35(listenableFuture, 11), (Executor) y46Var.f19391b.get());
                                                            }
                                                        } catch (Throwable th3) {
                                                            throw th3;
                                                        }
                                                        break;
                                                    }
                                                    return;
                                                }
                                                return;
                                            default:
                                                C2635p c2635pM11878a = z36Var.m11878a();
                                                String str2 = (String) c2635pM11878a.f13039b;
                                                ay5 ay5Var3 = z36Var.f20282b;
                                                x94 x94Var2 = ay5Var3.f1219d;
                                                h56 h56VarM11491b = ay5Var3.f1222g.m11491b();
                                                boolean z3 = h56VarM11491b.f6381i;
                                                if (h56VarM11491b.f6382j) {
                                                    if (vx5.m10777r(str2) && !z3) {
                                                        yq1 yq1Var2 = yq1.f19927b;
                                                        return;
                                                    }
                                                    yy5 yy5VarM3252u = dz5.m3252u();
                                                    tj3 tj3Var = (tj3) c2635pM11878a.f13042e;
                                                    int i6 = tj3Var.f16147b;
                                                    az5 az5VarM2835t = cz5.m2835t();
                                                    az5VarM2835t.m11220c();
                                                    ((cz5) az5VarM2835t.f18811b).m2836u(i6);
                                                    int i7 = tj3Var.f16148c;
                                                    az5VarM2835t.m11220c();
                                                    ((cz5) az5VarM2835t.f18811b).m2837v(i7);
                                                    cz5 cz5Var = (cz5) az5VarM2835t.m11222e();
                                                    yy5VarM3252u.m11220c();
                                                    ((dz5) yy5VarM3252u.f18811b).m3255w(cz5Var);
                                                    if (!vx5.m10777r(str2)) {
                                                        yy5VarM3252u.m11220c();
                                                        ((dz5) yy5VarM3252u.f18811b).m3254v(str2);
                                                    }
                                                    if (z3) {
                                                        String str3 = z36Var.f20283c;
                                                        yy5VarM3252u.m11220c();
                                                        ((dz5) yy5VarM3252u.f18811b).m3256x(str3);
                                                    }
                                                    uz5 uz5Var = (uz5) x94Var2.get();
                                                    dz5 dz5Var = (dz5) yy5VarM3252u.m11222e();
                                                    tw5 tw5Var = uz5Var.f17378a;
                                                    nc4 nc4VarM7717b = nc4.m7717b();
                                                    nc4VarM7717b.f11100d = new f55(dz5Var, 12);
                                                    nc4VarM7717b.f11097a = new sw0[]{im4.f7315f};
                                                    nc4VarM7717b.f11098b = false;
                                                    c2502mM10542b = uz5.m10542b(tw5Var.m1432b(0, nc4VarM7717b.m7718a()).continueWithTask(vm0.f17763a, new se3(23, tw5Var, dz5Var)));
                                                } else {
                                                    if (vx5.m10777r(str2)) {
                                                        yq1 yq1Var3 = yq1.f19927b;
                                                        return;
                                                    }
                                                    uz5 uz5Var2 = (uz5) x94Var2.get();
                                                    uz5Var2.getClass();
                                                    str2.getClass();
                                                    c2502mM10542b = uz5.m10542b(uz5Var2.f17378a.m10163c(str2));
                                                }
                                                va1.m10623a(c2502mM10542b, pz5.class, new j36(z36Var, i4), ay5Var3.m1297a());
                                                return;
                                        }
                                    }
                                });
                                ay5Var.f1216a.m6491u((v85) c2635pM6312a.f13040c, this.f20286f, this.f20283c);
                                if (!this.f20284d.equals("")) {
                                    final int i3 = 1;
                                    ay5Var.m1297a().execute(new Runnable(this) { // from class: e36

                                        /* JADX INFO: renamed from: b */
                                        public final /* synthetic */ z36 f4062b;

                                        {
                                            this.f4062b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z;
                                            jc4 jc4Var;
                                            p16 p16Var;
                                            ListenableFuture listenableFuture;
                                            C2502m c2502mM10542b;
                                            int i4 = i3;
                                            int i5 = 0;
                                            z36 z36Var = this.f4062b;
                                            switch (i4) {
                                                case 0:
                                                    z36Var.m11879b();
                                                    return;
                                                case 1:
                                                    ay5 ay5Var2 = z36Var.f20282b;
                                                    String str = z36Var.f20283c;
                                                    x96 x96Var = n46.f10971a;
                                                    jc4 jc4Var2 = jc4.f8338w;
                                                    Context context = ay5Var2.f1217b;
                                                    Pattern pattern = r66.f14619a;
                                                    C0017ab c0017ab = new C0017ab(context);
                                                    c0017ab.m301q("phenotype");
                                                    c0017ab.m305u("all_accounts.pb");
                                                    Uri uriM306v = c0017ab.m306v();
                                                    if (uriM306v == null) {
                                                        C0522cg.m1954n("Null uri");
                                                        return;
                                                    }
                                                    p16 p16VarM8722u = p16.m8722u();
                                                    if (p16VarM8722u == null) {
                                                        C0522cg.m1954n("Null schema");
                                                        return;
                                                    }
                                                    x96 x96Var2 = n46.f10971a;
                                                    x96Var2.getClass();
                                                    of3 of3Var = new of3(x96Var2);
                                                    fr1 fr1Var = ir1.f7484b;
                                                    um3 um3Var = um3.f17079e;
                                                    p76 p76Var = new p76(uriM306v, p16VarM8722u, of3Var, um3Var);
                                                    w92 w92Var = n46.f10973c;
                                                    if (w92Var == null) {
                                                        synchronized (n46.f10972b) {
                                                            try {
                                                                w92Var = n46.f10973c;
                                                                if (w92Var == null) {
                                                                    HashMap map = new HashMap();
                                                                    um2 um2VarM1297a = ay5Var2.m1297a();
                                                                    l66 l66Var = (l66) ay5Var2.f1221f.get();
                                                                    z = true;
                                                                    m86 m86Var = m86.f10419a;
                                                                    jd1.m6437l("singleproc", "There is already a factory registered for the ID %s", !map.containsKey("singleproc"));
                                                                    map.put("singleproc", m86Var);
                                                                    w92 w92Var2 = new w92(um2VarM1297a, l66Var, map);
                                                                    n46.f10973c = w92Var2;
                                                                    w92Var = w92Var2;
                                                                } else {
                                                                    z = true;
                                                                }
                                                            } catch (Throwable th) {
                                                                throw th;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        ay5Var2 = ay5Var2;
                                                        z = true;
                                                    }
                                                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) w92Var.f18165b;
                                                    Pair pairCreate = (Pair) concurrentHashMap.get(uriM306v);
                                                    if (pairCreate == null) {
                                                        jd1.m6437l(uriM306v, "Uri must be hierarchical: %s", uriM306v.isHierarchical());
                                                        String lastPathSegment = uriM306v.getLastPathSegment();
                                                        if (lastPathSegment == null) {
                                                            lastPathSegment = "";
                                                        }
                                                        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                                                        jd1.m6437l(uriM306v, "Uri extension must be .pb: %s", (iLastIndexOf == -1 ? "" : lastPathSegment.substring(iLastIndexOf + 1)).equals("pb"));
                                                        m86 m86Var2 = (m86) ((HashMap) w92Var.f18166c).get("singleproc");
                                                        jd1.m6437l("singleproc", "No XDataStoreVariantFactory registered for ID %s", m86Var2 != null ? z : false);
                                                        String lastPathSegment2 = uriM306v.getLastPathSegment();
                                                        String strSubstring = lastPathSegment2 != null ? lastPathSegment2 : "";
                                                        int iLastIndexOf2 = strSubstring.lastIndexOf(46);
                                                        if (iLastIndexOf2 != -1) {
                                                            strSubstring = strSubstring.substring(0, iLastIndexOf2);
                                                        }
                                                        C2505m2 c2505m2M10629g = va1.m10629g(va1.m10626d(uriM306v), (qz5) w92Var.f18169f, vm0.f17763a);
                                                        Executor executor = (Executor) w92Var.f18167d;
                                                        l66 l66Var2 = (l66) w92Var.f18168e;
                                                        m86Var2.getClass();
                                                        z96 z96Var = new z96(p16VarM8722u, o95.m8016a());
                                                        yq1 yq1VarM10626d = va1.m10626d(uriM306v);
                                                        jc4Var = jc4Var2;
                                                        p06 p06Var = new p06(6);
                                                        C0483bl c0483bl = new C0483bl();
                                                        c0483bl.f1614h = new Object();
                                                        p16Var = p16VarM8722u;
                                                        c0483bl.f1615i = new bm0(8);
                                                        c0483bl.f1616j = null;
                                                        c0483bl.f1607a = strSubstring;
                                                        c0483bl.f1608b = va1.m10627e(yq1VarM10626d);
                                                        c0483bl.f1609c = z96Var;
                                                        c0483bl.f1610d = new vw3(executor);
                                                        c0483bl.f1611e = l66Var2;
                                                        c0483bl.f1612f = of3Var;
                                                        c0483bl.f1613g = p06Var;
                                                        d86 d86Var = new d86(c0483bl, c2505m2M10629g);
                                                        if (!um3Var.isEmpty()) {
                                                            u46 u46Var = new u46(z ? 1 : 0, um3Var, executor);
                                                            synchronized (d86Var.f3521g) {
                                                                d86Var.f3523i.add(u46Var);
                                                            }
                                                        }
                                                        pairCreate = Pair.create(d86Var, p76Var);
                                                        Pair pair = (Pair) concurrentHashMap.putIfAbsent(uriM306v, pairCreate);
                                                        if (pair != null) {
                                                            pairCreate = pair;
                                                        }
                                                        break;
                                                    } else {
                                                        jc4Var = jc4Var2;
                                                        p16Var = p16VarM8722u;
                                                    }
                                                    d86 d86Var2 = (d86) pairCreate.first;
                                                    p76 p76Var2 = (p76) pairCreate.second;
                                                    if (p76Var.equals(p76Var2)) {
                                                        C2547n2 c2547n2M2928a = d86Var2.m2928a(new eh2(str, 3), ay5Var2.m1297a());
                                                        c2547n2M2928a.mo2193a(new l36(z36Var, c2547n2M2928a, 0), ay5Var2.m1297a());
                                                        return;
                                                    }
                                                    String strM11787p = AbstractC3062yw.m11787p("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", p16.class.getSimpleName(), uriM306v);
                                                    jd1.m6437l("uri", strM11787p, uriM306v.equals(p76Var2.f13212a));
                                                    jd1.m6437l("schema", strM11787p, p16Var.equals(p76Var2.f13213b));
                                                    jd1.m6437l("handler", strM11787p, of3Var.equals(p76Var2.f13214c));
                                                    jd1.m6437l("migrations", strM11787p, um3Var.equals(p76Var2.f13215d));
                                                    Object obj = jc4Var;
                                                    jd1.m6437l("variantConfig", strM11787p, obj.equals(obj));
                                                    C0522cg.m1952l(AbstractC3062yw.m11787p(strM11787p, "unknown"));
                                                    return;
                                                case 2:
                                                    y46 y46Var = z36Var.f20282b.f1224i;
                                                    boolean z2 = z36Var.f20285e;
                                                    n36 n36Var = n36.f10958a;
                                                    f56 f56Var = (f56) y46Var.f19392c.get();
                                                    if (f56Var == null && !z2) {
                                                        yq1 yq1Var = yq1.f19927b;
                                                        return;
                                                    }
                                                    if ((y46Var.f19394e & 64) == 0) {
                                                        CopyOnWriteArrayList copyOnWriteArrayList = y46Var.f19395f;
                                                        synchronized (copyOnWriteArrayList) {
                                                            try {
                                                                int i6 = y46Var.f19394e;
                                                                if ((i6 & 64) == 0) {
                                                                    copyOnWriteArrayList.add(n36Var);
                                                                    y46Var.f19394e = i6 | 64;
                                                                }
                                                            } catch (Throwable th2) {
                                                                throw th2;
                                                            }
                                                            break;
                                                        }
                                                    }
                                                    if (y46Var.f19397h == null) {
                                                        synchronized (y46Var.f19396g) {
                                                            try {
                                                                if (y46Var.f19397h == null) {
                                                                    if (f56Var == null) {
                                                                        f56Var = w46.f18063a;
                                                                    }
                                                                    Context context2 = y46Var.f19390a;
                                                                    if (AbstractC0536a.m2050b(context2)) {
                                                                        C2502m c2502mM10543a = ((uz5) y46Var.f19393d.get()).m10543a(new kx4(y46Var, f56Var));
                                                                        y46Var.f19397h = c2502mM10543a;
                                                                        listenableFuture = c2502mM10543a;
                                                                    } else {
                                                                        RunnableC2539mv runnableC2539mv = RunnableC2539mv.f10816c;
                                                                        x94 x94Var = y46Var.f19391b;
                                                                        C2505m2 c2505m2M10629g2 = va1.m10629g(AbstractC0536a.m2049a(context2, Executors.callable(runnableC2539mv, null), (Executor) x94Var.get()), new u46(i5, y46Var, f56Var), (Executor) x94Var.get());
                                                                        y46Var.f19397h = c2505m2M10629g2;
                                                                        listenableFuture = c2505m2M10629g2;
                                                                    }
                                                                    listenableFuture.mo2193a(new k35(listenableFuture, 11), (Executor) y46Var.f19391b.get());
                                                                }
                                                            } catch (Throwable th3) {
                                                                throw th3;
                                                            }
                                                            break;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    C2635p c2635pM11878a = z36Var.m11878a();
                                                    String str2 = (String) c2635pM11878a.f13039b;
                                                    ay5 ay5Var3 = z36Var.f20282b;
                                                    x94 x94Var2 = ay5Var3.f1219d;
                                                    h56 h56VarM11491b = ay5Var3.f1222g.m11491b();
                                                    boolean z3 = h56VarM11491b.f6381i;
                                                    if (h56VarM11491b.f6382j) {
                                                        if (vx5.m10777r(str2) && !z3) {
                                                            yq1 yq1Var2 = yq1.f19927b;
                                                            return;
                                                        }
                                                        yy5 yy5VarM3252u = dz5.m3252u();
                                                        tj3 tj3Var = (tj3) c2635pM11878a.f13042e;
                                                        int i7 = tj3Var.f16147b;
                                                        az5 az5VarM2835t = cz5.m2835t();
                                                        az5VarM2835t.m11220c();
                                                        ((cz5) az5VarM2835t.f18811b).m2836u(i7);
                                                        int i8 = tj3Var.f16148c;
                                                        az5VarM2835t.m11220c();
                                                        ((cz5) az5VarM2835t.f18811b).m2837v(i8);
                                                        cz5 cz5Var = (cz5) az5VarM2835t.m11222e();
                                                        yy5VarM3252u.m11220c();
                                                        ((dz5) yy5VarM3252u.f18811b).m3255w(cz5Var);
                                                        if (!vx5.m10777r(str2)) {
                                                            yy5VarM3252u.m11220c();
                                                            ((dz5) yy5VarM3252u.f18811b).m3254v(str2);
                                                        }
                                                        if (z3) {
                                                            String str3 = z36Var.f20283c;
                                                            yy5VarM3252u.m11220c();
                                                            ((dz5) yy5VarM3252u.f18811b).m3256x(str3);
                                                        }
                                                        uz5 uz5Var = (uz5) x94Var2.get();
                                                        dz5 dz5Var = (dz5) yy5VarM3252u.m11222e();
                                                        tw5 tw5Var = uz5Var.f17378a;
                                                        nc4 nc4VarM7717b = nc4.m7717b();
                                                        nc4VarM7717b.f11100d = new f55(dz5Var, 12);
                                                        nc4VarM7717b.f11097a = new sw0[]{im4.f7315f};
                                                        nc4VarM7717b.f11098b = false;
                                                        c2502mM10542b = uz5.m10542b(tw5Var.m1432b(0, nc4VarM7717b.m7718a()).continueWithTask(vm0.f17763a, new se3(23, tw5Var, dz5Var)));
                                                    } else {
                                                        if (vx5.m10777r(str2)) {
                                                            yq1 yq1Var3 = yq1.f19927b;
                                                            return;
                                                        }
                                                        uz5 uz5Var2 = (uz5) x94Var2.get();
                                                        uz5Var2.getClass();
                                                        str2.getClass();
                                                        c2502mM10542b = uz5.m10542b(uz5Var2.f17378a.m10163c(str2));
                                                    }
                                                    va1.m10623a(c2502mM10542b, pz5.class, new j36(z36Var, i5), ay5Var3.m1297a());
                                                    return;
                                            }
                                        }
                                    });
                                }
                                if (this.f20288h.m6313b()) {
                                    final int i4 = 2;
                                    ay5Var.m1297a().execute(new Runnable(this) { // from class: e36

                                        /* JADX INFO: renamed from: b */
                                        public final /* synthetic */ z36 f4062b;

                                        {
                                            this.f4062b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z;
                                            jc4 jc4Var;
                                            p16 p16Var;
                                            ListenableFuture listenableFuture;
                                            C2502m c2502mM10542b;
                                            int i5 = i4;
                                            int i6 = 0;
                                            z36 z36Var = this.f4062b;
                                            switch (i5) {
                                                case 0:
                                                    z36Var.m11879b();
                                                    return;
                                                case 1:
                                                    ay5 ay5Var2 = z36Var.f20282b;
                                                    String str = z36Var.f20283c;
                                                    x96 x96Var = n46.f10971a;
                                                    jc4 jc4Var2 = jc4.f8338w;
                                                    Context context = ay5Var2.f1217b;
                                                    Pattern pattern = r66.f14619a;
                                                    C0017ab c0017ab = new C0017ab(context);
                                                    c0017ab.m301q("phenotype");
                                                    c0017ab.m305u("all_accounts.pb");
                                                    Uri uriM306v = c0017ab.m306v();
                                                    if (uriM306v == null) {
                                                        C0522cg.m1954n("Null uri");
                                                        return;
                                                    }
                                                    p16 p16VarM8722u = p16.m8722u();
                                                    if (p16VarM8722u == null) {
                                                        C0522cg.m1954n("Null schema");
                                                        return;
                                                    }
                                                    x96 x96Var2 = n46.f10971a;
                                                    x96Var2.getClass();
                                                    of3 of3Var = new of3(x96Var2);
                                                    fr1 fr1Var = ir1.f7484b;
                                                    um3 um3Var = um3.f17079e;
                                                    p76 p76Var = new p76(uriM306v, p16VarM8722u, of3Var, um3Var);
                                                    w92 w92Var = n46.f10973c;
                                                    if (w92Var == null) {
                                                        synchronized (n46.f10972b) {
                                                            try {
                                                                w92Var = n46.f10973c;
                                                                if (w92Var == null) {
                                                                    HashMap map = new HashMap();
                                                                    um2 um2VarM1297a = ay5Var2.m1297a();
                                                                    l66 l66Var = (l66) ay5Var2.f1221f.get();
                                                                    z = true;
                                                                    m86 m86Var = m86.f10419a;
                                                                    jd1.m6437l("singleproc", "There is already a factory registered for the ID %s", !map.containsKey("singleproc"));
                                                                    map.put("singleproc", m86Var);
                                                                    w92 w92Var2 = new w92(um2VarM1297a, l66Var, map);
                                                                    n46.f10973c = w92Var2;
                                                                    w92Var = w92Var2;
                                                                } else {
                                                                    z = true;
                                                                }
                                                            } catch (Throwable th) {
                                                                throw th;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        ay5Var2 = ay5Var2;
                                                        z = true;
                                                    }
                                                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) w92Var.f18165b;
                                                    Pair pairCreate = (Pair) concurrentHashMap.get(uriM306v);
                                                    if (pairCreate == null) {
                                                        jd1.m6437l(uriM306v, "Uri must be hierarchical: %s", uriM306v.isHierarchical());
                                                        String lastPathSegment = uriM306v.getLastPathSegment();
                                                        if (lastPathSegment == null) {
                                                            lastPathSegment = "";
                                                        }
                                                        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                                                        jd1.m6437l(uriM306v, "Uri extension must be .pb: %s", (iLastIndexOf == -1 ? "" : lastPathSegment.substring(iLastIndexOf + 1)).equals("pb"));
                                                        m86 m86Var2 = (m86) ((HashMap) w92Var.f18166c).get("singleproc");
                                                        jd1.m6437l("singleproc", "No XDataStoreVariantFactory registered for ID %s", m86Var2 != null ? z : false);
                                                        String lastPathSegment2 = uriM306v.getLastPathSegment();
                                                        String strSubstring = lastPathSegment2 != null ? lastPathSegment2 : "";
                                                        int iLastIndexOf2 = strSubstring.lastIndexOf(46);
                                                        if (iLastIndexOf2 != -1) {
                                                            strSubstring = strSubstring.substring(0, iLastIndexOf2);
                                                        }
                                                        C2505m2 c2505m2M10629g = va1.m10629g(va1.m10626d(uriM306v), (qz5) w92Var.f18169f, vm0.f17763a);
                                                        Executor executor = (Executor) w92Var.f18167d;
                                                        l66 l66Var2 = (l66) w92Var.f18168e;
                                                        m86Var2.getClass();
                                                        z96 z96Var = new z96(p16VarM8722u, o95.m8016a());
                                                        yq1 yq1VarM10626d = va1.m10626d(uriM306v);
                                                        jc4Var = jc4Var2;
                                                        p06 p06Var = new p06(6);
                                                        C0483bl c0483bl = new C0483bl();
                                                        c0483bl.f1614h = new Object();
                                                        p16Var = p16VarM8722u;
                                                        c0483bl.f1615i = new bm0(8);
                                                        c0483bl.f1616j = null;
                                                        c0483bl.f1607a = strSubstring;
                                                        c0483bl.f1608b = va1.m10627e(yq1VarM10626d);
                                                        c0483bl.f1609c = z96Var;
                                                        c0483bl.f1610d = new vw3(executor);
                                                        c0483bl.f1611e = l66Var2;
                                                        c0483bl.f1612f = of3Var;
                                                        c0483bl.f1613g = p06Var;
                                                        d86 d86Var = new d86(c0483bl, c2505m2M10629g);
                                                        if (!um3Var.isEmpty()) {
                                                            u46 u46Var = new u46(z ? 1 : 0, um3Var, executor);
                                                            synchronized (d86Var.f3521g) {
                                                                d86Var.f3523i.add(u46Var);
                                                            }
                                                        }
                                                        pairCreate = Pair.create(d86Var, p76Var);
                                                        Pair pair = (Pair) concurrentHashMap.putIfAbsent(uriM306v, pairCreate);
                                                        if (pair != null) {
                                                            pairCreate = pair;
                                                        }
                                                        break;
                                                    } else {
                                                        jc4Var = jc4Var2;
                                                        p16Var = p16VarM8722u;
                                                    }
                                                    d86 d86Var2 = (d86) pairCreate.first;
                                                    p76 p76Var2 = (p76) pairCreate.second;
                                                    if (p76Var.equals(p76Var2)) {
                                                        C2547n2 c2547n2M2928a = d86Var2.m2928a(new eh2(str, 3), ay5Var2.m1297a());
                                                        c2547n2M2928a.mo2193a(new l36(z36Var, c2547n2M2928a, 0), ay5Var2.m1297a());
                                                        return;
                                                    }
                                                    String strM11787p = AbstractC3062yw.m11787p("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", p16.class.getSimpleName(), uriM306v);
                                                    jd1.m6437l("uri", strM11787p, uriM306v.equals(p76Var2.f13212a));
                                                    jd1.m6437l("schema", strM11787p, p16Var.equals(p76Var2.f13213b));
                                                    jd1.m6437l("handler", strM11787p, of3Var.equals(p76Var2.f13214c));
                                                    jd1.m6437l("migrations", strM11787p, um3Var.equals(p76Var2.f13215d));
                                                    Object obj = jc4Var;
                                                    jd1.m6437l("variantConfig", strM11787p, obj.equals(obj));
                                                    C0522cg.m1952l(AbstractC3062yw.m11787p(strM11787p, "unknown"));
                                                    return;
                                                case 2:
                                                    y46 y46Var = z36Var.f20282b.f1224i;
                                                    boolean z2 = z36Var.f20285e;
                                                    n36 n36Var = n36.f10958a;
                                                    f56 f56Var = (f56) y46Var.f19392c.get();
                                                    if (f56Var == null && !z2) {
                                                        yq1 yq1Var = yq1.f19927b;
                                                        return;
                                                    }
                                                    if ((y46Var.f19394e & 64) == 0) {
                                                        CopyOnWriteArrayList copyOnWriteArrayList = y46Var.f19395f;
                                                        synchronized (copyOnWriteArrayList) {
                                                            try {
                                                                int i7 = y46Var.f19394e;
                                                                if ((i7 & 64) == 0) {
                                                                    copyOnWriteArrayList.add(n36Var);
                                                                    y46Var.f19394e = i7 | 64;
                                                                }
                                                            } catch (Throwable th2) {
                                                                throw th2;
                                                            }
                                                            break;
                                                        }
                                                    }
                                                    if (y46Var.f19397h == null) {
                                                        synchronized (y46Var.f19396g) {
                                                            try {
                                                                if (y46Var.f19397h == null) {
                                                                    if (f56Var == null) {
                                                                        f56Var = w46.f18063a;
                                                                    }
                                                                    Context context2 = y46Var.f19390a;
                                                                    if (AbstractC0536a.m2050b(context2)) {
                                                                        C2502m c2502mM10543a = ((uz5) y46Var.f19393d.get()).m10543a(new kx4(y46Var, f56Var));
                                                                        y46Var.f19397h = c2502mM10543a;
                                                                        listenableFuture = c2502mM10543a;
                                                                    } else {
                                                                        RunnableC2539mv runnableC2539mv = RunnableC2539mv.f10816c;
                                                                        x94 x94Var = y46Var.f19391b;
                                                                        C2505m2 c2505m2M10629g2 = va1.m10629g(AbstractC0536a.m2049a(context2, Executors.callable(runnableC2539mv, null), (Executor) x94Var.get()), new u46(i6, y46Var, f56Var), (Executor) x94Var.get());
                                                                        y46Var.f19397h = c2505m2M10629g2;
                                                                        listenableFuture = c2505m2M10629g2;
                                                                    }
                                                                    listenableFuture.mo2193a(new k35(listenableFuture, 11), (Executor) y46Var.f19391b.get());
                                                                }
                                                            } catch (Throwable th3) {
                                                                throw th3;
                                                            }
                                                            break;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    C2635p c2635pM11878a = z36Var.m11878a();
                                                    String str2 = (String) c2635pM11878a.f13039b;
                                                    ay5 ay5Var3 = z36Var.f20282b;
                                                    x94 x94Var2 = ay5Var3.f1219d;
                                                    h56 h56VarM11491b = ay5Var3.f1222g.m11491b();
                                                    boolean z3 = h56VarM11491b.f6381i;
                                                    if (h56VarM11491b.f6382j) {
                                                        if (vx5.m10777r(str2) && !z3) {
                                                            yq1 yq1Var2 = yq1.f19927b;
                                                            return;
                                                        }
                                                        yy5 yy5VarM3252u = dz5.m3252u();
                                                        tj3 tj3Var = (tj3) c2635pM11878a.f13042e;
                                                        int i8 = tj3Var.f16147b;
                                                        az5 az5VarM2835t = cz5.m2835t();
                                                        az5VarM2835t.m11220c();
                                                        ((cz5) az5VarM2835t.f18811b).m2836u(i8);
                                                        int i9 = tj3Var.f16148c;
                                                        az5VarM2835t.m11220c();
                                                        ((cz5) az5VarM2835t.f18811b).m2837v(i9);
                                                        cz5 cz5Var = (cz5) az5VarM2835t.m11222e();
                                                        yy5VarM3252u.m11220c();
                                                        ((dz5) yy5VarM3252u.f18811b).m3255w(cz5Var);
                                                        if (!vx5.m10777r(str2)) {
                                                            yy5VarM3252u.m11220c();
                                                            ((dz5) yy5VarM3252u.f18811b).m3254v(str2);
                                                        }
                                                        if (z3) {
                                                            String str3 = z36Var.f20283c;
                                                            yy5VarM3252u.m11220c();
                                                            ((dz5) yy5VarM3252u.f18811b).m3256x(str3);
                                                        }
                                                        uz5 uz5Var = (uz5) x94Var2.get();
                                                        dz5 dz5Var = (dz5) yy5VarM3252u.m11222e();
                                                        tw5 tw5Var = uz5Var.f17378a;
                                                        nc4 nc4VarM7717b = nc4.m7717b();
                                                        nc4VarM7717b.f11100d = new f55(dz5Var, 12);
                                                        nc4VarM7717b.f11097a = new sw0[]{im4.f7315f};
                                                        nc4VarM7717b.f11098b = false;
                                                        c2502mM10542b = uz5.m10542b(tw5Var.m1432b(0, nc4VarM7717b.m7718a()).continueWithTask(vm0.f17763a, new se3(23, tw5Var, dz5Var)));
                                                    } else {
                                                        if (vx5.m10777r(str2)) {
                                                            yq1 yq1Var3 = yq1.f19927b;
                                                            return;
                                                        }
                                                        uz5 uz5Var2 = (uz5) x94Var2.get();
                                                        uz5Var2.getClass();
                                                        str2.getClass();
                                                        c2502mM10542b = uz5.m10542b(uz5Var2.f17378a.m10163c(str2));
                                                    }
                                                    va1.m10623a(c2502mM10542b, pz5.class, new j36(z36Var, i6), ay5Var3.m1297a());
                                                    return;
                                            }
                                        }
                                    });
                                }
                                c2635p = c2635pM6312a;
                            } else {
                                final int i5 = 0;
                                ay5Var.m1297a().execute(new Runnable(this) { // from class: e36

                                    /* JADX INFO: renamed from: b */
                                    public final /* synthetic */ z36 f4062b;

                                    {
                                        this.f4062b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z;
                                        jc4 jc4Var;
                                        p16 p16Var;
                                        ListenableFuture listenableFuture;
                                        C2502m c2502mM10542b;
                                        int i6 = i5;
                                        int i7 = 0;
                                        z36 z36Var = this.f4062b;
                                        switch (i6) {
                                            case 0:
                                                z36Var.m11879b();
                                                return;
                                            case 1:
                                                ay5 ay5Var2 = z36Var.f20282b;
                                                String str = z36Var.f20283c;
                                                x96 x96Var = n46.f10971a;
                                                jc4 jc4Var2 = jc4.f8338w;
                                                Context context = ay5Var2.f1217b;
                                                Pattern pattern = r66.f14619a;
                                                C0017ab c0017ab = new C0017ab(context);
                                                c0017ab.m301q("phenotype");
                                                c0017ab.m305u("all_accounts.pb");
                                                Uri uriM306v = c0017ab.m306v();
                                                if (uriM306v == null) {
                                                    C0522cg.m1954n("Null uri");
                                                    return;
                                                }
                                                p16 p16VarM8722u = p16.m8722u();
                                                if (p16VarM8722u == null) {
                                                    C0522cg.m1954n("Null schema");
                                                    return;
                                                }
                                                x96 x96Var2 = n46.f10971a;
                                                x96Var2.getClass();
                                                of3 of3Var = new of3(x96Var2);
                                                fr1 fr1Var = ir1.f7484b;
                                                um3 um3Var = um3.f17079e;
                                                p76 p76Var = new p76(uriM306v, p16VarM8722u, of3Var, um3Var);
                                                w92 w92Var = n46.f10973c;
                                                if (w92Var == null) {
                                                    synchronized (n46.f10972b) {
                                                        try {
                                                            w92Var = n46.f10973c;
                                                            if (w92Var == null) {
                                                                HashMap map = new HashMap();
                                                                um2 um2VarM1297a = ay5Var2.m1297a();
                                                                l66 l66Var = (l66) ay5Var2.f1221f.get();
                                                                z = true;
                                                                m86 m86Var = m86.f10419a;
                                                                jd1.m6437l("singleproc", "There is already a factory registered for the ID %s", !map.containsKey("singleproc"));
                                                                map.put("singleproc", m86Var);
                                                                w92 w92Var2 = new w92(um2VarM1297a, l66Var, map);
                                                                n46.f10973c = w92Var2;
                                                                w92Var = w92Var2;
                                                            } else {
                                                                z = true;
                                                            }
                                                        } catch (Throwable th) {
                                                            throw th;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    ay5Var2 = ay5Var2;
                                                    z = true;
                                                }
                                                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) w92Var.f18165b;
                                                Pair pairCreate = (Pair) concurrentHashMap.get(uriM306v);
                                                if (pairCreate == null) {
                                                    jd1.m6437l(uriM306v, "Uri must be hierarchical: %s", uriM306v.isHierarchical());
                                                    String lastPathSegment = uriM306v.getLastPathSegment();
                                                    if (lastPathSegment == null) {
                                                        lastPathSegment = "";
                                                    }
                                                    int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                                                    jd1.m6437l(uriM306v, "Uri extension must be .pb: %s", (iLastIndexOf == -1 ? "" : lastPathSegment.substring(iLastIndexOf + 1)).equals("pb"));
                                                    m86 m86Var2 = (m86) ((HashMap) w92Var.f18166c).get("singleproc");
                                                    jd1.m6437l("singleproc", "No XDataStoreVariantFactory registered for ID %s", m86Var2 != null ? z : false);
                                                    String lastPathSegment2 = uriM306v.getLastPathSegment();
                                                    String strSubstring = lastPathSegment2 != null ? lastPathSegment2 : "";
                                                    int iLastIndexOf2 = strSubstring.lastIndexOf(46);
                                                    if (iLastIndexOf2 != -1) {
                                                        strSubstring = strSubstring.substring(0, iLastIndexOf2);
                                                    }
                                                    C2505m2 c2505m2M10629g = va1.m10629g(va1.m10626d(uriM306v), (qz5) w92Var.f18169f, vm0.f17763a);
                                                    Executor executor = (Executor) w92Var.f18167d;
                                                    l66 l66Var2 = (l66) w92Var.f18168e;
                                                    m86Var2.getClass();
                                                    z96 z96Var = new z96(p16VarM8722u, o95.m8016a());
                                                    yq1 yq1VarM10626d = va1.m10626d(uriM306v);
                                                    jc4Var = jc4Var2;
                                                    p06 p06Var = new p06(6);
                                                    C0483bl c0483bl = new C0483bl();
                                                    c0483bl.f1614h = new Object();
                                                    p16Var = p16VarM8722u;
                                                    c0483bl.f1615i = new bm0(8);
                                                    c0483bl.f1616j = null;
                                                    c0483bl.f1607a = strSubstring;
                                                    c0483bl.f1608b = va1.m10627e(yq1VarM10626d);
                                                    c0483bl.f1609c = z96Var;
                                                    c0483bl.f1610d = new vw3(executor);
                                                    c0483bl.f1611e = l66Var2;
                                                    c0483bl.f1612f = of3Var;
                                                    c0483bl.f1613g = p06Var;
                                                    d86 d86Var = new d86(c0483bl, c2505m2M10629g);
                                                    if (!um3Var.isEmpty()) {
                                                        u46 u46Var = new u46(z ? 1 : 0, um3Var, executor);
                                                        synchronized (d86Var.f3521g) {
                                                            d86Var.f3523i.add(u46Var);
                                                        }
                                                    }
                                                    pairCreate = Pair.create(d86Var, p76Var);
                                                    Pair pair = (Pair) concurrentHashMap.putIfAbsent(uriM306v, pairCreate);
                                                    if (pair != null) {
                                                        pairCreate = pair;
                                                    }
                                                    break;
                                                } else {
                                                    jc4Var = jc4Var2;
                                                    p16Var = p16VarM8722u;
                                                }
                                                d86 d86Var2 = (d86) pairCreate.first;
                                                p76 p76Var2 = (p76) pairCreate.second;
                                                if (p76Var.equals(p76Var2)) {
                                                    C2547n2 c2547n2M2928a = d86Var2.m2928a(new eh2(str, 3), ay5Var2.m1297a());
                                                    c2547n2M2928a.mo2193a(new l36(z36Var, c2547n2M2928a, 0), ay5Var2.m1297a());
                                                    return;
                                                }
                                                String strM11787p = AbstractC3062yw.m11787p("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", p16.class.getSimpleName(), uriM306v);
                                                jd1.m6437l("uri", strM11787p, uriM306v.equals(p76Var2.f13212a));
                                                jd1.m6437l("schema", strM11787p, p16Var.equals(p76Var2.f13213b));
                                                jd1.m6437l("handler", strM11787p, of3Var.equals(p76Var2.f13214c));
                                                jd1.m6437l("migrations", strM11787p, um3Var.equals(p76Var2.f13215d));
                                                Object obj = jc4Var;
                                                jd1.m6437l("variantConfig", strM11787p, obj.equals(obj));
                                                C0522cg.m1952l(AbstractC3062yw.m11787p(strM11787p, "unknown"));
                                                return;
                                            case 2:
                                                y46 y46Var = z36Var.f20282b.f1224i;
                                                boolean z2 = z36Var.f20285e;
                                                n36 n36Var = n36.f10958a;
                                                f56 f56Var = (f56) y46Var.f19392c.get();
                                                if (f56Var == null && !z2) {
                                                    yq1 yq1Var = yq1.f19927b;
                                                    return;
                                                }
                                                if ((y46Var.f19394e & 64) == 0) {
                                                    CopyOnWriteArrayList copyOnWriteArrayList = y46Var.f19395f;
                                                    synchronized (copyOnWriteArrayList) {
                                                        try {
                                                            int i8 = y46Var.f19394e;
                                                            if ((i8 & 64) == 0) {
                                                                copyOnWriteArrayList.add(n36Var);
                                                                y46Var.f19394e = i8 | 64;
                                                            }
                                                        } catch (Throwable th2) {
                                                            throw th2;
                                                        }
                                                        break;
                                                    }
                                                }
                                                if (y46Var.f19397h == null) {
                                                    synchronized (y46Var.f19396g) {
                                                        try {
                                                            if (y46Var.f19397h == null) {
                                                                if (f56Var == null) {
                                                                    f56Var = w46.f18063a;
                                                                }
                                                                Context context2 = y46Var.f19390a;
                                                                if (AbstractC0536a.m2050b(context2)) {
                                                                    C2502m c2502mM10543a = ((uz5) y46Var.f19393d.get()).m10543a(new kx4(y46Var, f56Var));
                                                                    y46Var.f19397h = c2502mM10543a;
                                                                    listenableFuture = c2502mM10543a;
                                                                } else {
                                                                    RunnableC2539mv runnableC2539mv = RunnableC2539mv.f10816c;
                                                                    x94 x94Var = y46Var.f19391b;
                                                                    C2505m2 c2505m2M10629g2 = va1.m10629g(AbstractC0536a.m2049a(context2, Executors.callable(runnableC2539mv, null), (Executor) x94Var.get()), new u46(i7, y46Var, f56Var), (Executor) x94Var.get());
                                                                    y46Var.f19397h = c2505m2M10629g2;
                                                                    listenableFuture = c2505m2M10629g2;
                                                                }
                                                                listenableFuture.mo2193a(new k35(listenableFuture, 11), (Executor) y46Var.f19391b.get());
                                                            }
                                                        } catch (Throwable th3) {
                                                            throw th3;
                                                        }
                                                        break;
                                                    }
                                                    return;
                                                }
                                                return;
                                            default:
                                                C2635p c2635pM11878a = z36Var.m11878a();
                                                String str2 = (String) c2635pM11878a.f13039b;
                                                ay5 ay5Var3 = z36Var.f20282b;
                                                x94 x94Var2 = ay5Var3.f1219d;
                                                h56 h56VarM11491b = ay5Var3.f1222g.m11491b();
                                                boolean z3 = h56VarM11491b.f6381i;
                                                if (h56VarM11491b.f6382j) {
                                                    if (vx5.m10777r(str2) && !z3) {
                                                        yq1 yq1Var2 = yq1.f19927b;
                                                        return;
                                                    }
                                                    yy5 yy5VarM3252u = dz5.m3252u();
                                                    tj3 tj3Var = (tj3) c2635pM11878a.f13042e;
                                                    int i9 = tj3Var.f16147b;
                                                    az5 az5VarM2835t = cz5.m2835t();
                                                    az5VarM2835t.m11220c();
                                                    ((cz5) az5VarM2835t.f18811b).m2836u(i9);
                                                    int i10 = tj3Var.f16148c;
                                                    az5VarM2835t.m11220c();
                                                    ((cz5) az5VarM2835t.f18811b).m2837v(i10);
                                                    cz5 cz5Var = (cz5) az5VarM2835t.m11222e();
                                                    yy5VarM3252u.m11220c();
                                                    ((dz5) yy5VarM3252u.f18811b).m3255w(cz5Var);
                                                    if (!vx5.m10777r(str2)) {
                                                        yy5VarM3252u.m11220c();
                                                        ((dz5) yy5VarM3252u.f18811b).m3254v(str2);
                                                    }
                                                    if (z3) {
                                                        String str3 = z36Var.f20283c;
                                                        yy5VarM3252u.m11220c();
                                                        ((dz5) yy5VarM3252u.f18811b).m3256x(str3);
                                                    }
                                                    uz5 uz5Var = (uz5) x94Var2.get();
                                                    dz5 dz5Var = (dz5) yy5VarM3252u.m11222e();
                                                    tw5 tw5Var = uz5Var.f17378a;
                                                    nc4 nc4VarM7717b = nc4.m7717b();
                                                    nc4VarM7717b.f11100d = new f55(dz5Var, 12);
                                                    nc4VarM7717b.f11097a = new sw0[]{im4.f7315f};
                                                    nc4VarM7717b.f11098b = false;
                                                    c2502mM10542b = uz5.m10542b(tw5Var.m1432b(0, nc4VarM7717b.m7718a()).continueWithTask(vm0.f17763a, new se3(23, tw5Var, dz5Var)));
                                                } else {
                                                    if (vx5.m10777r(str2)) {
                                                        yq1 yq1Var3 = yq1.f19927b;
                                                        return;
                                                    }
                                                    uz5 uz5Var2 = (uz5) x94Var2.get();
                                                    uz5Var2.getClass();
                                                    str2.getClass();
                                                    c2502mM10542b = uz5.m10542b(uz5Var2.f17378a.m10163c(str2));
                                                }
                                                va1.m10623a(c2502mM10542b, pz5.class, new j36(z36Var, i7), ay5Var3.m1297a());
                                                return;
                                        }
                                    }
                                });
                                c2635p = new C2635p(n56.m7657A(), (tj3) c2635pM6312a.f13042e);
                            }
                        }
                        if (!this.f20285e || ((tj3) c2635p.f13042e).f16148c != 17) {
                            this.f20281a = c2635p;
                        }
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2635p;
    }

    /* JADX INFO: renamed from: b */
    public final void m11879b() {
        j56 j56Var = this.f20288h;
        ay5 ay5Var = j56Var.f8204a;
        uz5 uz5Var = (uz5) ay5Var.f1219d.get();
        String str = j56Var.f8206c;
        uz5Var.getClass();
        str.getClass();
        tw5 tw5Var = uz5Var.f17378a;
        nc4 nc4VarM7717b = nc4.m7717b();
        nc4VarM7717b.f11100d = new ll5(str, 8);
        C2547n2 c2547n2M10628f = va1.m10628f(uz5.m10542b(tw5Var.m1432b(0, nc4VarM7717b.m7718a()).continueWith(vm0.f17763a, new dp5(29))), wc5.f18229d, ay5Var.m1297a());
        int i = 1;
        j36 j36Var = new j36(j56Var, i);
        ay5 ay5Var2 = this.f20282b;
        va1.m10629g(c2547n2M10628f, j36Var, ay5Var2.m1297a()).mo2193a(new l36(this, c2547n2M10628f, i), ay5Var2.m1297a());
    }
}
