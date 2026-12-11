package p000;

import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ws2 extends i15 {

    /* JADX INFO: renamed from: m */
    public final OkHttpClient f18532m;

    public ws2() {
        super(8);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        jg1 jg1Var = new jg1(22);
        if (jg1Var != builder.f12097m) {
            builder.f12083D = null;
        }
        builder.f12097m = jg1Var;
        vs2 vs2Var = new vs2();
        if (vs2Var != builder.f12099o) {
            builder.f12083D = null;
        }
        builder.f12099o = vs2Var;
        xh2 xh2Var = new xh2(18);
        if (xh2Var != builder.f12100p) {
            builder.f12083D = null;
        }
        builder.f12100p = xh2Var;
        this.f18532m = new OkHttpClient(builder);
    }
}
