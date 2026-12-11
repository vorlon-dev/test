package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kb3 extends o92 {

    /* JADX INFO: renamed from: f */
    public final gk5 f9080f;

    /* JADX INFO: renamed from: g */
    public rl5 f9081g;

    /* JADX INFO: renamed from: h */
    public x60 f9082h = x60.f18736d;

    public kb3(gk5 gk5Var) {
        this.f9080f = gk5Var;
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: a */
    public final j64 mo4461a(l92 l92Var) {
        Boolean bool;
        List list = l92Var.f9740a;
        if (list.isEmpty()) {
            j64 j64VarM6334h = j64.f8227o.m6334h("NameResolver returned no usable address. addrs=" + list + ", attrs=" + l92Var.f9741b);
            mo4462c(j64VarM6334h);
            return j64VarM6334h;
        }
        Object obj = l92Var.f9742c;
        if ((obj instanceof ib3) && (bool = ((ib3) obj).f7121a) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(list);
            Collections.shuffle(arrayList, new Random());
            list = arrayList;
        }
        rl5 rl5Var = this.f9081g;
        if (rl5Var == null) {
            j92 j92VarM6366c = j92.m6366c();
            j92VarM6366c.m6369d(list);
            j92 j92Var = new j92(j92VarM6366c.f8281b, j92VarM6366c.f8282c, j92VarM6366c.f8283d);
            gk5 gk5Var = this.f9080f;
            rl5 rl5VarMo1846h = gk5Var.mo1846h(j92Var);
            rl5VarMo1846h.mo3083x(new gg1(2, this, rl5VarMo1846h));
            this.f9081g = rl5VarMo1846h;
            jb3 jb3Var = new jb3(k92.m6703b(rl5VarMo1846h, null));
            x60 x60Var = x60.f18733a;
            this.f9082h = x60Var;
            gk5Var.mo1844I(x60Var, jb3Var);
            rl5VarMo1846h.mo3081v();
        } else {
            rl5Var.mo3076B(list);
        }
        return j64.f8217e;
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: c */
    public final void mo4462c(j64 j64Var) {
        rl5 rl5Var = this.f9081g;
        if (rl5Var != null) {
            rl5Var.mo3082w();
            this.f9081g = null;
        }
        jb3 jb3Var = new jb3(k92.m6702a(j64Var));
        x60 x60Var = x60.f18735c;
        this.f9082h = x60Var;
        this.f9080f.mo1844I(x60Var, jb3Var);
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: e */
    public final void mo4463e() {
        rl5 rl5Var = this.f9081g;
        if (rl5Var != null) {
            rl5Var.mo3081v();
        }
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: f */
    public final void mo4464f() {
        rl5 rl5Var = this.f9081g;
        if (rl5Var != null) {
            rl5Var.mo3082w();
        }
    }
}
