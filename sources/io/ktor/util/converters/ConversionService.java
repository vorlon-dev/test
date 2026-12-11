package io.ktor.util.converters;

import io.ktor.util.reflect.TypeInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface ConversionService {
    Object fromValues(List<String> list, TypeInfo typeInfo);

    List<String> toValues(Object obj);
}
