package io.ktor.http.content;

import p000.ba1;

/* JADX INFO: renamed from: io.ktor.http.content.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1986b implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7423a;

    public /* synthetic */ C1986b(int i) {
        this.f7423a = i;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        boolean zHeaders_delegate$lambda$2$lambda$1$lambda$0;
        String str = (String) obj;
        String str2 = (String) obj2;
        switch (this.f7423a) {
            case 0:
                zHeaders_delegate$lambda$2$lambda$1$lambda$0 = CompressedReadChannelResponse.headers_delegate$lambda$2$lambda$1$lambda$0(str, str2);
                break;
            default:
                zHeaders_delegate$lambda$2$lambda$1$lambda$0 = CompressedWriteChannelResponse.headers_delegate$lambda$2$lambda$1$lambda$0(str, str2);
                break;
        }
        return Boolean.valueOf(zHeaders_delegate$lambda$2$lambda$1$lambda$0);
    }
}
