package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ru1 extends z80 {

    /* JADX INFO: renamed from: a */
    public uu1 f15016a;

    /* JADX INFO: renamed from: b */
    public at1 f15017b;

    /* JADX INFO: renamed from: c */
    public String f15018c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f15019d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ uu1 f15020e;

    /* JADX INFO: renamed from: f */
    public int f15021f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru1(uu1 uu1Var, Continuation<? super ru1> continuation) {
        super(continuation);
        this.f15020e = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15019d = obj;
        this.f15021f |= Integer.MIN_VALUE;
        return uu1.m10446y(this.f15020e, null, null, this);
    }
}
