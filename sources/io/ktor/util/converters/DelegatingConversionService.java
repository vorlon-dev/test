package io.ktor.util.converters;

import io.ktor.util.reflect.TypeInfo;
import java.util.List;
import p000.d42;
import p000.ff0;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DelegatingConversionService implements ConversionService {
    private final n91 decoder;
    private final n91 encoder;
    private final d42 klass;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Configuration<T> {
        private n91 decoder;
        private n91 encoder;
        private final d42 klass;

        public Configuration(d42 d42Var) {
            d42Var.getClass();
            this.klass = d42Var;
        }

        public final void decode(n91 n91Var) {
            n91Var.getClass();
            if (this.decoder == null) {
                this.decoder = n91Var;
            } else {
                ff0.m3609d(this.klass, "Decoder has already been set for type '");
            }
        }

        public final void encode(n91 n91Var) {
            n91Var.getClass();
            if (this.encoder == null) {
                this.encoder = n91Var;
            } else {
                ff0.m3609d(this.klass, "Encoder has already been set for type '");
            }
        }

        public final n91 getDecoder$ktor_utils() {
            return this.decoder;
        }

        public final n91 getEncoder$ktor_utils() {
            return this.encoder;
        }

        public final d42 getKlass$ktor_utils() {
            return this.klass;
        }

        public final void setDecoder$ktor_utils(n91 n91Var) {
            this.decoder = n91Var;
        }

        public final void setEncoder$ktor_utils(n91 n91Var) {
            this.encoder = n91Var;
        }
    }

    public DelegatingConversionService(d42 d42Var, n91 n91Var, n91 n91Var2) {
        d42Var.getClass();
        this.klass = d42Var;
        this.decoder = n91Var;
        this.encoder = n91Var2;
    }

    @Override // io.ktor.util.converters.ConversionService
    public Object fromValues(List<String> list, TypeInfo typeInfo) {
        list.getClass();
        typeInfo.getClass();
        n91 n91Var = this.decoder;
        if (n91Var != null) {
            return n91Var.invoke(list);
        }
        ff0.m3609d(this.klass, "Decoder was not specified for type '");
        return null;
    }

    @Override // io.ktor.util.converters.ConversionService
    public List<String> toValues(Object obj) {
        n91 n91Var = this.encoder;
        if (n91Var != null) {
            return (List) n91Var.invoke(obj);
        }
        ff0.m3609d(this.klass, "Encoder was not specified for type '");
        return null;
    }
}
