package com.ryanheise.audioservice;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class CustomMediaAction {
    public final Map<?, ?> extras;
    public final String name;

    public CustomMediaAction(String str, Map<?, ?> map) {
        this.name = str;
        this.extras = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            CustomMediaAction customMediaAction = (CustomMediaAction) obj;
            if (this.name.equals(customMediaAction.name) && Objects.equals(this.extras, customMediaAction.extras)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.extras);
    }
}
