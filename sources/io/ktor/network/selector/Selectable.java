package io.ktor.network.selector;

import java.io.Closeable;
import java.nio.channels.SelectableChannel;
import p000.on0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface Selectable extends Closeable, on0 {
    @Override // p000.on0
    /* synthetic */ void dispose();

    SelectableChannel getChannel();

    int getInterestedOps();

    InterestSuspensionsMap getSuspensions();

    void interestOp(SelectInterest selectInterest, boolean z);

    boolean isClosed();
}
