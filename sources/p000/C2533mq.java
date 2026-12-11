package p000;

import kotlin.Unit;

/* JADX INFO: renamed from: mq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2533mq extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2378jq f10733a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2533mq(C2378jq c2378jq) {
        super(0);
        this.f10733a = c2378jq;
    }

    @Override // p000.l91
    public final Object invoke() {
        C2378jq.a aVar = C2378jq.Companion;
        this.f10733a.m6561a("completed");
        return Unit.INSTANCE;
    }
}
