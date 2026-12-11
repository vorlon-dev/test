package io.ktor.network.sockets;

import kotlin.Unit;
import p000.l91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SocketBase$attachFor$1 implements l91 {
    final /* synthetic */ SocketBase this$0;

    public SocketBase$attachFor$1(SocketBase socketBase) {
        this.this$0 = socketBase;
    }

    @Override // p000.l91
    public /* bridge */ /* synthetic */ Object invoke() {
        m12217invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m12217invoke() {
        this.this$0.checkChannels();
    }
}
