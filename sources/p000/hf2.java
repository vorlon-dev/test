package p000;

import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hf2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6587a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f6588b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f6589c;

    public /* synthetic */ hf2(MethodChannel.Result result, Map map, int i) {
        this.f6587a = i;
        this.f6588b = result;
        this.f6589c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6587a) {
            case 0:
                this.f6588b.success(this.f6589c);
                break;
            case 1:
                this.f6588b.success(this.f6589c);
                break;
            case 2:
                this.f6588b.success(this.f6589c);
                break;
            case 3:
                this.f6588b.success(this.f6589c);
                break;
            case 4:
                this.f6588b.success(this.f6589c);
                break;
            case 5:
                this.f6588b.success(this.f6589c);
                break;
            default:
                this.f6588b.success(this.f6589c);
                break;
        }
    }
}
