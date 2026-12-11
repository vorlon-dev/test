package io.ktor.http.content;

import p000.l91;

/* JADX INFO: renamed from: io.ktor.http.content.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1985a implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7421a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ OutgoingContent f7422b;

    public /* synthetic */ C1985a(OutgoingContent outgoingContent, int i) {
        this.f7421a = i;
        this.f7422b = outgoingContent;
    }

    @Override // p000.l91
    public final Object invoke() {
        int i = this.f7421a;
        OutgoingContent outgoingContent = this.f7422b;
        switch (i) {
            case 0:
                return CompressedReadChannelResponse.headers_delegate$lambda$2((CompressedReadChannelResponse) outgoingContent);
            default:
                return CompressedWriteChannelResponse.headers_delegate$lambda$2((CompressedWriteChannelResponse) outgoingContent);
        }
    }
}
