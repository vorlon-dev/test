package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class t43 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ f43 f15849a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f15850b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t43(f43 f43Var, String str) {
        super(0);
        this.f15849a = f43Var;
        this.f15850b = str;
    }

    @Override // p000.l91
    public final Object invoke() {
        ym4.m11670C(new s43(this.f15849a, this.f15850b, null));
        return Unit.INSTANCE;
    }
}
