package p000;

import android.content.Intent;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class cy2 extends z80 {

    /* JADX INFO: renamed from: a */
    public fy2 f3318a;

    /* JADX INFO: renamed from: b */
    public Intent f3319b;

    /* JADX INFO: renamed from: c */
    public String f3320c;

    /* JADX INFO: renamed from: d */
    public boolean f3321d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f3322e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ fy2 f3323f;

    /* JADX INFO: renamed from: v */
    public int f3324v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy2(fy2 fy2Var, Continuation<? super cy2> continuation) {
        super(continuation);
        this.f3323f = fy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f3322e = obj;
        this.f3324v |= Integer.MIN_VALUE;
        return this.f3323f.m3977b(null, null, false, this);
    }
}
