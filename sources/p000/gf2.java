package p000;

import com.zen.music.zenmusic.MainActivity;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gf2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5842a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MainActivity f5843b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f5844c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MethodChannel.Result f5845d;

    public /* synthetic */ gf2(MainActivity mainActivity, String str, MethodChannel.Result result, int i) {
        this.f5842a = i;
        this.f5843b = mainActivity;
        this.f5844c = str;
        this.f5845d = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5842a;
        MethodChannel.Result result = this.f5845d;
        MainActivity mainActivity = this.f5843b;
        String str = this.f5844c;
        switch (i) {
            case 0:
                MainActivity.registerInnertubexChannel$lambda$0$2(mainActivity, str, result);
                break;
            case 1:
                MainActivity.registerInnertubexChannel$lambda$0$3(mainActivity, str, result);
                break;
            case 2:
                MainActivity.registerInnertubexChannel$lambda$0$4(mainActivity, str, result);
                break;
            case 3:
                MainActivity.registerInnertubexChannel$lambda$0$5(mainActivity, str, result);
                break;
            case 4:
                MainActivity.registerInnertubexChannel$lambda$0$6(mainActivity, str, result);
                break;
            case 5:
                MainActivity.registerInnertubexChannel$lambda$0$8(str, mainActivity, result);
                break;
            case 6:
                MainActivity.registerInnertubexChannel$lambda$0$9(str, mainActivity, result);
                break;
            default:
                MainActivity.registerDspChannel$lambda$0$0(str, mainActivity, result);
                break;
        }
    }

    public /* synthetic */ gf2(String str, MainActivity mainActivity, MethodChannel.Result result, int i) {
        this.f5842a = i;
        this.f5844c = str;
        this.f5843b = mainActivity;
        this.f5845d = result;
    }
}
