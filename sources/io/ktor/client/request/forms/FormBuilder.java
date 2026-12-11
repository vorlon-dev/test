package io.ktor.client.request.forms;

import io.ktor.http.Headers;
import io.ktor.utils.p007io.InternalAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.C0522cg;
import p000.C2518me;
import p000.i44;
import p000.l91;
import p000.mr0;
import p000.n32;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FormBuilder {
    private final List<FormPart<?>> parts = new ArrayList();

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, Object obj, Headers headers, int i, Object obj2) {
        if ((i & 4) != 0) {
            headers = Headers.Companion.getEmpty();
        }
        formBuilder.append(str, obj, headers);
    }

    public static /* synthetic */ void appendInput$default(FormBuilder formBuilder, String str, Headers headers, Long l, l91 l91Var, int i, Object obj) {
        if ((i & 2) != 0) {
            headers = Headers.Companion.getEmpty();
        }
        if ((i & 4) != 0) {
            l = null;
        }
        formBuilder.appendInput(str, headers, l, l91Var);
    }

    public final void append(String str, Iterable<String> iterable, Headers headers) {
        str.getClass();
        iterable.getClass();
        headers.getClass();
        if (!v74.m10598L0(str, "[]", false)) {
            C0522cg.m1951k(n32.m7633i("Array parameter must be suffixed with square brackets ie `", str, "[]`"));
            return;
        }
        Iterator<String> it = iterable.iterator();
        while (it.hasNext()) {
            this.parts.add(new FormPart<>(str, it.next(), headers));
        }
    }

    public final void appendInput(String str, Headers headers, Long l, l91 l91Var) {
        str.getClass();
        headers.getClass();
        l91Var.getClass();
        this.parts.add(new FormPart<>(str, new InputProvider(l, l91Var), headers));
    }

    public final List<FormPart<?>> build$ktor_client_core() {
        return this.parts;
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, String str2, Headers headers, int i, Object obj) {
        if ((i & 4) != 0) {
            headers = Headers.Companion.getEmpty();
        }
        formBuilder.append(str, str2, headers);
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, Number number, Headers headers, int i, Object obj) {
        if ((i & 4) != 0) {
            headers = Headers.Companion.getEmpty();
        }
        formBuilder.append(str, number, headers);
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, boolean z, Headers headers, int i, Object obj) {
        if ((i & 4) != 0) {
            headers = Headers.Companion.getEmpty();
        }
        formBuilder.append(str, z, headers);
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, byte[] bArr, Headers headers, int i, Object obj) {
        if ((i & 4) != 0) {
            headers = Headers.Companion.getEmpty();
        }
        formBuilder.append(str, bArr, headers);
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, InputProvider inputProvider, Headers headers, int i, Object obj) {
        if ((i & 4) != 0) {
            headers = Headers.Companion.getEmpty();
        }
        formBuilder.append(str, inputProvider, headers);
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, i44 i44Var, Headers headers, int i, Object obj) {
        if ((i & 4) != 0) {
            headers = Headers.Companion.getEmpty();
        }
        formBuilder.append(str, i44Var, headers);
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, Iterable iterable, Headers headers, int i, Object obj) {
        if ((i & 4) != 0) {
            headers = Headers.Companion.getEmpty();
        }
        formBuilder.append(str, (Iterable<String>) iterable, headers);
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, String[] strArr, Headers headers, int i, Object obj) {
        if ((i & 4) != 0) {
            headers = Headers.Companion.getEmpty();
        }
        formBuilder.append(str, strArr, headers);
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, ChannelProvider channelProvider, Headers headers, int i, Object obj) {
        if ((i & 4) != 0) {
            headers = Headers.Companion.getEmpty();
        }
        formBuilder.append(str, channelProvider, headers);
    }

    public final void append(String str, String str2, Headers headers) {
        str.getClass();
        str2.getClass();
        headers.getClass();
        this.parts.add(new FormPart<>(str, str2, headers));
    }

    public final void append(String str, Number number, Headers headers) {
        str.getClass();
        number.getClass();
        headers.getClass();
        this.parts.add(new FormPart<>(str, number, headers));
    }

    public final void append(String str, boolean z, Headers headers) {
        str.getClass();
        headers.getClass();
        this.parts.add(new FormPart<>(str, Boolean.valueOf(z), headers));
    }

    public final void append(String str, byte[] bArr, Headers headers) {
        str.getClass();
        bArr.getClass();
        headers.getClass();
        this.parts.add(new FormPart<>(str, bArr, headers));
    }

    public final void append(String str, InputProvider inputProvider, Headers headers) {
        str.getClass();
        inputProvider.getClass();
        headers.getClass();
        this.parts.add(new FormPart<>(str, inputProvider, headers));
    }

    public final void append(String str, i44 i44Var, Headers headers) {
        str.getClass();
        i44Var.getClass();
        headers.getClass();
        this.parts.add(new FormPart<>(str, i44Var, headers));
    }

    @InternalAPI
    public final <T> void append(String str, T t, Headers headers) {
        str.getClass();
        t.getClass();
        headers.getClass();
        this.parts.add(new FormPart<>(str, t, headers));
    }

    public final void append(String str, ChannelProvider channelProvider, Headers headers) {
        str.getClass();
        channelProvider.getClass();
        headers.getClass();
        this.parts.add(new FormPart<>(str, channelProvider, headers));
    }

    public final <T> void append(FormPart<T> formPart) {
        formPart.getClass();
        this.parts.add(formPart);
    }

    public final void append(String str, String[] strArr, Headers headers) {
        str.getClass();
        strArr.getClass();
        headers.getClass();
        append(str, strArr.length == 0 ? mr0.f10746a : new C2518me(strArr, 0), headers);
    }
}
