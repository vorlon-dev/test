package io.ktor.client.plugins.contentnegotiation;

import io.ktor.http.ContentType;
import io.ktor.http.ContentTypeMatcher;
import io.ktor.serialization.Configuration;
import io.ktor.serialization.ContentConverter;
import io.ktor.utils.p007io.KtorDsl;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p000.d42;
import p000.i15;
import p000.n91;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@KtorDsl
public final class ContentNegotiationConfig implements Configuration {
    private Double defaultAcceptHeaderQValue;
    private final Set<d42> ignoredTypes = new LinkedHashSet(i15.m4784p(DefaultIgnoredTypesJvmKt.getDefaultIgnoredTypes(), ContentNegotiationKt.getDefaultCommonIgnoredTypes()));
    private final List<ConverterRegistration> registrations = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class ConverterRegistration {
        private final ContentTypeMatcher contentTypeMatcher;
        private final ContentType contentTypeToSend;
        private final ContentConverter converter;

        public ConverterRegistration(ContentConverter contentConverter, ContentType contentType, ContentTypeMatcher contentTypeMatcher) {
            contentConverter.getClass();
            contentType.getClass();
            contentTypeMatcher.getClass();
            this.converter = contentConverter;
            this.contentTypeToSend = contentType;
            this.contentTypeMatcher = contentTypeMatcher;
        }

        public final ContentTypeMatcher getContentTypeMatcher() {
            return this.contentTypeMatcher;
        }

        public final ContentType getContentTypeToSend() {
            return this.contentTypeToSend;
        }

        public final ContentConverter getConverter() {
            return this.converter;
        }
    }

    private final ContentTypeMatcher defaultMatcher(final ContentType contentType) {
        return new ContentTypeMatcher() { // from class: io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig.defaultMatcher.1
            @Override // io.ktor.http.ContentTypeMatcher
            public boolean contains(ContentType contentType2) {
                contentType2.getClass();
                return contentType2.match(contentType);
            }
        };
    }

    public final void clearIgnoredTypes() {
        this.ignoredTypes.clear();
    }

    public final Double getDefaultAcceptHeaderQValue() {
        return this.defaultAcceptHeaderQValue;
    }

    public final Set<d42> getIgnoredTypes$ktor_client_content_negotiation() {
        return this.ignoredTypes;
    }

    public final List<ConverterRegistration> getRegistrations$ktor_client_content_negotiation() {
        return this.registrations;
    }

    public final void ignoreType(d42 d42Var) {
        d42Var.getClass();
        this.ignoredTypes.add(d42Var);
    }

    @Override // io.ktor.serialization.Configuration
    public <T extends ContentConverter> void register(ContentType contentType, T t, n91 n91Var) {
        contentType.getClass();
        t.getClass();
        n91Var.getClass();
        register(contentType, t, contentType.match(ContentType.Application.INSTANCE.getJson()) ? JsonContentTypeMatcher.INSTANCE : defaultMatcher(contentType), n91Var);
    }

    public final void removeIgnoredType(d42 d42Var) {
        d42Var.getClass();
        this.ignoredTypes.remove(d42Var);
    }

    public final void setDefaultAcceptHeaderQValue(Double d) {
        this.defaultAcceptHeaderQValue = d;
    }

    public final <T> void ignoreType() {
        nz1.m7895K();
        throw null;
    }

    public final <T> void removeIgnoredType() {
        nz1.m7895K();
        throw null;
    }

    public final <T extends ContentConverter> void register(ContentType contentType, T t, ContentTypeMatcher contentTypeMatcher, n91 n91Var) {
        contentType.getClass();
        t.getClass();
        contentTypeMatcher.getClass();
        n91Var.getClass();
        n91Var.invoke(t);
        this.registrations.add(new ConverterRegistration(t, contentType, contentTypeMatcher));
    }
}
