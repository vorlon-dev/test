package io.ktor.client.plugins;

import androidx.media3.container.MdtaMetadataEntry;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.internal.ByteChannelReplay;
import io.ktor.client.plugins.observer.DelegatedCallKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.da1;
import p000.kh0;
import p000.pa4;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.DoubleReceivePluginKt$SaveBodyPlugin$2$1", m6770f = "DoubleReceivePlugin.kt", m6771l = {MdtaMetadataEntry.TYPE_INDICATOR_UNSIGNED_INT64}, m6772m = "invokeSuspend")
public final class DoubleReceivePluginKt$SaveBodyPlugin$2$1 extends pa4 implements da1 {
    final /* synthetic */ boolean $disabled;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleReceivePluginKt$SaveBodyPlugin$2$1(boolean z, Continuation<? super DoubleReceivePluginKt$SaveBodyPlugin$2$1> continuation) {
        super(3, continuation);
        this.$disabled = z;
    }

    @Override // p000.da1
    public final Object invoke(PipelineContext<HttpResponse, Unit> pipelineContext, HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        DoubleReceivePluginKt$SaveBodyPlugin$2$1 doubleReceivePluginKt$SaveBodyPlugin$2$1 = new DoubleReceivePluginKt$SaveBodyPlugin$2$1(this.$disabled, continuation);
        doubleReceivePluginKt$SaveBodyPlugin$2$1.L$0 = pipelineContext;
        doubleReceivePluginKt$SaveBodyPlugin$2$1.L$1 = httpResponse;
        return doubleReceivePluginKt$SaveBodyPlugin$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            PipelineContext pipelineContext = (PipelineContext) this.L$0;
            HttpResponse httpResponse = (HttpResponse) this.L$1;
            if (this.$disabled) {
                return Unit.INSTANCE;
            }
            if (httpResponse.getCall().getAttributes().contains(DoubleReceivePluginKt.SKIP_SAVE_BODY)) {
                return Unit.INSTANCE;
            }
            HttpClientCall httpClientCallWrapWithContent = DelegatedCallKt.wrapWithContent(httpResponse.getCall(), new C1836a(new ByteChannelReplay(httpResponse.getRawContent()), i2));
            httpClientCallWrapWithContent.getAttributes().put(DoubleReceivePluginKt.RESPONSE_BODY_SAVED, Unit.INSTANCE);
            HttpResponse response = httpClientCallWrapWithContent.getResponse();
            this.L$0 = null;
            this.label = 1;
            if (pipelineContext.proceedWith(response, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Unit.INSTANCE;
    }
}
