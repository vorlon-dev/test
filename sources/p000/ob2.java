package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ob2 extends z80 {

    /* JADX INFO: renamed from: a */
    public sb2 f11710a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f11711b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ sb2 f11712c;

    /* JADX INFO: renamed from: d */
    public int f11713d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob2(sb2 sb2Var, Continuation<? super ob2> continuation) {
        super(continuation);
        this.f11712c = sb2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11711b = obj;
        this.f11713d |= Integer.MIN_VALUE;
        return this.f11712c.m9800b(this);
    }
}
