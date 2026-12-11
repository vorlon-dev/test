package p000;

import android.content.Context;
import com.zen.music.zenmusic.material3.Material3Tokens;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qh2 implements MethodChannel.MethodCallHandler, la4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f14153a;

    public /* synthetic */ qh2(Context context) {
        this.f14153a = context;
    }

    @Override // p000.la4
    /* JADX INFO: renamed from: d */
    public ma4 mo7118d(ka4 ka4Var) {
        ka4.Companion.getClass();
        String str = ka4Var.f9052b;
        ia4 ia4Var = ka4Var.f9053c;
        ia4Var.getClass();
        if (str != null && str.length() != 0) {
            return new h91(this.f14153a, str, ia4Var, true, true);
        }
        C0522cg.m1952l("Must set a non-null database name to a configuration that uses the no backup directory.");
        return null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Material3Tokens.register$lambda$0(this.f14153a, methodCall, result);
    }
}
