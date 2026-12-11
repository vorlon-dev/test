package androidx.media3.datasource;

import java.util.Map;
import p000.je3;

/* JADX INFO: renamed from: androidx.media3.datasource.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0145a implements je3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f692a;

    public /* synthetic */ C0145a(int i) {
        this.f692a = i;
    }

    @Override // p000.je3
    public final boolean apply(Object obj) {
        switch (this.f692a) {
            case 0:
                return DefaultHttpDataSource.NullFilteringHeadersMap.lambda$entrySet$1((Map.Entry) obj);
            default:
                return DefaultHttpDataSource.NullFilteringHeadersMap.lambda$keySet$0((String) obj);
        }
    }
}
