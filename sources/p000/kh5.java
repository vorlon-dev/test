package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kh5 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public final mh5 f9242a;

    /* JADX INFO: renamed from: b */
    public mh5 f9243b;

    public kh5(mh5 mh5Var) {
        this.f9242a = mh5Var;
        if (mh5Var.m7497s()) {
            C0522cg.m1952l("Default instance must be immutable.");
            throw null;
        }
        this.f9243b = mh5Var.m7494p();
    }

    /* JADX INFO: renamed from: c */
    public static void m6823c(mh5 mh5Var, mh5 mh5Var2) {
        fi5 fi5Var = fi5.f5076c;
        fi5Var.getClass();
        fi5Var.m3636a(mh5Var.getClass()).mo1981h(mh5Var, mh5Var2);
    }

    /* JADX INFO: renamed from: a */
    public final void m6824a(mh5 mh5Var) {
        mh5 mh5Var2 = this.f9242a;
        if (mh5Var != null && !mh5Var2.getClass().isInstance(mh5Var)) {
            C0522cg.m1952l("mergeFrom(MessageLite) can only merge messages of the same type.");
        } else {
            if (mh5Var2.equals(mh5Var)) {
                return;
            }
            if (!this.f9243b.m7497s()) {
                m6827f();
            }
            m6823c(this.f9243b, mh5Var);
        }
    }

    public final Object clone() {
        kh5 kh5Var = (kh5) this.f9242a.mo1410d(5);
        boolean zM7497s = this.f9243b.m7497s();
        mh5 mh5Var = this.f9243b;
        if (zM7497s) {
            mh5Var.m7495q();
            mh5Var = this.f9243b;
        }
        kh5Var.f9243b = mh5Var;
        return kh5Var;
    }

    /* JADX INFO: renamed from: d */
    public final mh5 m6825d() {
        boolean zM7497s = this.f9243b.m7497s();
        mh5 mh5Var = this.f9243b;
        if (zM7497s) {
            mh5Var.m7495q();
            mh5Var = this.f9243b;
        }
        mh5Var.getClass();
        if (mh5.m7489n(mh5Var, true)) {
            return mh5Var;
        }
        throw new li5();
    }

    /* JADX INFO: renamed from: e */
    public final void m6826e() {
        if (this.f9243b.m7497s()) {
            return;
        }
        m6827f();
    }

    /* JADX INFO: renamed from: f */
    public final void m6827f() {
        mh5 mh5VarM7494p = this.f9242a.m7494p();
        m6823c(mh5VarM7494p, this.f9243b);
        this.f9243b = mh5VarM7494p;
    }
}
