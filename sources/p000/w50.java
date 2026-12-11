package p000;

import io.ktor.client.engine.okhttp.OkHttpEngineKt;
import io.ktor.http.content.CompressedContentKt;
import io.ktor.http.content.OutgoingContent;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w50 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18064a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ OutgoingContent f18065b;

    public /* synthetic */ w50(OutgoingContent outgoingContent, int i) {
        this.f18064a = i;
        this.f18065b = outgoingContent;
    }

    @Override // p000.l91
    public final Object invoke() {
        int i = this.f18064a;
        OutgoingContent outgoingContent = this.f18065b;
        switch (i) {
            case 0:
                return CompressedContentKt.compressed$lambda$0(outgoingContent);
            case 1:
                return CompressedContentKt.compressed$lambda$1(outgoingContent);
            default:
                return OkHttpEngineKt.convertToOkHttpBody$lambda$3(outgoingContent);
        }
    }
}
