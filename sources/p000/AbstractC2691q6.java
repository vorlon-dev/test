package p000;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: q6 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2691q6 {
    private static final C2449l6 Companion = new C2449l6();

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f13865a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f13866b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f13867c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final ArrayList f13868d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final transient LinkedHashMap f13869e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f13870f = new LinkedHashMap();

    /* JADX INFO: renamed from: g */
    public final Bundle f13871g = new Bundle();

    /* JADX INFO: renamed from: a */
    public final boolean m9050a(int i, int i2, Intent intent) {
        String str = (String) this.f13865a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        C2402k6 c2402k6 = (C2402k6) this.f13869e.get(str);
        if ((c2402k6 != null ? c2402k6.f8967a : null) != null) {
            ArrayList arrayList = this.f13868d;
            if (arrayList.contains(str)) {
                c2402k6.f8967a.mo1332d(c2402k6.f8968b.mo1839c(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.f13870f.remove(str);
        this.f13871g.putParcelable(str, new C0010a6(intent, i2));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo172b(int i, AbstractC0510c6 abstractC0510c6, Object obj);

    /* JADX INFO: renamed from: c */
    public final C2593o6 m9051c(final String str, f72 f72Var, final AbstractC0510c6 abstractC0510c6, final InterfaceC0460b6 interfaceC0460b6) {
        str.getClass();
        abstractC0510c6.getClass();
        interfaceC0460b6.getClass();
        w62 lifecycle = f72Var.getLifecycle();
        if (((i72) lifecycle).f7024d.compareTo(v62.f17492d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(f72Var);
            v62 v62Var = ((i72) lifecycle).f7024d;
            sb.append(" is attempting to register while current state is ");
            sb.append(v62Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        m9053e(str);
        LinkedHashMap linkedHashMap = this.f13867c;
        C2510m6 c2510m6 = (C2510m6) linkedHashMap.get(str);
        if (c2510m6 == null) {
            c2510m6 = new C2510m6(lifecycle);
        }
        c72 c72Var = new c72() { // from class: j6
            @Override // p000.c72
            /* JADX INFO: renamed from: z */
            public final void mo128z(f72 f72Var2, u62 u62Var) {
                AbstractC2691q6 abstractC2691q6 = this.f8207a;
                Bundle bundle = abstractC2691q6.f13871g;
                LinkedHashMap linkedHashMap2 = abstractC2691q6.f13869e;
                LinkedHashMap linkedHashMap3 = abstractC2691q6.f13870f;
                String str2 = str;
                str2.getClass();
                InterfaceC0460b6 interfaceC0460b7 = interfaceC0460b6;
                interfaceC0460b7.getClass();
                AbstractC0510c6 abstractC0510c7 = abstractC0510c6;
                abstractC0510c7.getClass();
                if (u62.ON_START != u62Var) {
                    if (u62.ON_STOP == u62Var) {
                        linkedHashMap2.remove(str2);
                        return;
                    } else {
                        if (u62.ON_DESTROY == u62Var) {
                            abstractC2691q6.m9054f(str2);
                            return;
                        }
                        return;
                    }
                }
                linkedHashMap2.put(str2, new C2402k6(abstractC0510c7, interfaceC0460b7));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    interfaceC0460b7.mo1332d(obj);
                }
                C0010a6 c0010a6 = (C0010a6) oq4.m8607q(bundle, str2, C0010a6.class);
                if (c0010a6 != null) {
                    bundle.remove(str2);
                    interfaceC0460b7.mo1332d(abstractC0510c7.mo1839c(c0010a6.f105b, c0010a6.f104a));
                }
            }
        };
        c2510m6.f10360a.mo4828a(c72Var);
        c2510m6.f10361b.add(c72Var);
        linkedHashMap.put(str, c2510m6);
        return new C2593o6();
    }

    /* JADX INFO: renamed from: d */
    public final C2644p6 m9052d(String str, AbstractC0510c6 abstractC0510c6, InterfaceC0460b6 interfaceC0460b6) {
        m9053e(str);
        this.f13869e.put(str, new C2402k6(abstractC0510c6, interfaceC0460b6));
        LinkedHashMap linkedHashMap = this.f13870f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            interfaceC0460b6.mo1332d(obj);
        }
        Bundle bundle = this.f13871g;
        C0010a6 c0010a6 = (C0010a6) oq4.m8607q(bundle, str, C0010a6.class);
        if (c0010a6 != null) {
            bundle.remove(str);
            interfaceC0460b6.mo1332d(abstractC0510c6.mo1839c(c0010a6.f105b, c0010a6.f104a));
        }
        return new C2644p6(this, str, abstractC0510c6);
    }

    /* JADX INFO: renamed from: e */
    public final void m9053e(String str) {
        LinkedHashMap linkedHashMap = this.f13866b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : new e70(new tz0(C2553n6.f10983b, new rd2(14)))) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.f13865a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: f */
    public final void m9054f(String str) {
        Integer num;
        str.getClass();
        if (!this.f13868d.contains(str) && (num = (Integer) this.f13866b.remove(str)) != null) {
            this.f13865a.remove(num);
        }
        this.f13869e.remove(str);
        LinkedHashMap linkedHashMap = this.f13870f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder sbM7642r = n32.m7642r("Dropping pending result for request ", str, ": ");
            sbM7642r.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", sbM7642r.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f13871g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((C0010a6) oq4.m8607q(bundle, str, C0010a6.class)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f13867c;
        C2510m6 c2510m6 = (C2510m6) linkedHashMap2.get(str);
        if (c2510m6 != null) {
            ArrayList arrayList = c2510m6.f10361b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c2510m6.f10360a.mo4829b((c72) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
