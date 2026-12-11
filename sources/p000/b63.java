package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class b63 extends z80 {

    /* JADX INFO: renamed from: a */
    public z53 f1352a;

    /* JADX INFO: renamed from: b */
    public long f1353b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f1354c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ z53 f1355d;

    /* JADX INFO: renamed from: e */
    public int f1356e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b63(z53 z53Var, Continuation<? super b63> continuation) {
        super(continuation);
        this.f1355d = z53Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f1354c = obj;
        this.f1356e |= Integer.MIN_VALUE;
        return this.f1355d.m11884b(0L, this);
    }
}
