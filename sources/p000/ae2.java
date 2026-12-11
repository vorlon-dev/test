package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ae2 extends z80 {

    /* JADX INFO: renamed from: a */
    public yd2 f233a;

    /* JADX INFO: renamed from: b */
    public xd2 f234b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f235c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ yd2 f236d;

    /* JADX INFO: renamed from: e */
    public int f237e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae2(yd2 yd2Var, Continuation<? super ae2> continuation) {
        super(continuation);
        this.f236d = yd2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f235c = obj;
        this.f237e |= Integer.MIN_VALUE;
        yd2.C3043a c3043a = yd2.Companion;
        return this.f236d.m11590c(null, this);
    }
}
