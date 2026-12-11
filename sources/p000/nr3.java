package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nr3 extends o92 {

    /* JADX INFO: renamed from: m */
    public static final Logger f11325m = Logger.getLogger(nr3.class.getName());

    /* JADX INFO: renamed from: g */
    public final gk5 f11327g;

    /* JADX INFO: renamed from: h */
    public boolean f11328h;

    /* JADX INFO: renamed from: j */
    public x60 f11330j;

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f11331k;

    /* JADX INFO: renamed from: l */
    public m92 f11332l;

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f11326f = new LinkedHashMap();

    /* JADX INFO: renamed from: i */
    public final lb3 f11329i = new lb3();

    public nr3(gk5 gk5Var) {
        this.f11327g = gk5Var;
        f11325m.log(Level.FINE, "Created");
        this.f11331k = new AtomicInteger(new Random().nextInt());
        this.f11332l = new lr3();
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: a */
    public final j64 mo4461a(l92 l92Var) {
        try {
            this.f11328h = true;
            wx4 wx4VarM7820g = m7820g(l92Var);
            j64 j64Var = (j64) wx4VarM7820g.f18595b;
            if (!j64Var.m6332f()) {
                this.f11328h = false;
                return j64Var;
            }
            m7823j();
            for (wm2 wm2Var : (List) wx4VarM7820g.f18596c) {
                wm2Var.f18459b.mo4464f();
                wm2Var.f18461d = x60.f18737e;
                f11325m.log(Level.FINE, "Child balancer {0} deleted", wm2Var.f18458a);
            }
            this.f11328h = false;
            return j64Var;
        } catch (Throwable th) {
            this.f11328h = false;
            throw th;
        }
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: c */
    public final void mo4462c(j64 j64Var) {
        if (this.f11330j != x60.f18734b) {
            this.f11327g.mo1844I(x60.f18735c, new eb3(k92.m6702a(j64Var), 1));
        }
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: f */
    public final void mo4464f() {
        Level level = Level.FINE;
        Logger logger = f11325m;
        logger.log(level, "Shutdown");
        LinkedHashMap linkedHashMap = this.f11326f;
        for (wm2 wm2Var : linkedHashMap.values()) {
            wm2Var.f18459b.mo4464f();
            wm2Var.f18461d = x60.f18737e;
            logger.log(Level.FINE, "Child balancer {0} deleted", wm2Var.f18458a);
        }
        linkedHashMap.clear();
    }

    /* JADX INFO: renamed from: g */
    public final wx4 m7820g(l92 l92Var) {
        LinkedHashMap linkedHashMap;
        xm2 xm2Var;
        ls0 ls0Var;
        Level level = Level.FINE;
        Logger logger = f11325m;
        logger.log(level, "Received resolution result: {0}", l92Var);
        HashMap map = new HashMap();
        List list = l92Var.f9740a;
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedHashMap = this.f11326f;
            if (!zHasNext) {
                break;
            }
            xm2 xm2Var2 = new xm2((ls0) it.next());
            wm2 wm2Var = (wm2) linkedHashMap.get(xm2Var2);
            if (wm2Var != null) {
                map.put(xm2Var2, wm2Var);
            } else {
                map.put(xm2Var2, new wm2(this, xm2Var2, this.f11329i, new eb3(k92.f9029e, 1)));
            }
        }
        int i = 10;
        Object obj = null;
        if (map.isEmpty()) {
            j64 j64VarM6334h = j64.f8227o.m6334h("NameResolver returned no usable address. " + l92Var);
            mo4462c(j64VarM6334h);
            return new wx4(i, j64VarM6334h, obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            p92 p92Var = ((wm2) entry.getValue()).f18460c;
            ((wm2) entry.getValue()).getClass();
            if (linkedHashMap.containsKey(key)) {
                wm2 wm2Var2 = (wm2) linkedHashMap.get(key);
                if (wm2Var2.f18463f) {
                    wm2Var2.f18463f = false;
                }
            } else {
                linkedHashMap.put(key, (wm2) entry.getValue());
            }
            wm2 wm2Var3 = (wm2) linkedHashMap.get(key);
            if (key instanceof ls0) {
                xm2Var = new xm2((ls0) key);
            } else {
                jd1.m6443o(key instanceof xm2, "key is wrong type");
                xm2Var = (xm2) key;
            }
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    ls0Var = null;
                    break;
                }
                ls0Var = (ls0) it2.next();
            } while (!xm2Var.equals(new xm2(ls0Var)));
            jd1.m6448t(ls0Var, key + " no longer present in load balancer children");
            C3045yf c3045yf = C3045yf.f19635b;
            List listSingletonList = Collections.singletonList(ls0Var);
            C3045yf c3045yf2 = C3045yf.f19635b;
            Boolean bool = Boolean.TRUE;
            IdentityHashMap identityHashMap = new IdentityHashMap(1);
            identityHashMap.put(o92.f11672e, bool);
            for (Map.Entry entry2 : c3045yf2.f19636a.entrySet()) {
                if (!identityHashMap.containsKey(entry2.getKey())) {
                    identityHashMap.put((C2956wf) entry2.getKey(), entry2.getValue());
                }
            }
            l92 l92Var2 = new l92(listSingletonList, new C3045yf(identityHashMap), null);
            ((wm2) linkedHashMap.get(key)).getClass();
            if (!wm2Var3.f18463f) {
                wm2Var3.f18459b.mo6502d(l92Var2);
            }
        }
        ArrayList arrayList = new ArrayList();
        fr1 fr1VarListIterator = ir1.m5735l(linkedHashMap.keySet()).listIterator(0);
        while (fr1VarListIterator.hasNext()) {
            Object next = fr1VarListIterator.next();
            if (!map.containsKey(next)) {
                wm2 wm2Var4 = (wm2) linkedHashMap.get(next);
                xm2 xm2Var3 = wm2Var4.f18458a;
                if (!wm2Var4.f18463f) {
                    wm2Var4.f18464g.f11326f.remove(xm2Var3);
                    wm2Var4.f18463f = true;
                    logger.log(Level.FINE, "Child balancer {0} deactivated", xm2Var3);
                }
                arrayList.add(wm2Var4);
            }
        }
        return new wx4(i, j64.f8217e, arrayList);
    }

    /* JADX INFO: renamed from: h */
    public final mr3 m7821h(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((wm2) it.next()).f18462e);
        }
        return new mr3(arrayList, this.f11331k);
    }

    /* JADX INFO: renamed from: i */
    public final void m7822i(x60 x60Var, m92 m92Var) {
        if (x60Var == this.f11330j && m92Var.equals(this.f11332l)) {
            return;
        }
        this.f11327g.mo1844I(x60Var, m92Var);
        this.f11330j = x60Var;
        this.f11332l = m92Var;
    }

    /* JADX INFO: renamed from: j */
    public final void m7823j() {
        x60 x60Var;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = this.f11326f;
        Iterator it = linkedHashMap.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            x60Var = x60.f18734b;
            if (!zHasNext) {
                break;
            }
            wm2 wm2Var = (wm2) it.next();
            if (!wm2Var.f18463f && wm2Var.f18461d == x60Var) {
                arrayList.add(wm2Var);
            }
        }
        if (!arrayList.isEmpty()) {
            m7822i(x60Var, m7821h(arrayList));
            return;
        }
        Iterator it2 = linkedHashMap.values().iterator();
        while (it2.hasNext()) {
            x60 x60Var2 = ((wm2) it2.next()).f18461d;
            x60 x60Var3 = x60.f18733a;
            if (x60Var2 == x60Var3 || x60Var2 == x60.f18736d) {
                m7822i(x60Var3, new lr3());
                return;
            }
        }
        m7822i(x60.f18735c, m7821h(linkedHashMap.values()));
    }
}
