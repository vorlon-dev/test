package p000;

import android.content.Context;
import androidx.media3.common.Format;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewStartUpConfig;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pr4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13597a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13598b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f13599c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f13600d;

    public /* synthetic */ pr4(Object obj, Object obj2, Object obj3, int i) {
        this.f13597a = i;
        this.f13598b = obj;
        this.f13599c = obj2;
        this.f13600d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f13597a;
        Object obj = this.f13600d;
        Object obj2 = this.f13599c;
        Object obj3 = this.f13598b;
        switch (i) {
            case 0:
                ((VideoRendererEventListener.EventDispatcher) obj3).lambda$inputFormatChanged$2((Format) obj2, (DecoderReuseEvaluation) obj);
                break;
            default:
                WebViewCompat.lambda$startUpWebView$3((WebViewStartUpConfig) obj3, (WebViewCompat.WebViewStartUpCallback) obj2, (Context) obj);
                break;
        }
    }
}
