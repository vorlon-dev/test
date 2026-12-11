package io.ktor.http;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p000.C0522cg;
import p000.c93;
import p000.jd1;
import p000.jh2;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ParametersKt {
    public static final ParametersBuilder ParametersBuilder(int i) {
        return new ParametersBuilderImpl(i);
    }

    public static /* synthetic */ ParametersBuilder ParametersBuilder$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8;
        }
        return ParametersBuilder(i);
    }

    public static final Parameters parameters(n91 n91Var) {
        n91Var.getClass();
        Parameters.Companion companion = Parameters.Companion;
        ParametersBuilder parametersBuilderParametersBuilder$default = ParametersBuilder$default(0, 1, null);
        n91Var.invoke(parametersBuilderParametersBuilder$default);
        return parametersBuilderParametersBuilder$default.build();
    }

    public static final Parameters parametersOf(c93... c93VarArr) {
        c93VarArr.getClass();
        List listAsList = Arrays.asList(c93VarArr);
        listAsList.getClass();
        return new ParametersImpl(jh2.m6513S(listAsList));
    }

    public static final Parameters plus(Parameters parameters, Parameters parameters2) {
        parameters.getClass();
        parameters2.getClass();
        if (parameters.getCaseInsensitiveName() != parameters2.getCaseInsensitiveName()) {
            C0522cg.m1952l("Cannot concatenate Parameters with case-sensitive and case-insensitive names");
            return null;
        }
        if (parameters.isEmpty()) {
            return parameters2;
        }
        if (parameters2.isEmpty()) {
            return parameters;
        }
        Parameters.Companion companion = Parameters.Companion;
        ParametersBuilder parametersBuilderParametersBuilder$default = ParametersBuilder$default(0, 1, null);
        parametersBuilderParametersBuilder$default.appendAll(parameters);
        parametersBuilderParametersBuilder$default.appendAll(parameters2);
        return parametersBuilderParametersBuilder$default.build();
    }

    public static final Parameters parametersOf(String str, String str2) {
        str.getClass();
        str2.getClass();
        return new ParametersSingleImpl(str, jd1.m6413S(str2));
    }

    public static final Parameters parametersOf(String str, List<String> list) {
        str.getClass();
        list.getClass();
        return new ParametersSingleImpl(str, list);
    }

    public static final Parameters parametersOf(Map<String, ? extends List<String>> map) {
        map.getClass();
        return new ParametersImpl(map);
    }

    public static final Parameters parametersOf() {
        return Parameters.Companion.getEmpty();
    }
}
