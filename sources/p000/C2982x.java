package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: x */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2982x extends z80 {

    /* JADX INFO: renamed from: a */
    public ks3 f18631a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f18632b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ hg0 f18633c;

    /* JADX INFO: renamed from: d */
    public int f18634d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2982x(hg0 hg0Var, Continuation continuation) {
        super(continuation);
        this.f18633c = hg0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f18632b = obj;
        this.f18634d |= Integer.MIN_VALUE;
        return this.f18633c.collect(null, this);
    }
}
