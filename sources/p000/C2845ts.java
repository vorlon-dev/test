package p000;

import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.pipeline.Field;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.client.engine.UtilsKt;
import io.ktor.client.plugins.compression.ContentEncodingConfig;
import io.ktor.client.plugins.compression.ContentEncodingKt;
import io.ktor.client.plugins.websocket.BuildersKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HeaderValueParam;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.auth.HeaderValueEncoding;
import io.ktor.http.auth.HttpAuthHeader;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.BufferViewJvmKt;
import io.ktor.util.ByteChannelsKt;
import io.ktor.utils.p007io.ByteChannel;
import io.ktor.utils.p007io.ByteWriteChannel;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import okhttp3.internal.cache.DiskLruCache;

/* JADX INFO: renamed from: ts */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2845ts implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16469a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16470b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f16471c;

    public /* synthetic */ C2845ts(vy4 vy4Var, cx1 cx1Var, boolean z) {
        this.f16469a = 10;
        this.f16470b = vy4Var;
        this.f16471c = cx1Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        switch (this.f16469a) {
            case 0:
                return BufferViewJvmKt.write$lambda$1((zl3) this.f16470b, (WritableByteChannel) this.f16471c, (ByteBuffer) obj);
            case 1:
                return BuildersKt.wss$lambda$20((Integer) this.f16470b, (n91) this.f16471c, (HttpRequestBuilder) obj);
            case 2:
                return ByteChannelsKt.copyToBoth$lambda$1((ByteWriteChannel) this.f16470b, (ByteWriteChannel) this.f16471c, (Throwable) obj);
            case 3:
                return ByteChannelsKt.split$lambda$0((ByteChannel) this.f16470b, (ByteChannel) this.f16471c, (Throwable) obj);
            case 4:
                return ContentEncodingKt.ContentEncoding$lambda$10((ContentEncodingConfig.Mode) this.f16470b, (n91) this.f16471c, (ContentEncodingConfig) obj);
            case 5:
                return ContentEncodingKt.ContentEncoding$lambda$8$decode$lambda$7((HttpResponse) this.f16470b, (ArrayList) this.f16471c, (HeadersBuilder) obj);
            case 6:
                DiskLruCache diskLruCache = (DiskLruCache) this.f16470b;
                DiskLruCache.Editor editor = (DiskLruCache.Editor) this.f16471c;
                ((IOException) obj).getClass();
                synchronized (diskLruCache) {
                    editor.m8303c();
                }
                return Unit.INSTANCE;
            case 7:
                return Field.evaluateFunction$lambda$1((Field) this.f16470b, (EvaluationContext) this.f16471c, (MutableDocument) obj);
            case 8:
                pf1 pf1Var = (pf1) this.f16470b;
                pf1Var.f13404b.removeCallbacks((tu0) this.f16471c);
                return Unit.INSTANCE;
            case 9:
                return HttpAuthHeader.Parameterized.render$lambda$4((HttpAuthHeader.Parameterized) this.f16470b, (HeaderValueEncoding) this.f16471c, (HeaderValueParam) obj);
            case 10:
                vy4 vy4Var = (vy4) this.f16470b;
                cx1 cx1Var = (cx1) this.f16471c;
                HeadersBuilder headersBuilder = (HeadersBuilder) obj;
                headersBuilder.getClass();
                headersBuilder.append("X-Goog-Api-Format-Version", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                headersBuilder.append("X-YouTube-Client-Name", vy4Var.f17971c);
                headersBuilder.append("X-YouTube-Client-Version", vy4Var.f17970b);
                headersBuilder.append("X-Origin", "https://music.youtube.com");
                headersBuilder.append("Referer", "https://music.youtube.com/");
                String str = cx1Var.f3307c;
                if (str != null) {
                    headersBuilder.append("X-Goog-Visitor-Id", str);
                }
                return Unit.INSTANCE;
            case 11:
                r42 r42Var = (r42) this.f16470b;
                r42 r42Var2 = (r42) this.f16471c;
                C1408ez c1408ez = (C1408ez) obj;
                c1408ez.getClass();
                C1408ez.m3484a(c1408ez, Constants.KEY, r42Var.getDescriptor());
                C1408ez.m3484a(c1408ez, "value", r42Var2.getDescriptor());
                return Unit.INSTANCE;
            case 12:
                ml2 ml2Var = (ml2) this.f16470b;
                MethodChannel.Result result = (MethodChannel.Result) this.f16471c;
                Object objM12282unboximpl = ((Result) obj).m12282unboximpl();
                Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(objM12282unboximpl);
                if (thM12276exceptionOrNullimpl == null) {
                } else {
                    e14 e14Var = ml2Var.f10687b;
                    e14Var.f4023b.set(true);
                    e14Var.f4022a = null;
                    result.error("Share failed", thM12276exceptionOrNullimpl.getMessage(), thM12276exceptionOrNullimpl);
                }
                return Unit.INSTANCE;
            case 13:
                File file = (File) this.f16470b;
                pg3 pg3Var = (pg3) this.f16471c;
                if (nz1.m7903b((String) obj, file.getName())) {
                    u30.m10261V(pg3Var, Unit.INSTANCE);
                }
                return Unit.INSTANCE;
            default:
                return UtilsKt.mergeHeaders$lambda$0((Headers) this.f16470b, (OutgoingContent) this.f16471c, (HeadersBuilder) obj);
        }
    }

    public /* synthetic */ C2845ts(int i, Object obj, Object obj2) {
        this.f16469a = i;
        this.f16470b = obj;
        this.f16471c = obj2;
    }
}
