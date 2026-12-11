package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mu4 extends z80 {

    /* JADX INFO: renamed from: a */
    public ju4 f10810a;

    /* JADX INFO: renamed from: b */
    public i13 f10811b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10812c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ju4 f10813d;

    /* JADX INFO: renamed from: e */
    public int f10814e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu4(ju4 ju4Var, Continuation<? super mu4> continuation) {
        super(continuation);
        this.f10813d = ju4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10812c = obj;
        this.f10814e |= Integer.MIN_VALUE;
        return ju4.m6590b(this.f10813d, this);
    }
}
