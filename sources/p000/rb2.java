package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rb2 extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f14682a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14683b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ sb2 f14684c;

    /* JADX INFO: renamed from: d */
    public int f14685d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb2(sb2 sb2Var, Continuation<? super rb2> continuation) {
        super(continuation);
        this.f14684c = sb2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f14683b = obj;
        this.f14685d |= Integer.MIN_VALUE;
        return this.f14684c.m9802d(this);
    }
}
