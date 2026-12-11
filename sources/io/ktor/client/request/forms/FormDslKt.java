package io.ktor.client.request.forms;

import io.ktor.client.request.forms.FormDslKt;
import io.ktor.http.ContentType;
import io.ktor.http.HeaderValueWithParametersKt;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.PartData;
import io.ktor.utils.p007io.core.ByteReadPacketKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import p000.C2757rs;
import p000.ff0;
import p000.i44;
import p000.l91;
import p000.n91;
import p000.t51;
import p000.v90;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FormDslKt {

    /* JADX INFO: renamed from: io.ktor.client.request.forms.FormDslKt$append$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C19281 implements l91 {
        final /* synthetic */ n91 $bodyBuilder;

        public C19281(n91 n91Var) {
            this.$bodyBuilder = n91Var;
        }

        @Override // p000.l91
        public final i44 invoke() {
            n91 n91Var = this.$bodyBuilder;
            C2757rs c2757rs = new C2757rs();
            n91Var.invoke(c2757rs);
            return c2757rs;
        }
    }

    public static final void append(FormBuilder formBuilder, String str, String str2, ContentType contentType, Long l, n91 n91Var) {
        formBuilder.getClass();
        str.getClass();
        str2.getClass();
        n91Var.getClass();
        HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        headersBuilder.set(httpHeaders.getContentDisposition(), "filename=" + HeaderValueWithParametersKt.escapeIfNeeded(str2));
        if (contentType != null) {
            headersBuilder.set(httpHeaders.getContentType(), contentType.toString());
        }
        formBuilder.append(new FormPart(str, new InputProvider(l, new C19281(n91Var)), headersBuilder.build()));
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, Headers headers, Long l, n91 n91Var, int i, Object obj) {
        if ((i & 2) != 0) {
            headers = Headers.Companion.getEmpty();
        }
        if ((i & 4) != 0) {
            l = null;
        }
        formBuilder.getClass();
        str.getClass();
        headers.getClass();
        n91Var.getClass();
        formBuilder.append(new FormPart(str, new InputProvider(l, new C19281(n91Var)), headers));
    }

    public static final List<PartData> formData(FormPart<?>... formPartArr) {
        PartData binaryChannelItem;
        formPartArr.getClass();
        ArrayList arrayList = new ArrayList();
        final int i = 0;
        for (FormPart<?> formPart : formPartArr) {
            String strComponent1 = formPart.component1();
            Object objComponent2 = formPart.component2();
            Headers headersComponent3 = formPart.component3();
            final int i2 = 1;
            HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
            HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
            headersBuilder.append(httpHeaders.getContentDisposition(), "form-data; name=" + HeaderValueWithParametersKt.escapeIfNeeded(strComponent1));
            headersBuilder.appendAll(headersComponent3);
            if (objComponent2 instanceof String) {
                binaryChannelItem = new PartData.FormItem((String) objComponent2, new v90(23), headersBuilder.build());
            } else if (objComponent2 instanceof Number) {
                binaryChannelItem = new PartData.FormItem(objComponent2.toString(), new v90(24), headersBuilder.build());
            } else if (objComponent2 instanceof Boolean) {
                binaryChannelItem = new PartData.FormItem(String.valueOf(((Boolean) objComponent2).booleanValue()), new v90(25), headersBuilder.build());
            } else if (objComponent2 instanceof byte[]) {
                headersBuilder.append(httpHeaders.getContentLength(), String.valueOf(((byte[]) objComponent2).length));
                binaryChannelItem = new PartData.BinaryItem(new t51(objComponent2), new v90(26), headersBuilder.build());
            } else if (objComponent2 instanceof i44) {
                if (objComponent2 instanceof C2757rs) {
                    headersBuilder.append(httpHeaders.getContentLength(), String.valueOf(ByteReadPacketKt.getRemaining((i44) objComponent2)));
                }
                final i44 i44Var = (i44) objComponent2;
                binaryChannelItem = new PartData.BinaryItem(new l91() { // from class: u51
                    @Override // p000.l91
                    public final Object invoke() {
                        int i3 = i;
                        i44 i44Var2 = i44Var;
                        switch (i3) {
                            case 0:
                                return FormDslKt.formData$lambda$9$lambda$6(i44Var2);
                            default:
                                return FormDslKt.formData$lambda$9$lambda$7(i44Var2);
                        }
                    }
                }, new l91() { // from class: u51
                    @Override // p000.l91
                    public final Object invoke() {
                        int i3 = i2;
                        i44 i44Var2 = i44Var;
                        switch (i3) {
                            case 0:
                                return FormDslKt.formData$lambda$9$lambda$6(i44Var2);
                            default:
                                return FormDslKt.formData$lambda$9$lambda$7(i44Var2);
                        }
                    }
                }, headersBuilder.build());
            } else if (objComponent2 instanceof InputProvider) {
                InputProvider inputProvider = (InputProvider) objComponent2;
                Long size = inputProvider.getSize();
                if (size != null) {
                    headersBuilder.append(httpHeaders.getContentLength(), size.toString());
                }
                binaryChannelItem = new PartData.BinaryItem(inputProvider.getBlock(), new v90(27), headersBuilder.build());
            } else {
                if (!(objComponent2 instanceof ChannelProvider)) {
                    ff0.m3611f(objComponent2, "Unknown form content type: ");
                    return null;
                }
                ChannelProvider channelProvider = (ChannelProvider) objComponent2;
                Long size2 = channelProvider.getSize();
                if (size2 != null) {
                    headersBuilder.append(httpHeaders.getContentLength(), size2.toString());
                }
                binaryChannelItem = new PartData.BinaryChannelItem(channelProvider.getBlock(), headersBuilder.build());
            }
            arrayList.add(binaryChannelItem);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i44 formData$lambda$9$lambda$4(Object obj) {
        return ByteReadPacketKt.ByteReadPacket$default((byte[]) obj, 0, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i44 formData$lambda$9$lambda$6(Object obj) {
        return ((i44) obj).peek();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit formData$lambda$9$lambda$7(Object obj) throws Exception {
        ((i44) obj).close();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, String str2, ContentType contentType, Long l, n91 n91Var, int i, Object obj) {
        if ((i & 4) != 0) {
            contentType = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        append(formBuilder, str, str2, contentType, l, n91Var);
    }

    public static final void append(FormBuilder formBuilder, String str, Headers headers, Long l, n91 n91Var) {
        formBuilder.getClass();
        str.getClass();
        headers.getClass();
        n91Var.getClass();
        formBuilder.append(new FormPart(str, new InputProvider(l, new C19281(n91Var)), headers));
    }

    public static final List<PartData> formData(n91 n91Var) {
        n91Var.getClass();
        FormBuilder formBuilder = new FormBuilder();
        n91Var.invoke(formBuilder);
        FormPart[] formPartArr = (FormPart[]) formBuilder.build$ktor_client_core().toArray(new FormPart[0]);
        return formData((FormPart<?>[]) Arrays.copyOf(formPartArr, formPartArr.length));
    }
}
