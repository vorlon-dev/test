package p000;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k50 implements e50 {

    /* JADX INFO: renamed from: w */
    public static final i50 f8950w = new i50(0);

    /* JADX INFO: renamed from: a */
    public final HashMap f8951a;

    /* JADX INFO: renamed from: b */
    public final HashMap f8952b;

    /* JADX INFO: renamed from: c */
    public final HashMap f8953c;

    /* JADX INFO: renamed from: d */
    public final HashSet f8954d;

    /* JADX INFO: renamed from: e */
    public final ct0 f8955e;

    /* JADX INFO: renamed from: f */
    public final AtomicReference f8956f;

    /* JADX INFO: renamed from: v */
    public final jc4 f8957v;

    public k50(ArrayList arrayList, ArrayList arrayList2, jc4 jc4Var) {
        xn4 xn4Var = xn4.f19083a;
        this.f8951a = new HashMap();
        this.f8952b = new HashMap();
        this.f8953c = new HashMap();
        this.f8954d = new HashSet();
        this.f8956f = new AtomicReference();
        ct0 ct0Var = new ct0();
        this.f8955e = ct0Var;
        this.f8957v = jc4Var;
        ArrayList<p40> arrayList3 = new ArrayList();
        arrayList3.add(p40.m8735c(ct0Var, ct0.class, i84.class, gi3.class));
        int i = 0;
        arrayList3.add(p40.m8735c(this, k50.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            p40 p40Var = (p40) it.next();
            if (p40Var != null) {
                arrayList3.add(p40Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((uh3) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.f8957v.m6400y(componentRegistrar));
                        it3.remove();
                    }
                } catch (zz1 e) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                for (Object obj : ((p40) it4.next()).f13120b.toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.f8954d.contains(obj.toString())) {
                            it4.remove();
                            break;
                        }
                        this.f8954d.add(obj.toString());
                    }
                }
            }
            if (this.f8951a.isEmpty()) {
                dc0.m2974P(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f8951a.keySet());
                arrayList6.addAll(arrayList3);
                dc0.m2974P(arrayList6);
            }
            for (p40 p40Var2 : arrayList3) {
                this.f8951a.put(p40Var2, new x52(new j50(i, this, p40Var2)));
            }
            arrayList5.addAll(m6681j(arrayList3));
            arrayList5.addAll(m6682k());
            m6680i();
        }
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        Boolean bool = (Boolean) this.f8956f.get();
        if (bool != null) {
            m6679h(this.f8951a, bool.booleanValue());
        }
    }

    @Override // p000.e50
    /* JADX INFO: renamed from: a */
    public final synchronized uh3 mo3308a(mj3 mj3Var) {
        g62 g62Var = (g62) this.f8953c.get(mj3Var);
        if (g62Var != null) {
            return g62Var;
        }
        return f8950w;
    }

    @Override // p000.e50
    /* JADX INFO: renamed from: b */
    public final synchronized uh3 mo3309b(mj3 mj3Var) {
        nz1.m7907f(mj3Var, "Null interface requested.");
        return (uh3) this.f8952b.get(mj3Var);
    }

    @Override // p000.e50
    /* JADX INFO: renamed from: f */
    public final mk0 mo3313f(mj3 mj3Var) {
        uh3 uh3VarMo3309b = mo3309b(mj3Var);
        if (uh3VarMo3309b == null) {
            return new v63(v63.f17495c, v63.f17496d);
        }
        return uh3VarMo3309b instanceof v63 ? (v63) uh3VarMo3309b : new v63(null, uh3VarMo3309b);
    }

    /* JADX INFO: renamed from: h */
    public final void m6679h(HashMap map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            p40 p40Var = (p40) entry.getKey();
            uh3 uh3Var = (uh3) entry.getValue();
            int i = p40Var.f13122d;
            if (i == 1 || (i == 2 && z)) {
                uh3Var.get();
            }
        }
        ct0 ct0Var = this.f8955e;
        synchronized (ct0Var) {
            try {
                arrayDeque = ct0Var.f3256b;
                if (arrayDeque != null) {
                    ct0Var.f3256b = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                ct0Var.mo2787a((bt0) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6680i() {
        HashMap map = this.f8952b;
        HashMap map2 = this.f8953c;
        for (p40 p40Var : this.f8951a.keySet()) {
            for (xl0 xl0Var : p40Var.f13121c) {
                boolean z = xl0Var.f19047b == 2;
                mj3 mj3Var = xl0Var.f19046a;
                if (z && !map2.containsKey(mj3Var)) {
                    Set set = Collections.EMPTY_SET;
                    g62 g62Var = new g62();
                    g62Var.f5653b = null;
                    g62Var.f5652a = Collections.newSetFromMap(new ConcurrentHashMap());
                    g62Var.f5652a.addAll(set);
                    map2.put(mj3Var, g62Var);
                } else if (map.containsKey(mj3Var)) {
                    continue;
                } else {
                    int i = xl0Var.f19047b;
                    if (i == 1) {
                        throw new zl0("Unsatisfied dependency for component " + p40Var + ": " + mj3Var, 1);
                    }
                    if (i != 2) {
                        map.put(mj3Var, new v63(v63.f17495c, v63.f17496d));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final ArrayList m6681j(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p40 p40Var = (p40) it.next();
            if (p40Var.f13123e == 0) {
                uh3 uh3Var = (uh3) this.f8951a.get(p40Var);
                for (mj3 mj3Var : p40Var.f13120b) {
                    HashMap map = this.f8952b;
                    if (map.containsKey(mj3Var)) {
                        arrayList2.add(new RunnableC2780s6(12, (v63) ((uh3) map.get(mj3Var)), uh3Var));
                    } else {
                        map.put(mj3Var, uh3Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: k */
    public final ArrayList m6682k() {
        HashMap map = this.f8953c;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : this.f8951a.entrySet()) {
            p40 p40Var = (p40) entry.getKey();
            if (p40Var.f13123e != 0) {
                uh3 uh3Var = (uh3) entry.getValue();
                for (mj3 mj3Var : p40Var.f13120b) {
                    if (!map2.containsKey(mj3Var)) {
                        map2.put(mj3Var, new HashSet());
                    }
                    ((Set) map2.get(mj3Var)).add(uh3Var);
                }
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (map.containsKey(entry2.getKey())) {
                g62 g62Var = (g62) map.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new RunnableC2780s6(13, g62Var, (uh3) it.next()));
                }
            } else {
                mj3 mj3Var2 = (mj3) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                g62 g62Var2 = new g62();
                g62Var2.f5653b = null;
                g62Var2.f5652a = Collections.newSetFromMap(new ConcurrentHashMap());
                g62Var2.f5652a.addAll(set);
                map.put(mj3Var2, g62Var2);
            }
        }
        return arrayList;
    }
}
