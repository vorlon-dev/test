package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tv0 extends IllegalStateException {

    /* JADX INFO: renamed from: a */
    public final uv0 f16516a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv0(uv0 uv0Var, String str, Throwable th) {
        super(str, th);
        uv0Var.getClass();
        str.getClass();
        this.f16516a = uv0Var;
    }

    public /* synthetic */ tv0(uv0 uv0Var, String str, Throwable th, int i, si0 si0Var) {
        this(uv0Var, str, (i & 4) != 0 ? null : th);
    }
}
