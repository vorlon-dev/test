package io.ktor.client.plugins.cache.storage;

import p000.l91;

/* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1863a implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7405a;

    public /* synthetic */ C1863a(int i) {
        this.f7405a = i;
    }

    @Override // p000.l91
    public final Object invoke() {
        switch (this.f7405a) {
            case 0:
                return FileCacheStorage.readCache$lambda$2();
            default:
                return FileCacheStorage.C18592.invokeSuspend$lambda$0();
        }
    }
}
