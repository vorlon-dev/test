package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ua2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f16859a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua2(boolean z) {
        super(1);
        this.f16859a = z;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        na2 na2Var = (na2) obj;
        na2Var.getClass();
        if (this.f16859a) {
            xd4.m11264f(true, new ia2(na2Var, null));
        }
        return Unit.INSTANCE;
    }
}
