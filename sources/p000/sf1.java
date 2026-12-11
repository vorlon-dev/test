package p000;

import io.ktor.http.Url;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sf1 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15408a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f15409b;

    public /* synthetic */ sf1(int i, List list) {
        this.f15408a = i;
        this.f15409b = list;
    }

    @Override // p000.l91
    public final Object invoke() {
        int i = this.f15408a;
        List list = this.f15409b;
        switch (i) {
            case 0:
                return list;
            case 1:
                return ((s42) list.get(0)).mo7534b();
            case 2:
                return ((s42) list.get(0)).mo7534b();
            default:
                return Url.segments_delegate$lambda$1(list);
        }
    }
}
