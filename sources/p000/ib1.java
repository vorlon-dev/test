package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ib1 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public final kb1 f7107a;

    /* JADX INFO: renamed from: b */
    public kb1 f7108b;

    public ib1(kb1 kb1Var) {
        this.f7107a = kb1Var;
        if (kb1Var.m6713g()) {
            C0522cg.m1952l("Default instance must be immutable.");
            throw null;
        }
        this.f7108b = kb1Var.m6715i();
    }

    /* JADX INFO: renamed from: a */
    public final kb1 m4892a() {
        kb1 kb1VarM4893c = m4893c();
        kb1VarM4893c.getClass();
        if (kb1.m6709f(kb1VarM4893c, true)) {
            return kb1VarM4893c;
        }
        throw new go4();
    }

    /* JADX INFO: renamed from: c */
    public final kb1 m4893c() {
        boolean zM6713g = this.f7108b.m6713g();
        kb1 kb1Var = this.f7108b;
        if (!zM6713g) {
            return kb1Var;
        }
        kb1Var.getClass();
        nh3 nh3Var = nh3.f11159c;
        nh3Var.getClass();
        nh3Var.m7734a(kb1Var.getClass()).makeImmutable(kb1Var);
        kb1Var.m6714h();
        return this.f7108b;
    }

    public final Object clone() {
        ib1 ib1Var = (ib1) this.f7107a.mo3380c(5);
        ib1Var.f7108b = m4893c();
        return ib1Var;
    }

    /* JADX INFO: renamed from: d */
    public final void m4894d() {
        if (this.f7108b.m6713g()) {
            return;
        }
        kb1 kb1VarM6715i = this.f7107a.m6715i();
        kb1 kb1Var = this.f7108b;
        nh3 nh3Var = nh3.f11159c;
        nh3Var.getClass();
        nh3Var.m7734a(kb1VarM6715i.getClass()).mergeFrom(kb1VarM6715i, kb1Var);
        this.f7108b = kb1VarM6715i;
    }
}
