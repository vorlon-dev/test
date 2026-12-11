package p000;

import android.app.NotificationManager;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h03 extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f6268a;

    /* JADX INFO: renamed from: b */
    public String f6269b;

    /* JADX INFO: renamed from: c */
    public NotificationManager f6270c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f6271d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ l03 f6272e;

    /* JADX INFO: renamed from: f */
    public int f6273f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h03(l03 l03Var, Continuation<? super h03> continuation) {
        super(continuation);
        this.f6272e = l03Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f6271d = obj;
        this.f6273f |= Integer.MIN_VALUE;
        return this.f6272e.m7014a(null, this);
    }
}
