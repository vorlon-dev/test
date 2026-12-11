package p000;

import java.net.SocketAddress;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hb3 extends o92 {

    /* JADX INFO: renamed from: o */
    public static final Logger f6482o = Logger.getLogger(hb3.class.getName());

    /* JADX INFO: renamed from: f */
    public final gk5 f6483f;

    /* JADX INFO: renamed from: h */
    public fz1 f6485h;

    /* JADX INFO: renamed from: k */
    public wx4 f6488k;

    /* JADX INFO: renamed from: l */
    public x60 f6489l;

    /* JADX INFO: renamed from: m */
    public x60 f6490m;

    /* JADX INFO: renamed from: n */
    public final boolean f6491n;

    /* JADX INFO: renamed from: g */
    public final HashMap f6484g = new HashMap();

    /* JADX INFO: renamed from: i */
    public int f6486i = 0;

    /* JADX INFO: renamed from: j */
    public boolean f6487j = true;

    public hb3(gk5 gk5Var) {
        boolean z = false;
        x60 x60Var = x60.f18736d;
        this.f6489l = x60Var;
        this.f6490m = x60Var;
        Logger logger = kf1.f9158a;
        String property = System.getenv("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS");
        property = property == null ? System.getProperty("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS") : property;
        if (!vx5.m10777r(property) && Boolean.parseBoolean(property)) {
            z = true;
        }
        this.f6491n = z;
        this.f6483f = gk5Var;
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: a */
    public final j64 mo4461a(l92 l92Var) {
        List list;
        x60 x60Var;
        if (this.f6489l == x60.f18737e) {
            return j64.f8224l.m6334h("Already shut down");
        }
        List list2 = l92Var.f9740a;
        C3045yf c3045yf = l92Var.f9741b;
        if (list2.isEmpty()) {
            j64 j64VarM6334h = j64.f8227o.m6334h("NameResolver returned no usable address. addrs=" + list2 + ", attrs=" + c3045yf);
            mo4462c(j64VarM6334h);
            return j64VarM6334h;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (((ls0) it.next()) == null) {
                j64 j64VarM6334h2 = j64.f8227o.m6334h("NameResolver returned address list with null endpoint. addrs=" + list2 + ", attrs=" + c3045yf);
                mo4462c(j64VarM6334h2);
                return j64VarM6334h2;
            }
        }
        this.f6487j = true;
        er1 er1VarM5732i = ir1.m5732i();
        er1VarM5732i.m12029e(list2);
        um3 um3VarM3438g = er1VarM5732i.m3438g();
        fz1 fz1Var = this.f6485h;
        x60 x60Var2 = x60.f18734b;
        if (fz1Var == null) {
            fz1 fz1Var2 = new fz1();
            fz1Var2.f5471a = um3VarM3438g != null ? um3VarM3438g : Collections.EMPTY_LIST;
            this.f6485h = fz1Var2;
        } else if (this.f6489l == x60Var2) {
            SocketAddress socketAddressM3983a = fz1Var.m3983a();
            fz1 fz1Var3 = this.f6485h;
            if (um3VarM3438g != null) {
                list = um3VarM3438g;
            } else {
                fz1Var3.getClass();
                list = Collections.EMPTY_LIST;
            }
            fz1Var3.f5471a = list;
            fz1Var3.f5472b = 0;
            fz1Var3.f5473c = 0;
            if (this.f6485h.m3987e(socketAddressM3983a)) {
                return j64.f8217e;
            }
            fz1 fz1Var4 = this.f6485h;
            fz1Var4.f5472b = 0;
            fz1Var4.f5473c = 0;
        } else {
            fz1Var.f5471a = um3VarM3438g != null ? um3VarM3438g : Collections.EMPTY_LIST;
            fz1Var.f5472b = 0;
            fz1Var.f5473c = 0;
        }
        HashMap map = this.f6484g;
        HashSet<SocketAddress> hashSet = new HashSet(map.keySet());
        HashSet hashSet2 = new HashSet();
        fr1 fr1VarListIterator = um3VarM3438g.listIterator(0);
        while (fr1VarListIterator.hasNext()) {
            hashSet2.addAll(((ls0) fr1VarListIterator.next()).f10154a);
        }
        for (SocketAddress socketAddress : hashSet) {
            if (!hashSet2.contains(socketAddress)) {
                ((gb3) map.remove(socketAddress)).f5744a.mo3082w();
            }
        }
        int size = hashSet.size();
        x60 x60Var3 = x60.f18733a;
        if (size == 0 || (x60Var = this.f6489l) == x60Var3 || x60Var == x60Var2) {
            this.f6489l = x60Var3;
            m4467i(x60Var3, new eb3(k92.f9029e, 0));
            m4465g();
            mo4463e();
        } else {
            x60 x60Var4 = x60.f18736d;
            if (x60Var == x60Var4) {
                m4467i(x60Var4, new fb3(this, this));
            } else if (x60Var == x60.f18735c) {
                m4465g();
                mo4463e();
            }
        }
        return j64.f8217e;
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: c */
    public final void mo4462c(j64 j64Var) {
        HashMap map = this.f6484g;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((gb3) it.next()).f5744a.mo3082w();
        }
        map.clear();
        m4467i(x60.f18735c, new eb3(k92.m6702a(j64Var), 0));
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: e */
    public final void mo4463e() {
        rl5 rl5Var;
        fz1 fz1Var = this.f6485h;
        if (fz1Var == null || !fz1Var.m3985c() || this.f6489l == x60.f18737e) {
            return;
        }
        SocketAddress socketAddressM3983a = this.f6485h.m3983a();
        HashMap map = this.f6484g;
        boolean zContainsKey = map.containsKey(socketAddressM3983a);
        Logger logger = f6482o;
        if (zContainsKey) {
            rl5Var = ((gb3) map.get(socketAddressM3983a)).f5744a;
        } else {
            db3 db3Var = new db3(this);
            j92 j92VarM6366c = j92.m6366c();
            j92VarM6366c.m6369d(w95.m10953o(new ls0(socketAddressM3983a)));
            j92VarM6366c.m6367a(db3Var);
            final rl5 rl5VarMo1846h = this.f6483f.mo1846h(new j92(j92VarM6366c.f8281b, j92VarM6366c.f8282c, j92VarM6366c.f8283d));
            if (rl5VarMo1846h == null) {
                logger.warning("Was not able to create subchannel for " + socketAddressM3983a);
                C0522cg.m1953m("Can't create subchannel");
                return;
            }
            gb3 gb3Var = new gb3(rl5VarMo1846h, db3Var);
            db3Var.f3569b = gb3Var;
            map.put(socketAddressM3983a, gb3Var);
            if (rl5VarMo1846h.mo3078l().f19636a.get(o92.f11671d) == null) {
                db3Var.f3568a = y60.m11493a(x60.f18734b);
            }
            rl5VarMo1846h.mo3083x(new n92() { // from class: cb3
                @Override // p000.n92
                /* JADX INFO: renamed from: a */
                public final void mo1907a(y60 y60Var) {
                    rl5 rl5Var2;
                    hb3 hb3Var = this.f2157a;
                    gk5 gk5Var = hb3Var.f6483f;
                    x60 x60Var = y60Var.f19441a;
                    HashMap map2 = hb3Var.f6484g;
                    rl5 rl5Var3 = rl5VarMo1846h;
                    gb3 gb3Var2 = (gb3) map2.get((SocketAddress) rl5Var3.m9603j().f10154a.get(0));
                    if (gb3Var2 == null || (rl5Var2 = gb3Var2.f5744a) != rl5Var3 || x60Var == x60.f18737e) {
                        return;
                    }
                    x60 x60Var2 = x60.f18736d;
                    if (x60Var == x60Var2) {
                        gk5Var.mo1850w();
                    }
                    gb3.m4113a(gb3Var2, x60Var);
                    x60 x60Var3 = hb3Var.f6489l;
                    x60 x60Var4 = x60.f18733a;
                    x60 x60Var5 = x60.f18735c;
                    if (x60Var3 == x60Var5 || hb3Var.f6490m == x60Var5) {
                        if (x60Var == x60Var4) {
                            return;
                        }
                        if (x60Var == x60Var2) {
                            hb3Var.mo4463e();
                            return;
                        }
                    }
                    int iOrdinal = x60Var.ordinal();
                    if (iOrdinal == 0) {
                        hb3Var.f6489l = x60Var4;
                        hb3Var.m4467i(x60Var4, new eb3(k92.f9029e, 0));
                        return;
                    }
                    if (iOrdinal == 1) {
                        hb3Var.m4465g();
                        for (gb3 gb3Var3 : map2.values()) {
                            if (!gb3Var3.f5744a.equals(rl5Var2)) {
                                gb3Var3.f5744a.mo3082w();
                            }
                        }
                        map2.clear();
                        x60 x60Var6 = x60.f18734b;
                        gb3.m4113a(gb3Var2, x60Var6);
                        map2.put((SocketAddress) rl5Var2.m9603j().f10154a.get(0), gb3Var2);
                        hb3Var.f6485h.m3987e((SocketAddress) rl5Var3.m9603j().f10154a.get(0));
                        hb3Var.f6489l = x60Var6;
                        hb3Var.m4468j(gb3Var2);
                        return;
                    }
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            a73.m208s(x60Var, "Unsupported state:");
                            return;
                        }
                        fz1 fz1Var2 = hb3Var.f6485h;
                        fz1Var2.f5472b = 0;
                        fz1Var2.f5473c = 0;
                        hb3Var.f6489l = x60Var2;
                        hb3Var.m4467i(x60Var2, new fb3(hb3Var, hb3Var));
                        return;
                    }
                    if (hb3Var.f6485h.m3985c() && ((gb3) map2.get(hb3Var.f6485h.m3983a())).f5744a == rl5Var3 && hb3Var.f6485h.m3984b()) {
                        hb3Var.m4465g();
                        hb3Var.mo4463e();
                    }
                    fz1 fz1Var3 = hb3Var.f6485h;
                    if (fz1Var3 == null || fz1Var3.m3985c()) {
                        return;
                    }
                    int size = map2.size();
                    List list = hb3Var.f6485h.f5471a;
                    if (size < (list != null ? list.size() : 0)) {
                        return;
                    }
                    Iterator it = map2.values().iterator();
                    while (it.hasNext()) {
                        if (!((gb3) it.next()).f5747d) {
                            return;
                        }
                    }
                    hb3Var.f6489l = x60Var5;
                    hb3Var.m4467i(x60Var5, new eb3(k92.m6702a(y60Var.f19442b), 0));
                    int i = hb3Var.f6486i + 1;
                    hb3Var.f6486i = i;
                    List list2 = hb3Var.f6485h.f5471a;
                    if (i >= (list2 != null ? list2.size() : 0) || hb3Var.f6487j) {
                        hb3Var.f6487j = false;
                        hb3Var.f6486i = 0;
                        gk5Var.mo1850w();
                    }
                }
            });
            rl5Var = rl5VarMo1846h;
        }
        int iOrdinal = ((gb3) map.get(socketAddressM3983a)).f5745b.ordinal();
        if (iOrdinal == 0) {
            if (this.f6491n) {
                m4466h();
                return;
            } else {
                rl5Var.mo3081v();
                return;
            }
        }
        if (iOrdinal == 1) {
            logger.warning("Requesting a connection even though we have a READY subchannel");
            return;
        }
        if (iOrdinal == 2) {
            this.f6485h.m3984b();
            mo4463e();
        } else {
            if (iOrdinal != 3) {
                return;
            }
            rl5Var.mo3081v();
            gb3.m4113a((gb3) map.get(socketAddressM3983a), x60.f18733a);
            m4466h();
        }
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: f */
    public final void mo4464f() {
        Level level = Level.FINE;
        HashMap map = this.f6484g;
        f6482o.log(level, "Shutting down, currently have {} subchannels created", Integer.valueOf(map.size()));
        x60 x60Var = x60.f18737e;
        this.f6489l = x60Var;
        this.f6490m = x60Var;
        m4465g();
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((gb3) it.next()).f5744a.mo3082w();
        }
        map.clear();
    }

    /* JADX INFO: renamed from: g */
    public final void m4465g() {
        wx4 wx4Var = this.f6488k;
        if (wx4Var != null) {
            wx4Var.m11116b();
            this.f6488k = null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m4466h() {
        if (this.f6491n) {
            wx4 wx4Var = this.f6488k;
            if (wx4Var != null) {
                ya4 ya4Var = (ya4) wx4Var.f18595b;
                if (!ya4Var.f19559c && !ya4Var.f19558b) {
                    return;
                }
            }
            gk5 gk5Var = this.f6483f;
            this.f6488k = gk5Var.mo1849r().m3046c(new RunnableC0022af(this, 17), 250L, TimeUnit.MILLISECONDS, gk5Var.mo1848q());
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m4467i(x60 x60Var, m92 m92Var) {
        if (x60Var == this.f6490m && (x60Var == x60.f18736d || x60Var == x60.f18733a)) {
            return;
        }
        this.f6490m = x60Var;
        this.f6483f.mo1844I(x60Var, m92Var);
    }

    /* JADX INFO: renamed from: j */
    public final void m4468j(gb3 gb3Var) {
        x60 x60Var = gb3Var.f5745b;
        x60 x60Var2 = x60.f18734b;
        if (x60Var != x60Var2) {
            return;
        }
        y60 y60Var = gb3Var.f5746c.f3568a;
        x60 x60Var3 = y60Var.f19441a;
        if (x60Var3 == x60Var2) {
            m4467i(x60Var2, new eb3(k92.m6703b(gb3Var.f5744a, null), 1));
            return;
        }
        x60 x60Var4 = x60.f18735c;
        if (x60Var3 == x60Var4) {
            m4467i(x60Var4, new eb3(k92.m6702a(y60Var.f19442b), 0));
        } else if (this.f6490m != x60Var4) {
            m4467i(x60Var3, new eb3(k92.f9029e, 0));
        }
    }
}
