package io.ktor.client.request.forms;

import p000.l91;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ChannelProvider {
    private final l91 block;
    private final Long size;

    public ChannelProvider(Long l, l91 l91Var) {
        l91Var.getClass();
        this.size = l;
        this.block = l91Var;
    }

    public final l91 getBlock() {
        return this.block;
    }

    public final Long getSize() {
        return this.size;
    }

    public /* synthetic */ ChannelProvider(Long l, l91 l91Var, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : l, l91Var);
    }
}
