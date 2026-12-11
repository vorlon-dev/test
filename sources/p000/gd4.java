package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gd4 extends z80 {

    /* JADX INFO: renamed from: a */
    public String f5807a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f5808b;

    /* JADX INFO: renamed from: c */
    public int f5809c;

    public gd4(Continuation<? super gd4> continuation) {
        super(continuation);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f5808b = obj;
        this.f5809c |= Integer.MIN_VALUE;
        return xd4.m11259a(null, null, this);
    }
}
