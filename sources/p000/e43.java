package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e43 extends z80 {

    /* JADX INFO: renamed from: a */
    public f43 f4066a;

    /* JADX INFO: renamed from: b */
    public String f4067b;

    /* JADX INFO: renamed from: c */
    public long f4068c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f4069d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ f43 f4070e;

    /* JADX INFO: renamed from: f */
    public int f4071f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e43(f43 f43Var, Continuation<? super e43> continuation) {
        super(continuation);
        this.f4070e = f43Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f4069d = obj;
        this.f4071f |= Integer.MIN_VALUE;
        return this.f4070e.m3528c(null, null, this);
    }
}
