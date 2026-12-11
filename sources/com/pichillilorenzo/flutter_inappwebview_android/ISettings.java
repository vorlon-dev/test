package com.pichillilorenzo.flutter_inappwebview_android;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface ISettings<T> {
    Map<String, Object> getRealSettings(T t);

    ISettings<T> parse(Map<String, Object> map);

    Map<String, Object> toMap();
}
