package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a33 implements c72, InterfaceC2762rv {

    /* JADX INFO: renamed from: a */
    public final w62 f60a;

    /* JADX INFO: renamed from: b */
    public final u23 f61b;

    /* JADX INFO: renamed from: c */
    public b33 f62c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ c33 f63d;

    public a33(c33 c33Var, w62 w62Var, u23 u23Var) {
        u23Var.getClass();
        this.f63d = c33Var;
        this.f60a = w62Var;
        this.f61b = u23Var;
        w62Var.mo4828a(this);
    }

    @Override // p000.InterfaceC2762rv
    public final void cancel() {
        this.f60a.mo4829b(this);
        this.f61b.removeCancellable(this);
        b33 b33Var = this.f62c;
        if (b33Var != null) {
            b33Var.cancel();
        }
        this.f62c = null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.c72
    /* JADX INFO: renamed from: z */
    public final void mo128z(f72 f72Var, u62 u62Var) {
        if (u62Var != u62.ON_START) {
            if (u62Var != u62.ON_STOP) {
                if (u62Var == u62.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                b33 b33Var = this.f62c;
                if (b33Var != null) {
                    b33Var.cancel();
                    return;
                }
                return;
            }
        }
        c33 c33Var = this.f63d;
        c33Var.getClass();
        u23 u23Var = this.f61b;
        u23Var.getClass();
        c33Var.f1995b.addLast(u23Var);
        b33 b33Var2 = new b33(c33Var, u23Var);
        u23Var.addCancellable(b33Var2);
        c33Var.m1813e();
        u23Var.setEnabledChangedCallback$activity_release(new ed0(0, c33Var, c33.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 4));
        this.f62c = b33Var2;
    }
}
