package p000;

import android.content.Context;
import android.content.Intent;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dy2 extends z80 {

    /* JADX INFO: renamed from: a */
    public fy2 f3961a;

    /* JADX INFO: renamed from: b */
    public Context f3962b;

    /* JADX INFO: renamed from: c */
    public Intent f3963c;

    /* JADX INFO: renamed from: d */
    public Object f3964d;

    /* JADX INFO: renamed from: e */
    public ax2 f3965e;

    /* JADX INFO: renamed from: f */
    public boolean f3966f;

    /* JADX INFO: renamed from: v */
    public /* synthetic */ Object f3967v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ fy2 f3968w;

    /* JADX INFO: renamed from: x */
    public int f3969x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy2(fy2 fy2Var, Continuation<? super dy2> continuation) {
        super(continuation);
        this.f3968w = fy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f3967v = obj;
        this.f3969x |= Integer.MIN_VALUE;
        return this.f3968w.m3979d(null, null, this);
    }
}
