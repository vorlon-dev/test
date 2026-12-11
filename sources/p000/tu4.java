package p000;

import android.app.Activity;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tu4 extends z80 {

    /* JADX INFO: renamed from: a */
    public ju4 f16504a;

    /* JADX INFO: renamed from: b */
    public Activity f16505b;

    /* JADX INFO: renamed from: c */
    public String f16506c;

    /* JADX INFO: renamed from: d */
    public i13 f16507d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f16508e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ju4 f16509f;

    /* JADX INFO: renamed from: v */
    public int f16510v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu4(ju4 ju4Var, Continuation<? super tu4> continuation) {
        super(continuation);
        this.f16509f = ju4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f16508e = obj;
        this.f16510v |= Integer.MIN_VALUE;
        return this.f16509f.m6597i(null, null, false, this);
    }
}
