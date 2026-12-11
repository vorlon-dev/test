package p000;

import io.ktor.client.request.forms.FormDslKt;
import io.ktor.client.request.forms.MultiPartFormDataContent;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t51 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15868a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ byte[] f15869b;

    public /* synthetic */ t51(Object obj) {
        this.f15869b = (byte[]) obj;
    }

    @Override // p000.l91
    public final Object invoke() {
        int i = this.f15868a;
        byte[] bArr = this.f15869b;
        switch (i) {
            case 0:
                return FormDslKt.formData$lambda$9$lambda$4(bArr);
            default:
                return MultiPartFormDataContent.rawParts$lambda$3$lambda$2(bArr);
        }
    }

    public /* synthetic */ t51(byte[] bArr) {
        this.f15869b = bArr;
    }
}
