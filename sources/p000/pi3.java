package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pi3 extends z80 {

    /* JADX INFO: renamed from: a */
    public mi3 f13467a;

    /* JADX INFO: renamed from: b */
    public String f13468b;

    /* JADX INFO: renamed from: c */
    public int f13469c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f13470d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ mi3 f13471e;

    /* JADX INFO: renamed from: f */
    public int f13472f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi3(mi3 mi3Var, Continuation<? super pi3> continuation) {
        super(continuation);
        this.f13471e = mi3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13470d = obj;
        this.f13472f |= Integer.MIN_VALUE;
        mi3.C2524a c2524a = mi3.Companion;
        return this.f13471e.m7508f(null, this);
    }
}
