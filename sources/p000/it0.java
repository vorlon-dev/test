package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class it0 extends kt0 {

    /* JADX INFO: renamed from: c */
    public final C2891uv f7520c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ mt0 f7521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it0(mt0 mt0Var, long j, C2891uv c2891uv) {
        super(j);
        this.f7521d = mt0Var;
        this.f7520c = c2891uv;
    }

    @Override // java.lang.Runnable
    public final void run() throws zm0 {
        this.f7520c.m10470A(this.f7521d, Unit.INSTANCE);
    }

    @Override // p000.kt0
    public final String toString() {
        return super.toString() + this.f7520c;
    }
}
