package p000;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n52 implements l52 {

    /* JADX INFO: renamed from: a */
    public final Object f10977a;

    /* JADX INFO: renamed from: b */
    public final Object f10978b;

    /* JADX INFO: renamed from: c */
    public l52 f10979c;

    /* JADX INFO: renamed from: d */
    public final l52 f10980d;

    public n52(Object obj, Object obj2, l52 l52Var, l52 l52Var2) {
        jc4 jc4Var = jc4.f8334d;
        this.f10977a = obj;
        this.f10978b = obj2;
        this.f10979c = l52Var == null ? jc4Var : l52Var;
        this.f10980d = l52Var2 == null ? jc4Var : l52Var2;
    }

    /* JADX INFO: renamed from: a */
    public final n52 m7651a() {
        l52 l52Var = this.f10979c;
        l52 l52VarMo6391m = l52Var.mo6391m(l52Var.mo6383d() ? 2 : 1, null, null);
        l52 l52Var2 = this.f10980d;
        return mo6391m(mo6383d() ? 2 : 1, l52VarMo6391m, l52Var2.mo6391m(l52Var2.mo6383d() ? 2 : 1, null, null));
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: b */
    public final l52 mo6381b() {
        return this.f10979c;
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final n52 mo6391m(int i, l52 l52Var, l52 l52Var2) {
        if (l52Var == null) {
            l52Var = this.f10979c;
        }
        if (l52Var2 == null) {
            l52Var2 = this.f10980d;
        }
        Object obj = this.f10977a;
        Object obj2 = this.f10978b;
        return i == 1 ? new m52(obj, obj2, l52Var, l52Var2) : new k52(obj, obj2, l52Var, l52Var2);
    }

    /* JADX INFO: renamed from: e */
    public abstract n52 mo6683e(Object obj, Object obj2, l52 l52Var, l52 l52Var2);

    /* JADX INFO: renamed from: f */
    public final n52 m7653f() {
        l52 l52Var = this.f10980d;
        if (l52Var.mo6383d() && !this.f10979c.mo6383d()) {
            this = (n52) l52Var.mo6391m(mo6684g(), mo6391m(1, null, ((n52) l52Var).f10979c), null);
        }
        if (this.f10979c.mo6383d() && ((n52) this.f10979c).f10979c.mo6383d()) {
            this = this.m7656l();
        }
        return (this.f10979c.mo6383d() && this.f10980d.mo6383d()) ? this.m7651a() : this;
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo6684g();

    @Override // p000.l52
    public final Object getKey() {
        return this.f10977a;
    }

    @Override // p000.l52
    public final Object getValue() {
        return this.f10978b;
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: h */
    public final l52 mo6387h(Object obj, Object obj2, Comparator comparator) {
        n52 n52VarMo6683e;
        int iCompare = comparator.compare(obj, this.f10977a);
        if (iCompare < 0) {
            n52VarMo6683e = mo6683e(null, null, this.f10979c.mo6387h(obj, obj2, comparator), null);
        } else {
            n52VarMo6683e = iCompare == 0 ? mo6683e(obj, obj2, null, null) : mo6683e(null, null, null, this.f10980d.mo6387h(obj, obj2, comparator));
        }
        return n52VarMo6683e.m7653f();
    }

    /* JADX INFO: renamed from: i */
    public final n52 m7654i() {
        n52 n52VarM7651a = m7651a();
        l52 l52Var = n52VarM7651a.f10980d;
        if (!l52Var.mo6381b().mo6383d()) {
            return n52VarM7651a;
        }
        n52 n52VarMo6683e = n52VarM7651a.mo6683e(null, null, null, ((n52) l52Var).m7656l());
        l52 l52Var2 = n52VarMo6683e.f10980d;
        return ((n52) l52Var2.mo6391m(n52VarMo6683e.mo6684g(), n52VarMo6683e.mo6391m(1, null, ((n52) l52Var2).f10979c), null)).m7651a();
    }

    @Override // p000.l52
    public final boolean isEmpty() {
        return false;
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: j */
    public final l52 mo6389j(Object obj, Comparator comparator) {
        n52 n52VarMo6683e;
        int iCompare = comparator.compare(obj, this.f10977a);
        l52 l52Var = this.f10979c;
        if (iCompare < 0) {
            if (!l52Var.isEmpty() && !this.f10979c.mo6383d() && !((n52) this.f10979c).f10979c.mo6383d()) {
                this = m7654i();
            }
            n52VarMo6683e = this.mo6683e(null, null, this.f10979c.mo6389j(obj, comparator), null);
        } else {
            if (l52Var.mo6383d()) {
                this = m7656l();
            }
            l52 l52Var2 = this.f10980d;
            if (!l52Var2.isEmpty() && !l52Var2.mo6383d() && !((n52) l52Var2).f10979c.mo6383d()) {
                this = this.m7651a();
                if (this.f10979c.mo6381b().mo6383d()) {
                    this = this.m7656l().m7651a();
                }
            }
            l52 l52Var3 = this.f10980d;
            if (comparator.compare(obj, this.f10977a) == 0) {
                if (l52Var3.isEmpty()) {
                    return jc4.f8334d;
                }
                l52 l52VarMo6394r = l52Var3.mo6394r();
                this = this.mo6683e(l52VarMo6394r.getKey(), l52VarMo6394r.getValue(), null, ((n52) l52Var3).m7655k());
            }
            n52VarMo6683e = this.mo6683e(null, null, null, this.f10980d.mo6389j(obj, comparator));
        }
        return n52VarMo6683e.m7653f();
    }

    /* JADX INFO: renamed from: k */
    public final l52 m7655k() {
        if (this.f10979c.isEmpty()) {
            return jc4.f8334d;
        }
        if (!this.f10979c.mo6383d() && !this.f10979c.mo6381b().mo6383d()) {
            this = m7654i();
        }
        return this.mo6683e(null, null, ((n52) this.f10979c).m7655k(), null).m7653f();
    }

    /* JADX INFO: renamed from: l */
    public final n52 m7656l() {
        return (n52) this.f10979c.mo6391m(mo6684g(), null, mo6391m(1, ((n52) this.f10979c).f10980d, null));
    }

    /* JADX INFO: renamed from: n */
    public void mo6685n(n52 n52Var) {
        this.f10979c = n52Var;
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: q */
    public final l52 mo6393q() {
        return this.f10980d;
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: r */
    public final l52 mo6394r() {
        return this.f10979c.isEmpty() ? this : this.f10979c.mo6394r();
    }

    @Override // p000.l52
    /* JADX INFO: renamed from: v */
    public final l52 mo6398v() {
        l52 l52Var = this.f10980d;
        return l52Var.isEmpty() ? this : l52Var.mo6398v();
    }
}
