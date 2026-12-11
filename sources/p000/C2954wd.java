package p000;

import com.google.firebase.firestore.pipeline.evaluation.ArrayKt;
import io.ktor.client.plugins.BodyProgressKt;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.request.BuildersJvmKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.cio.internals.AsciiCharTree;
import java.util.List;

/* JADX INFO: renamed from: wd */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2954wd implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18235a;

    public /* synthetic */ C2954wd(int i) {
        this.f18235a = i;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        switch (this.f18235a) {
            case 0:
                return ArrayKt.evaluateArrayFirst$lambda$8((List) obj);
            case 1:
                return ArrayKt.evaluateArrayConcat$lambda$34((List) obj);
            case 2:
                return ArrayKt.evaluateArrayIndexOf$lambda$36((List) obj);
            case 3:
                return ArrayKt.evaluateArrayIndexOfAll$lambda$38((List) obj);
            case 4:
                return ArrayKt.evaluateArrayLast$lambda$10((List) obj);
            case 5:
                return ArrayKt.evaluateArrayFirstN$lambda$12((List) obj);
            case 6:
                return ArrayKt.evaluateArrayLastN$lambda$14((List) obj);
            case 7:
                return ArrayKt.evaluateArrayMinimum$lambda$16((List) obj);
            case 8:
                return ArrayKt.evaluateArrayMaximum$lambda$18((List) obj);
            case 9:
                return ArrayKt.evaluateArrayMinimumN$lambda$22((List) obj);
            case 10:
                return ArrayKt.evaluateArrayMaximumN$lambda$26((List) obj);
            case 11:
                return ArrayKt.evaluateJoin$lambda$28((List) obj);
            case 12:
                return ArrayKt.evaluateArrayGet$lambda$32((List) obj);
            case 13:
                return Integer.valueOf(AsciiCharTree.Companion.build$lambda$0((CharSequence) obj));
            case 14:
                return BodyProgressKt.BodyProgress$lambda$0((ClientPluginBuilder) obj);
            case 15:
                return BuildersJvmKt.prepareOptions$lambda$26((HttpRequestBuilder) obj);
            case 16:
                return BuildersJvmKt.delete$lambda$14((HttpRequestBuilder) obj);
            case 17:
                return BuildersJvmKt.preparePost$lambda$20((HttpRequestBuilder) obj);
            case 18:
                return BuildersJvmKt.preparePut$lambda$22((HttpRequestBuilder) obj);
            case 19:
                return BuildersJvmKt.prepareDelete$lambda$30((HttpRequestBuilder) obj);
            case 20:
                return BuildersJvmKt.put$lambda$6((HttpRequestBuilder) obj);
            case 21:
                return BuildersJvmKt.prepareGet$lambda$18((HttpRequestBuilder) obj);
            case 22:
                return BuildersJvmKt.preparePatch$lambda$24((HttpRequestBuilder) obj);
            case 23:
                return BuildersJvmKt.request$lambda$0((HttpRequestBuilder) obj);
            case 24:
                return BuildersJvmKt.options$lambda$10((HttpRequestBuilder) obj);
            case 25:
                return BuildersJvmKt.patch$lambda$8((HttpRequestBuilder) obj);
            case 26:
                return BuildersJvmKt.head$lambda$12((HttpRequestBuilder) obj);
            case 27:
                return BuildersJvmKt.prepareRequest$lambda$16((HttpRequestBuilder) obj);
            case 28:
                return BuildersJvmKt.post$lambda$4((HttpRequestBuilder) obj);
            default:
                return BuildersJvmKt.prepareHead$lambda$28((HttpRequestBuilder) obj);
        }
    }
}
