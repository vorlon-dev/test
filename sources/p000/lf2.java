package p000;

import com.zen.music.zenmusic.MainActivity;
import com.zen.music.zenmusic.ZenWallPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lf2 implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9877a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MainActivity f9878b;

    public /* synthetic */ lf2(MainActivity mainActivity, int i) {
        this.f9877a = i;
        this.f9878b = mainActivity;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        int i = this.f9877a;
        MainActivity mainActivity = this.f9878b;
        switch (i) {
            case 0:
                MainActivity.registerAudioChannel$lambda$0(mainActivity, methodCall, result);
                break;
            case 1:
                MainActivity.registerAiRemixChannel$lambda$0(mainActivity, methodCall, result);
                break;
            case 2:
                MainActivity.registerDspChannel$lambda$0(mainActivity, methodCall, result);
                break;
            case 3:
                MainActivity.registerInnertubexChannel$lambda$0(mainActivity, methodCall, result);
                break;
            default:
                ZenWallPlugin.register$lambda$0(mainActivity, methodCall, result);
                break;
        }
    }
}
