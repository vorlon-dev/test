package p000;

import android.app.Activity;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yt1 extends z80 {

    /* JADX INFO: renamed from: a */
    public ut1 f19998a;

    /* JADX INFO: renamed from: b */
    public Activity f19999b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f20000c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ut1 f20001d;

    /* JADX INFO: renamed from: e */
    public int f20002e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt1(ut1 ut1Var, Continuation<? super yt1> continuation) {
        super(continuation);
        this.f20001d = ut1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f20000c = obj;
        this.f20002e |= Integer.MIN_VALUE;
        ut1.C2886a c2886a = ut1.Companion;
        return this.f20001d.m10432e(null, this);
    }
}
