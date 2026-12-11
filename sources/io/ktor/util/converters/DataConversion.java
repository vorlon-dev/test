package io.ktor.util.converters;

import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.KtorDsl;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000.d42;
import p000.e42;
import p000.fm3;
import p000.im4;
import p000.jh2;
import p000.mr0;
import p000.n91;
import p000.nz1;
import p000.s42;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DataConversion implements ConversionService {
    private final Map<d42, ConversionService> converters;

    public DataConversion(Configuration configuration) {
        configuration.getClass();
        this.converters = jh2.m6514T(configuration.getConverters$ktor_utils());
    }

    @Override // io.ktor.util.converters.ConversionService
    public Object fromValues(List<String> list, TypeInfo typeInfo) {
        list.getClass();
        typeInfo.getClass();
        if (list.isEmpty()) {
            return null;
        }
        ConversionService conversionService = this.converters.get(typeInfo.getType());
        if (conversionService == null) {
            conversionService = DefaultConversionService.INSTANCE;
        }
        return conversionService.fromValues(list, typeInfo);
    }

    @Override // io.ktor.util.converters.ConversionService
    public List<String> toValues(Object obj) {
        if (obj == null) {
            return mr0.f10746a;
        }
        ConversionService conversionService = this.converters.get(fm3.m3701a(obj.getClass()));
        if (conversionService == null) {
            conversionService = DefaultConversionService.INSTANCE;
        }
        return conversionService.toValues(obj);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @KtorDsl
    public static final class Configuration {
        private final Map<d42, ConversionService> converters = new LinkedHashMap();

        public final <T> void convert(s42 s42Var, n91 n91Var) {
            s42Var.getClass();
            n91Var.getClass();
            e42 e42VarMo7534b = s42Var.mo7534b();
            e42VarMo7534b.getClass();
            d42 d42Var = (d42) e42VarMo7534b;
            DelegatingConversionService.Configuration configuration = new DelegatingConversionService.Configuration(d42Var);
            n91Var.invoke(configuration);
            n91 decoder$ktor_utils = configuration.getDecoder$ktor_utils();
            n91 encoder$ktor_utils = configuration.getEncoder$ktor_utils();
            im4.m4988g(1, encoder$ktor_utils);
            convert(d42Var, new DelegatingConversionService(d42Var, decoder$ktor_utils, encoder$ktor_utils));
        }

        public final Map<d42, ConversionService> getConverters$ktor_utils() {
            return this.converters;
        }

        public final void convert(d42 d42Var, ConversionService conversionService) {
            d42Var.getClass();
            conversionService.getClass();
            this.converters.put(d42Var, conversionService);
        }

        public final <T> void convert(n91 n91Var) {
            n91Var.getClass();
            nz1.m7895K();
            throw null;
        }
    }
}
