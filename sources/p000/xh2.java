package p000;

import ai.onnxruntime.OrtProviderOptions;
import ai.onnxruntime.providers.OrtCUDAProviderOptions;
import android.media.MediaParser;
import android.view.autofill.AutofillManager;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.source.MediaParserExtractorAdapter;
import androidx.media3.exoplayer.source.ProgressiveMediaExtractor;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import androidx.media3.extractor.mp3.Mp3Extractor;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import okhttp3.Authenticator;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xh2 implements MediaCodecSelector, ProgressiveMediaExtractor.Factory, hk4, Id3Decoder.FramePredicate, Authenticator, kk0, OrtProviderOptions.OrtProviderSupplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18979a;

    public /* synthetic */ xh2(int i) {
        this.f18979a = i;
    }

    /* JADX INFO: renamed from: f */
    public static /* bridge */ /* synthetic */ MediaParser.SeekPoint m11300f(Object obj) {
        return (MediaParser.SeekPoint) obj;
    }

    /* JADX INFO: renamed from: h */
    public static /* bridge */ /* synthetic */ AutofillManager m11302h(Object obj) {
        return (AutofillManager) obj;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m11303i() {
        throw new ClassCastException();
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m11304j(int i, long j, Object obj, String str) {
        throw new IllegalArgumentException(str + i + obj + j);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m11305k(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m11306l(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m11307m(String str, int i, Object obj, int i2, Object obj2) {
        throw new IndexOutOfBoundsException(str + i + obj + i2 + obj2);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m11308n(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m11309o(Object obj, String str) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    @Override // p000.hk4
    public Object apply(Object obj) {
        xk2 xk2Var = (xk2) obj;
        lx4 lx4Var = eh3.f4409a;
        lx4Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            lx4Var.m7346x(byteArrayOutputStream, xk2Var);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // okhttp3.Authenticator
    /* JADX INFO: renamed from: c */
    public Request mo8163c(Route route, Response response) {
        ty4 ty4Var = ty4.f16606a;
        ty4.f16607b.getClass();
        return response.f12149a;
    }

    @Override // ai.onnxruntime.OrtProviderOptions.OrtProviderSupplier
    public long create() {
        return OrtCUDAProviderOptions.lambda$new$0();
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor.Factory
    public ProgressiveMediaExtractor createProgressiveMediaExtractor(PlayerId playerId) {
        return MediaParserExtractorAdapter.lambda$static$0(playerId);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Decoder.FramePredicate
    public boolean evaluate(int i, int i2, int i3, int i4, int i5) {
        return Mp3Extractor.lambda$static$1(i, i2, i3, i4, i5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecSelector
    public List getDecoderInfos(String str, boolean z, boolean z2) {
        switch (this.f18979a) {
            case 6:
                return MediaCodecUtil.getDecoderInfos(str, z, z2);
            default:
                return MediaCodecSelector.lambda$static$0(str, z, z2);
        }
    }

    @Override // p000.kk0
    /* JADX INFO: renamed from: b */
    public void mo209b(uh3 uh3Var) {
    }
}
