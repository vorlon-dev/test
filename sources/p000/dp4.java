package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dp4 implements da0 {
    public static final cp4 Companion = new cp4();

    /* JADX INFO: renamed from: a */
    public final dp4 f3838a;

    /* JADX INFO: renamed from: b */
    public final tg0 f3839b;

    public dp4(dp4 dp4Var, tg0 tg0Var) {
        this.f3838a = dp4Var;
        this.f3839b = tg0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m3143a(tg0 tg0Var) {
        if (this.f3839b == tg0Var) {
            C0522cg.m1953m("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        dp4 dp4Var = this.f3838a;
        if (dp4Var != null) {
            dp4Var.m3143a(tg0Var);
        }
    }

    @Override // p000.fa0
    public final Object fold(Object obj, ba1 ba1Var) {
        return ba1Var.invoke(obj, this);
    }

    @Override // p000.fa0
    public final /* bridge */ da0 get(ea0 ea0Var) {
        return rl5.m9594i(this, ea0Var);
    }

    @Override // p000.da0
    public final ea0 getKey() {
        return jc4.f8337v;
    }

    @Override // p000.fa0
    public final /* bridge */ fa0 minusKey(ea0 ea0Var) {
        return rl5.m9598r(this, ea0Var);
    }

    @Override // p000.fa0
    public final /* bridge */ fa0 plus(fa0 fa0Var) {
        return rl5.m9600t(this, fa0Var);
    }
}
