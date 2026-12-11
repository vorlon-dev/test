package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class n94 extends z80 {

    /* JADX INFO: renamed from: a */
    public h94 f11039a;

    /* JADX INFO: renamed from: b */
    public yo4 f11040b;

    /* JADX INFO: renamed from: c */
    public yo4 f11041c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f11042d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ h94 f11043e;

    /* JADX INFO: renamed from: f */
    public int f11044f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n94(h94 h94Var, Continuation<? super n94> continuation) {
        super(continuation);
        this.f11043e = h94Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11042d = obj;
        this.f11044f |= Integer.MIN_VALUE;
        h94.C1514a c1514a = h94.Companion;
        return this.f11043e.m4452g(null, null, this);
    }
}
