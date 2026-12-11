package p000;

import kotlin.Unit;

/* JADX INFO: renamed from: bn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0486bn extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0041an f1640a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0486bn(C0041an c0041an) {
        super(0);
        this.f1640a = c0041an;
    }

    @Override // p000.l91
    public final Object invoke() {
        C0041an c0041an = this.f1640a;
        synchronized (c0041an.f434d) {
            c0041an.f435e = 0L;
            c0041an.m416b();
        }
        return Unit.INSTANCE;
    }
}
