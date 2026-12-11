package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ny2 extends z80 {

    /* JADX INFO: renamed from: a */
    public iy2 f11459a;

    /* JADX INFO: renamed from: b */
    public boolean f11460b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f11461c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ iy2 f11462d;

    /* JADX INFO: renamed from: e */
    public int f11463e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny2(iy2 iy2Var, Continuation<? super ny2> continuation) {
        super(continuation);
        this.f11462d = iy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11461c = obj;
        this.f11463e |= Integer.MIN_VALUE;
        return this.f11462d.m5808j(false, this);
    }
}
