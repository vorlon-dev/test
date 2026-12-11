package p000;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.autofill.AutofillManager;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.mediacodec.LoudnessCodecController;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity;
import com.zen.music.zenmusic.MainActivity;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qg1 implements Id3Decoder.FramePredicate, t23, Consumer, LoudnessCodecController.LoudnessParameterUpdateListener, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14139a;

    public /* synthetic */ qg1(int i) {
        this.f14139a = i;
    }

    /* JADX INFO: renamed from: c */
    public static /* bridge */ /* synthetic */ Class m9195c() {
        return AutofillManager.class;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m9196d() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m9197e(int i, String str) throws IOException {
        throw new IOException(str + i);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m9198f(Intent intent) throws f24 {
        throw new f24("unable to resolve intent: " + ((Object) intent.toString()));
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m9199g(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m9200h(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m9201i(String str, long j, Object obj, int i, Object obj2) {
        throw new IllegalArgumentException(str + j + obj + i + obj2);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m9202j(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m9203k(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m9204l(String str, Object[] objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m9205m(Throwable th) {
        throw new RuntimeException(th);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m9207o() {
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m9208p(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m9209q(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m9211t(Object obj, String str) {
        throw new IllegalArgumentException(str + obj + '\'');
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m9213v(Object obj, String str) throws Exception {
        throw new Exception(str + obj);
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Decoder.FramePredicate
    public boolean evaluate(int i, int i2, int i3, int i4, int i5) {
        return Id3Decoder.lambda$static$0(i, i2, i3, i4, i5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.LoudnessCodecController.LoudnessParameterUpdateListener
    public Bundle onLoudnessParameterUpdate(Bundle bundle) {
        return LoudnessCodecController.LoudnessParameterUpdateListener.lambda$static$0(bundle);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        switch (this.f14139a) {
            case 27:
                MainActivity.registerLosslessChannel$lambda$0(methodCall, result);
                break;
            default:
                MainActivity.registerAppConfigChannel$lambda$0(methodCall, result);
                break;
        }
    }

    @Override // p000.t23
    /* JADX INFO: renamed from: r */
    public fw4 mo6874r(View view, fw4 fw4Var) {
        return InAppBrowserActivity.lambda$onCreate$0(view, fw4Var);
    }
}
