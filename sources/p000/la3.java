package p000;

import com.onesignal.core.activities.PermissionsActivity;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class la3 extends z80 {

    /* JADX INFO: renamed from: a */
    public PermissionsActivity f9756a;

    /* JADX INFO: renamed from: b */
    public String f9757b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f9758c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ PermissionsActivity f9759d;

    /* JADX INFO: renamed from: e */
    public int f9760e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la3(PermissionsActivity permissionsActivity, Continuation<? super la3> continuation) {
        super(continuation);
        this.f9759d = permissionsActivity;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9758c = obj;
        this.f9760e |= Integer.MIN_VALUE;
        return PermissionsActivity.m2602h(this.f9759d, null, this);
    }
}
