package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lv1 extends z80 {

    /* JADX INFO: renamed from: a */
    public uu1 f10204a;

    /* JADX INFO: renamed from: b */
    public at1 f10205b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10206c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ uu1 f10207d;

    /* JADX INFO: renamed from: e */
    public int f10208e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv1(uu1 uu1Var, Continuation<? super lv1> continuation) {
        super(continuation);
        this.f10207d = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10206c = obj;
        this.f10208e |= Integer.MIN_VALUE;
        return this.f10207d.m10453H(null, this);
    }
}
