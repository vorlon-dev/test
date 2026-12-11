package p000;

import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o40 {

    /* JADX INFO: renamed from: a */
    public String f11584a = null;

    /* JADX INFO: renamed from: b */
    public final HashSet f11585b;

    /* JADX INFO: renamed from: c */
    public final HashSet f11586c;

    /* JADX INFO: renamed from: d */
    public int f11587d;

    /* JADX INFO: renamed from: e */
    public int f11588e;

    /* JADX INFO: renamed from: f */
    public h50 f11589f;

    /* JADX INFO: renamed from: g */
    public final HashSet f11590g;

    public o40(Class cls, Class[] clsArr) {
        HashSet hashSet = new HashSet();
        this.f11585b = hashSet;
        this.f11586c = new HashSet();
        this.f11587d = 0;
        this.f11588e = 0;
        this.f11590g = new HashSet();
        hashSet.add(mj3.m7512a(cls));
        for (Class cls2 : clsArr) {
            nz1.m7907f(cls2, "Null interface");
            this.f11585b.add(mj3.m7512a(cls2));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7957a(xl0 xl0Var) {
        if (this.f11585b.contains(xl0Var.f19046a)) {
            C0522cg.m1952l("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.f11586c.add(xl0Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public final p40 m7958b() {
        if (this.f11589f != null) {
            return new p40(this.f11584a, new HashSet(this.f11585b), new HashSet(this.f11586c), this.f11587d, this.f11588e, this.f11589f, this.f11590g);
        }
        C0522cg.m1953m("Missing required property: factory.");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m7959c(int i) {
        if (this.f11587d == 0) {
            this.f11587d = i;
        } else {
            C0522cg.m1953m("Instantiation type has already been set.");
        }
    }

    public o40(mj3 mj3Var, mj3[] mj3VarArr) {
        HashSet hashSet = new HashSet();
        this.f11585b = hashSet;
        this.f11586c = new HashSet();
        this.f11587d = 0;
        this.f11588e = 0;
        this.f11590g = new HashSet();
        hashSet.add(mj3Var);
        for (mj3 mj3Var2 : mj3VarArr) {
            nz1.m7907f(mj3Var2, "Null interface");
        }
        Collections.addAll(this.f11585b, mj3VarArr);
    }
}
