package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kb2 extends z80 {

    /* JADX INFO: renamed from: a */
    public ib2 f9074a;

    /* JADX INFO: renamed from: b */
    public Object f9075b;

    /* JADX INFO: renamed from: c */
    public fr2 f9076c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f9077d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ib2 f9078e;

    /* JADX INFO: renamed from: f */
    public int f9079f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb2(ib2 ib2Var, Continuation<? super kb2> continuation) {
        super(continuation);
        this.f9078e = ib2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9077d = obj;
        this.f9079f |= Integer.MIN_VALUE;
        return this.f9078e.m4896b(null, this);
    }
}
