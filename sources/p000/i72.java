package p000;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i72 extends w62 {
    public static final g72 Companion = new g72();

    /* JADX INFO: renamed from: b */
    public final boolean f7022b;

    /* JADX INFO: renamed from: c */
    public pw0 f7023c;

    /* JADX INFO: renamed from: d */
    public v62 f7024d;

    /* JADX INFO: renamed from: e */
    public final WeakReference f7025e;

    /* JADX INFO: renamed from: f */
    public int f7026f;

    /* JADX INFO: renamed from: g */
    public boolean f7027g;

    /* JADX INFO: renamed from: h */
    public boolean f7028h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f7029i;

    /* JADX INFO: renamed from: j */
    public final e64 f7030j;

    public i72(f72 f72Var) {
        this.f18081a = new kl5(5);
        this.f7022b = true;
        this.f7023c = new pw0();
        v62 v62Var = v62.f17490b;
        this.f7024d = v62Var;
        this.f7029i = new ArrayList();
        this.f7025e = new WeakReference(f72Var);
        this.f7030j = pd6.m8856b(v62Var);
    }

    @Override // p000.w62
    /* JADX INFO: renamed from: a */
    public final void mo4828a(e72 e72Var) {
        c72 fj0Var;
        Object obj;
        f72 f72Var;
        u62 u62Var;
        e72Var.getClass();
        m4831d("addObserver");
        v62 v62Var = this.f7024d;
        v62 v62Var2 = v62.f17489a;
        if (v62Var != v62Var2) {
            v62Var2 = v62.f17490b;
        }
        h72 h72Var = new h72();
        HashMap map = j72.f8243a;
        boolean z = e72Var instanceof c72;
        boolean z2 = e72Var instanceof dj0;
        int i = 2;
        if (z && z2) {
            fj0Var = new fj0((dj0) e72Var, (c72) e72Var);
        } else if (z2) {
            fj0Var = new fj0((dj0) e72Var, (c72) null);
        } else if (z) {
            fj0Var = (c72) e72Var;
        } else {
            Class<?> cls = e72Var.getClass();
            if (j72.m6341b(cls) == 2) {
                Object obj2 = j72.f8244b.get(cls);
                obj2.getClass();
                List list = (List) obj2;
                if (list.size() == 1) {
                    j72.m6340a((Constructor) list.get(0), e72Var);
                    throw null;
                }
                int size = list.size();
                fb1[] fb1VarArr = new fb1[size];
                if (size > 0) {
                    j72.m6340a((Constructor) list.get(0), e72Var);
                    throw null;
                }
                fj0Var = new o61(fb1VarArr, i);
            } else {
                fj0Var = new fj0(e72Var);
            }
        }
        h72Var.f6406b = fj0Var;
        h72Var.f6405a = v62Var2;
        pw0 pw0Var = this.f7023c;
        os3 os3VarMo9008a = pw0Var.mo9008a(e72Var);
        if (os3VarMo9008a != null) {
            obj = os3VarMo9008a.f12891b;
        } else {
            HashMap map2 = pw0Var.f13723e;
            os3 os3Var = new os3(e72Var, h72Var);
            pw0Var.f14991d++;
            os3 os3Var2 = pw0Var.f14989b;
            if (os3Var2 == null) {
                pw0Var.f14988a = os3Var;
                pw0Var.f14989b = os3Var;
            } else {
                os3Var2.f12892c = os3Var;
                os3Var.f12893d = os3Var2;
                pw0Var.f14989b = os3Var;
            }
            map2.put(e72Var, os3Var);
            obj = null;
        }
        if (((h72) obj) == null && (f72Var = (f72) this.f7025e.get()) != null) {
            boolean z3 = this.f7026f != 0 || this.f7027g;
            v62 v62VarM4830c = m4830c(e72Var);
            this.f7026f++;
            while (h72Var.f6405a.compareTo(v62VarM4830c) < 0 && this.f7023c.f13723e.containsKey(e72Var)) {
                v62 v62Var3 = h72Var.f6405a;
                ArrayList arrayList = this.f7029i;
                arrayList.add(v62Var3);
                s62 s62Var = u62.Companion;
                v62 v62Var4 = h72Var.f6405a;
                s62Var.getClass();
                v62Var4.getClass();
                int iOrdinal = v62Var4.ordinal();
                if (iOrdinal == 1) {
                    u62Var = u62.ON_CREATE;
                } else if (iOrdinal != 2) {
                    u62Var = iOrdinal != 3 ? null : u62.ON_RESUME;
                } else {
                    u62Var = u62.ON_START;
                }
                if (u62Var == null) {
                    a73.m196g(h72Var.f6405a, "no event up from ");
                    return;
                } else {
                    h72Var.m4441a(f72Var, u62Var);
                    arrayList.remove(arrayList.size() - 1);
                    v62VarM4830c = m4830c(e72Var);
                }
            }
            if (!z3) {
                m4834g();
            }
            this.f7026f--;
        }
    }

    @Override // p000.w62
    /* JADX INFO: renamed from: b */
    public final void mo4829b(e72 e72Var) {
        e72Var.getClass();
        m4831d("removeObserver");
        this.f7023c.mo9009b(e72Var);
    }

    /* JADX INFO: renamed from: c */
    public final v62 m4830c(e72 e72Var) {
        HashMap map = this.f7023c.f13723e;
        os3 os3Var = map.containsKey(e72Var) ? ((os3) map.get(e72Var)).f12893d : null;
        v62 v62Var = os3Var != null ? ((h72) os3Var.f12891b).f6405a : null;
        ArrayList arrayList = this.f7029i;
        v62 v62Var2 = arrayList.isEmpty() ? null : (v62) arrayList.get(arrayList.size() - 1);
        g72 g72Var = Companion;
        v62 v62Var3 = this.f7024d;
        g72Var.getClass();
        v62Var3.getClass();
        if (v62Var == null || v62Var.compareTo(v62Var3) >= 0) {
            v62Var = v62Var3;
        }
        return (v62Var2 == null || v62Var2.compareTo(v62Var) >= 0) ? v62Var : v62Var2;
    }

    /* JADX INFO: renamed from: d */
    public final void m4831d(String str) {
        if (this.f7022b) {
            C2652pd.m8829F().f13340o.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            xh2.m11305k(n32.m7633i("Method ", str, " must be called on the main thread"));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4832e(u62 u62Var) {
        u62Var.getClass();
        m4831d("handleLifecycleEvent");
        m4833f(u62Var.m10321a());
    }

    /* JADX INFO: renamed from: f */
    public final void m4833f(v62 v62Var) {
        if (this.f7024d == v62Var) {
            return;
        }
        f72 f72Var = (f72) this.f7025e.get();
        v62 v62Var2 = this.f7024d;
        v62Var2.getClass();
        v62 v62Var3 = v62.f17490b;
        v62 v62Var4 = v62.f17489a;
        if (v62Var2 == v62Var3 && v62Var == v62Var4) {
            throw new IllegalStateException(("State must be at least '" + v62.f17491c + "' to be moved to '" + v62Var + "' in component " + f72Var).toString());
        }
        if (v62Var2 == v62Var4 && v62Var2 != v62Var) {
            throw new IllegalStateException(("State is '" + v62Var4 + "' and cannot be moved to `" + v62Var + "` in component " + f72Var).toString());
        }
        this.f7024d = v62Var;
        if (this.f7027g || this.f7026f != 0) {
            this.f7028h = true;
            return;
        }
        this.f7027g = true;
        m4834g();
        this.f7027g = false;
        if (this.f7024d == v62Var4) {
            this.f7023c = new pw0();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4834g() {
        u62 u62Var;
        u62 u62Var2;
        f72 f72Var = (f72) this.f7025e.get();
        if (f72Var == null) {
            C0522cg.m1953m("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            pw0 pw0Var = this.f7023c;
            if (pw0Var.f14991d != 0) {
                os3 os3Var = pw0Var.f14988a;
                os3Var.getClass();
                v62 v62Var = ((h72) os3Var.f12891b).f6405a;
                os3 os3Var2 = this.f7023c.f14989b;
                os3Var2.getClass();
                v62 v62Var2 = ((h72) os3Var2.f12891b).f6405a;
                if (v62Var == v62Var2 && this.f7024d == v62Var2) {
                    break;
                }
                this.f7028h = false;
                v62 v62Var3 = this.f7024d;
                os3 os3Var3 = this.f7023c.f14988a;
                os3Var3.getClass();
                int iCompareTo = v62Var3.compareTo(((h72) os3Var3.f12891b).f6405a);
                ArrayList arrayList = this.f7029i;
                if (iCompareTo < 0) {
                    pw0 pw0Var2 = this.f7023c;
                    ns3 ns3Var = new ns3(pw0Var2.f14989b, pw0Var2.f14988a, 1);
                    pw0Var2.f14990c.put(ns3Var, Boolean.FALSE);
                    while (ns3Var.hasNext() && !this.f7028h) {
                        Map.Entry entry = (Map.Entry) ns3Var.next();
                        entry.getClass();
                        e72 e72Var = (e72) entry.getKey();
                        h72 h72Var = (h72) entry.getValue();
                        while (h72Var.f6405a.compareTo(this.f7024d) > 0 && !this.f7028h && this.f7023c.f13723e.containsKey(e72Var)) {
                            s62 s62Var = u62.Companion;
                            v62 v62Var4 = h72Var.f6405a;
                            s62Var.getClass();
                            v62Var4.getClass();
                            int iOrdinal = v62Var4.ordinal();
                            if (iOrdinal == 2) {
                                u62Var2 = u62.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                u62Var2 = iOrdinal != 4 ? null : u62.ON_PAUSE;
                            } else {
                                u62Var2 = u62.ON_STOP;
                            }
                            if (u62Var2 == null) {
                                a73.m196g(h72Var.f6405a, "no event down from ");
                                return;
                            } else {
                                arrayList.add(u62Var2.m10321a());
                                h72Var.m4441a(f72Var, u62Var2);
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                }
                os3 os3Var4 = this.f7023c.f14989b;
                if (!this.f7028h && os3Var4 != null && this.f7024d.compareTo(((h72) os3Var4.f12891b).f6405a) > 0) {
                    pw0 pw0Var3 = this.f7023c;
                    pw0Var3.getClass();
                    ps3 ps3Var = new ps3(pw0Var3);
                    pw0Var3.f14990c.put(ps3Var, Boolean.FALSE);
                    while (ps3Var.hasNext() && !this.f7028h) {
                        Map.Entry entry2 = (Map.Entry) ps3Var.next();
                        e72 e72Var2 = (e72) entry2.getKey();
                        h72 h72Var2 = (h72) entry2.getValue();
                        while (h72Var2.f6405a.compareTo(this.f7024d) < 0 && !this.f7028h && this.f7023c.f13723e.containsKey(e72Var2)) {
                            arrayList.add(h72Var2.f6405a);
                            s62 s62Var2 = u62.Companion;
                            v62 v62Var5 = h72Var2.f6405a;
                            s62Var2.getClass();
                            v62Var5.getClass();
                            int iOrdinal2 = v62Var5.ordinal();
                            if (iOrdinal2 == 1) {
                                u62Var = u62.ON_CREATE;
                            } else if (iOrdinal2 != 2) {
                                u62Var = iOrdinal2 != 3 ? null : u62.ON_RESUME;
                            } else {
                                u62Var = u62.ON_START;
                            }
                            if (u62Var == null) {
                                a73.m196g(h72Var2.f6405a, "no event up from ");
                                return;
                            } else {
                                h72Var2.m4441a(f72Var, u62Var);
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f7028h = false;
        Object obj = this.f7024d;
        e64 e64Var = this.f7030j;
        e64Var.getClass();
        if (obj == null) {
            obj = yk3.f19809c;
        }
        e64Var.m3323d(null, obj);
    }
}
