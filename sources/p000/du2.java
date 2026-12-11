package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class du2 implements Iterator {

    /* JADX INFO: renamed from: a */
    public yt2 f3909a;

    /* JADX INFO: renamed from: b */
    public yt2 f3910b;

    /* JADX INFO: renamed from: c */
    public yt2 f3911c;

    /* JADX INFO: renamed from: d */
    public yt2 f3912d;

    /* JADX INFO: renamed from: e */
    public yt2 f3913e;

    /* JADX INFO: renamed from: f */
    public final Class f3914f;

    public du2(yt2 yt2Var, Class cls) {
        oq4.m8563C(yt2Var);
        this.f3914f = cls;
        if (cls.isInstance(yt2Var)) {
            this.f3910b = yt2Var;
        }
        this.f3911c = yt2Var;
        this.f3912d = yt2Var;
        this.f3909a = yt2Var;
        this.f3913e = yt2Var.mo4263x();
    }

    /* JADX INFO: renamed from: a */
    public final void m3195a() {
        yt2 yt2Var;
        if (this.f3910b != null) {
            return;
        }
        if (this.f3913e != null && this.f3911c.f20004a == null) {
            this.f3911c = this.f3912d;
        }
        yt2 yt2VarMo4263x = this.f3911c;
        do {
            yt2Var = null;
            if (yt2VarMo4263x.mo4256h() > 0) {
                yt2VarMo4263x = yt2VarMo4263x.m11744g(0);
            } else {
                yt2 yt2Var2 = this.f3909a;
                yt2Var2.getClass();
                if (yt2Var2 == yt2VarMo4263x) {
                    yt2VarMo4263x = null;
                } else if (yt2VarMo4263x.m11749q() != null) {
                    yt2VarMo4263x = yt2VarMo4263x.m11749q();
                } else {
                    do {
                        yt2VarMo4263x = yt2VarMo4263x.mo4263x();
                        if (yt2VarMo4263x != null) {
                            yt2 yt2Var3 = this.f3909a;
                            yt2Var3.getClass();
                            if (yt2Var3 == yt2VarMo4263x) {
                            }
                        }
                        this.f3910b = yt2Var;
                    } while (yt2VarMo4263x.m11749q() == null);
                    yt2VarMo4263x = yt2VarMo4263x.m11749q();
                }
            }
            if (yt2VarMo4263x == null) {
            }
            this.f3910b = yt2Var;
        } while (!this.f3914f.isInstance(yt2VarMo4263x));
        yt2Var = yt2VarMo4263x;
        this.f3910b = yt2Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        m3195a();
        return this.f3910b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        m3195a();
        yt2 yt2Var = this.f3910b;
        if (yt2Var == null) {
            qg1.m9207o();
            return null;
        }
        this.f3912d = this.f3911c;
        this.f3911c = yt2Var;
        this.f3913e = yt2Var.mo4263x();
        this.f3910b = null;
        return yt2Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f3911c.m11752z();
    }
}
