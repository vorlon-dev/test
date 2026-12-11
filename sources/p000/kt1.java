package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kt1 extends z80 {

    /* JADX INFO: renamed from: a */
    public mt1 f9442a;

    /* JADX INFO: renamed from: b */
    public String f9443b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f9444c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ mt1 f9445d;

    /* JADX INFO: renamed from: e */
    public int f9446e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt1(mt1 mt1Var, Continuation<? super kt1> continuation) {
        super(continuation);
        this.f9445d = mt1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9444c = obj;
        this.f9446e |= Integer.MIN_VALUE;
        return this.f9445d.m7557a(null, null, this);
    }
}
