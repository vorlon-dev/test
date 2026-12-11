package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mv1 extends z80 {

    /* JADX INFO: renamed from: a */
    public uu1 f10819a;

    /* JADX INFO: renamed from: b */
    public at1 f10820b;

    /* JADX INFO: renamed from: c */
    public fr2 f10821c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f10822d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ uu1 f10823e;

    /* JADX INFO: renamed from: f */
    public int f10824f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv1(uu1 uu1Var, Continuation<? super mv1> continuation) {
        super(continuation);
        this.f10823e = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10822d = obj;
        this.f10824f |= Integer.MIN_VALUE;
        return this.f10823e.m10454I(null, this);
    }
}
