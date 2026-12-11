package io.ktor.client.plugins;

import androidx.media3.container.NalUnitUtil;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedCallKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.utils.p007io.charsets.MalformedInputException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.kh0;
import p000.pa4;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.DefaultResponseValidationKt$addDefaultResponseValidation$1$1", m6770f = "DefaultResponseValidation.kt", m6771l = {42, NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED}, m6772m = "invokeSuspend")
public final class DefaultResponseValidationKt$addDefaultResponseValidation$1$1 extends pa4 implements ba1 {
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    public DefaultResponseValidationKt$addDefaultResponseValidation$1$1(Continuation<? super DefaultResponseValidationKt$addDefaultResponseValidation$1$1> continuation) {
        super(2, continuation);
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DefaultResponseValidationKt$addDefaultResponseValidation$1$1 defaultResponseValidationKt$addDefaultResponseValidation$1$1 = new DefaultResponseValidationKt$addDefaultResponseValidation$1$1(continuation);
        defaultResponseValidationKt$addDefaultResponseValidation$1$1.L$0 = obj;
        return defaultResponseValidationKt$addDefaultResponseValidation$1$1;
    }

    @Override // p000.ba1
    public final Object invoke(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        return ((DefaultResponseValidationKt$addDefaultResponseValidation$1$1) create(httpResponse, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f6  */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        HttpResponse httpResponse;
        int value;
        Object objSave;
        HttpResponse response;
        HttpResponse httpResponse2;
        int i;
        HttpResponse httpResponse3;
        String str;
        Throwable responseException;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                httpResponse = (HttpResponse) this.L$0;
                if (!((Boolean) httpResponse.getCall().getAttributes().get(HttpCallValidatorKt.getExpectSuccessAttributeKey())).booleanValue()) {
                    DefaultResponseValidationKt.LOGGER.mo4279h("Skipping default response validation for " + httpResponse.getCall().getRequest().getUrl());
                    return Unit.INSTANCE;
                }
                value = httpResponse.getStatus().getValue();
                HttpClientCall call = httpResponse.getCall();
                if (value < 300 || call.getAttributes().contains(DefaultResponseValidationKt.ValidateMark)) {
                    return Unit.INSTANCE;
                }
                this.L$0 = httpResponse;
                this.I$0 = value;
                this.label = 1;
                objSave = SavedCallKt.save(call, this);
                if (objSave != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.I$0;
                httpResponse3 = (HttpResponse) this.L$1;
                httpResponse2 = (HttpResponse) this.L$0;
                try {
                    AbstractC2425a.m6890b(obj);
                    str = (String) obj;
                } catch (MalformedInputException unused) {
                    str = "<body failed decoding>";
                }
                if (300 > i && i < 400) {
                    responseException = new RedirectResponseException(httpResponse3, str);
                } else if (400 > i && i < 500) {
                    responseException = new ClientRequestException(httpResponse3, str);
                } else if (500 <= i || i >= 600) {
                    responseException = new ResponseException(httpResponse3, str);
                } else {
                    responseException = new ServerResponseException(httpResponse3, str);
                }
                DefaultResponseValidationKt.LOGGER.mo4279h("Default response validation for " + httpResponse2.getCall().getRequest().getUrl() + " failed with " + responseException);
                throw responseException;
            }
            value = this.I$0;
            HttpResponse httpResponse4 = (HttpResponse) this.L$0;
            AbstractC2425a.m6890b(obj);
            objSave = obj;
            httpResponse = httpResponse4;
            this.L$0 = httpResponse;
            this.L$1 = response;
            this.I$0 = value;
            this.label = 2;
            Object objBodyAsText$default = HttpResponseKt.bodyAsText$default(response, null, this, 1, null);
            if (objBodyAsText$default != coroutine_suspended) {
                HttpResponse httpResponse5 = httpResponse;
                obj = objBodyAsText$default;
                httpResponse2 = httpResponse5;
                i = value;
                httpResponse3 = response;
                str = (String) obj;
                if (300 > i) {
                    if (400 > i) {
                        if (500 <= i) {
                            responseException = new ResponseException(httpResponse3, str);
                        } else {
                            responseException = new ResponseException(httpResponse3, str);
                        }
                    } else if (500 <= i) {
                        responseException = new ResponseException(httpResponse3, str);
                    } else {
                        responseException = new ResponseException(httpResponse3, str);
                    }
                } else if (400 > i) {
                    if (500 <= i) {
                        responseException = new ResponseException(httpResponse3, str);
                    } else {
                        responseException = new ResponseException(httpResponse3, str);
                    }
                } else if (500 <= i) {
                    responseException = new ResponseException(httpResponse3, str);
                } else {
                    responseException = new ResponseException(httpResponse3, str);
                }
                DefaultResponseValidationKt.LOGGER.mo4279h("Default response validation for " + httpResponse2.getCall().getRequest().getUrl() + " failed with " + responseException);
                throw responseException;
            }
            return coroutine_suspended;
        } catch (MalformedInputException unused2) {
            httpResponse2 = httpResponse;
            i = value;
            httpResponse3 = response;
            str = "<body failed decoding>";
        }
        HttpClientCall httpClientCall = (HttpClientCall) objSave;
        httpClientCall.getAttributes().put(DefaultResponseValidationKt.ValidateMark, Unit.INSTANCE);
        response = httpClientCall.getResponse();
    }
}
