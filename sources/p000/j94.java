package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class j94 extends z80 {

    /* JADX INFO: renamed from: a */
    public h94 f8286a;

    /* JADX INFO: renamed from: b */
    public ld0 f8287b;

    /* JADX INFO: renamed from: c */
    public String f8288c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f8289d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ h94 f8290e;

    /* JADX INFO: renamed from: f */
    public int f8291f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j94(h94 h94Var, Continuation<? super j94> continuation) {
        super(continuation);
        this.f8290e = h94Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8289d = obj;
        this.f8291f |= Integer.MIN_VALUE;
        h94.C1514a c1514a = h94.Companion;
        return this.f8290e.m4449d(null, null, this);
    }
}
