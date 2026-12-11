package io.ktor.client.plugins;

import io.ktor.client.plugins.internal.ByteChannelReplay;
import p000.h12;
import p000.l91;

/* JADX INFO: renamed from: io.ktor.client.plugins.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1836a implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7402a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7403b;

    public /* synthetic */ C1836a(Object obj, int i) {
        this.f7402a = i;
        this.f7403b = obj;
    }

    @Override // p000.l91
    public final Object invoke() {
        int i = this.f7402a;
        Object obj = this.f7403b;
        switch (i) {
            case 0:
                return DefaultTransformKt.C18252.invokeSuspend$lambda$1$lambda$0((h12) obj);
            default:
                return ((ByteChannelReplay) obj).replay();
        }
    }
}
