package io.ktor.http;

import io.ktor.utils.p007io.charsets.CharsetJVMKt;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000.C2542my;
import p000.c93;
import p000.h10;
import p000.j10;
import p000.jd1;
import p000.nz1;
import p000.o74;
import p000.ui1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpUrlEncodedKt {
    public static final String formUrlEncode(Parameters parameters) {
        parameters.getClass();
        Set<Map.Entry<String, List<String>>> setEntries = parameters.entries();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntries.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList2 = new ArrayList(j10.m6215t0(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new c93(entry.getKey(), (String) it2.next()));
            }
            h10.m4392v0(arrayList2, arrayList);
        }
        return formUrlEncode(arrayList);
    }

    public static final void formUrlEncodeTo(Set<? extends Map.Entry<String, ? extends List<String>>> set, Appendable appendable) throws IOException {
        List listM6413S;
        set.getClass();
        appendable.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                listM6413S = jd1.m6413S(new c93(str, null));
            } else {
                ArrayList arrayList2 = new ArrayList(j10.m6215t0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new c93(str, (String) it2.next()));
                }
                listM6413S = arrayList2;
            }
            h10.m4392v0(listM6413S, arrayList);
        }
        formUrlEncodeTo(arrayList, appendable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence formUrlEncodeTo$lambda$5(c93 c93Var) {
        c93Var.getClass();
        String strEncodeURLParameter = CodecsKt.encodeURLParameter((String) c93Var.f2126a, true);
        Object obj = c93Var.f2127b;
        if (obj == null) {
            return strEncodeURLParameter;
        }
        return strEncodeURLParameter + '=' + CodecsKt.encodeURLParameterValue(String.valueOf(obj));
    }

    public static final Parameters parseUrlEncodedParameters(String str, Charset charset, int i) {
        Object next;
        String name;
        str.getClass();
        charset.getClass();
        List<String> listM8001v1 = o74.m8001v1(str, new String[]{"&"}, i, 2);
        ArrayList<c93> arrayList = new ArrayList(j10.m6215t0(listM8001v1, 10));
        for (String str2 : listM8001v1) {
            arrayList.add(new c93(o74.m7971D1(str2, "="), o74.m7968A1(str2, "=", "")));
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!nz1.m7903b(((c93) next).f2126a, "_charset_"));
        c93 c93Var = (c93) next;
        if (c93Var == null || (name = (String) c93Var.f2127b) == null) {
            name = CharsetJVMKt.getName(charset);
        }
        Charset charsetForName = CharsetJVMKt.forName(C2542my.f10864a, name);
        Parameters.Companion companion = Parameters.Companion;
        ParametersBuilder parametersBuilderParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        for (c93 c93Var2 : arrayList) {
            parametersBuilderParametersBuilder$default.append(CodecsKt.decodeURLQueryComponent$default((String) c93Var2.f2126a, 0, 0, false, charsetForName, 7, null), CodecsKt.decodeURLQueryComponent$default((String) c93Var2.f2127b, 0, 0, false, charsetForName, 7, null));
        }
        return parametersBuilderParametersBuilder$default.build();
    }

    public static /* synthetic */ Parameters parseUrlEncodedParameters$default(String str, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = C2542my.f10865b;
        }
        if ((i2 & 2) != 0) {
            i = 1000;
        }
        return parseUrlEncodedParameters(str, charset, i);
    }

    public static final String formUrlEncode(List<c93> list) throws IOException {
        list.getClass();
        StringBuilder sb = new StringBuilder();
        formUrlEncodeTo(list, sb);
        return sb.toString();
    }

    public static final void formUrlEncodeTo(Parameters parameters, Appendable appendable) throws IOException {
        parameters.getClass();
        appendable.getClass();
        formUrlEncodeTo(parameters.entries(), appendable);
    }

    public static final void formUrlEncodeTo(ParametersBuilder parametersBuilder, Appendable appendable) throws IOException {
        parametersBuilder.getClass();
        appendable.getClass();
        formUrlEncodeTo(parametersBuilder.entries(), appendable);
    }

    public static final void formUrlEncodeTo(List<c93> list, Appendable appendable) throws IOException {
        list.getClass();
        appendable.getClass();
        h10.m4366H0(list, appendable, "&", new ui1(15), 60);
    }
}
