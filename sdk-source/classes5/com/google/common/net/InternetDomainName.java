package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Ascii;
import com.google.common.base.CharMatcher;
import com.google.common.base.Joiner;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.Immutable;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.thirdparty.publicsuffix.PublicSuffixPatterns;
import com.google.thirdparty.publicsuffix.PublicSuffixType;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@Immutable
@GwtCompatible(emulated = true)
@ElementTypesAreNonnullByDefault
public final class InternetDomainName {
    public static final CharMatcher e = CharMatcher.anyOf(".。．｡");
    public static final Splitter f = Splitter.on('.');
    public static final Joiner g = Joiner.on('.');
    public static final CharMatcher h;
    public static final CharMatcher i;
    public static final CharMatcher j;
    public static final CharMatcher k;
    public final String a;
    public final ImmutableList<String> b;

    @LazyInit
    public int c = -2;

    @LazyInit
    public int d = -2;

    static {
        CharMatcher charMatcherAnyOf = CharMatcher.anyOf("-_");
        h = charMatcherAnyOf;
        CharMatcher charMatcherInRange = CharMatcher.inRange('0', '9');
        i = charMatcherInRange;
        CharMatcher charMatcherOr = CharMatcher.inRange('a', 'z').or(CharMatcher.inRange('A', 'Z'));
        j = charMatcherOr;
        k = charMatcherInRange.or(charMatcherOr).or(charMatcherAnyOf);
    }

    public InternetDomainName(String str) {
        String lowerCase = Ascii.toLowerCase(e.replaceFrom((CharSequence) str, '.'));
        lowerCase = lowerCase.endsWith(".") ? lowerCase.substring(0, lowerCase.length() - 1) : lowerCase;
        Preconditions.checkArgument(lowerCase.length() <= 253, "Domain name too long: '%s':", lowerCase);
        this.a = lowerCase;
        ImmutableList<String> immutableListCopyOf = ImmutableList.copyOf(f.split(lowerCase));
        this.b = immutableListCopyOf;
        Preconditions.checkArgument(immutableListCopyOf.size() <= 127, "Domain has too many parts: '%s'", lowerCase);
        Preconditions.checkArgument(g(immutableListCopyOf), "Not a valid domain name: '%s'", lowerCase);
    }

    public static boolean c(Optional<PublicSuffixType> optional, Optional<PublicSuffixType> optional2) {
        return optional.isPresent() ? optional.equals(optional2) : optional2.isPresent();
    }

    public static boolean f(String str, boolean z) {
        if (str.length() >= 1 && str.length() <= 63) {
            if (!k.matchesAllOf(CharMatcher.ascii().retainFrom(str))) {
                return false;
            }
            CharMatcher charMatcher = h;
            if (!charMatcher.matches(str.charAt(0)) && !charMatcher.matches(str.charAt(str.length() - 1))) {
                return (z && i.matches(str.charAt(0))) ? false : true;
            }
        }
        return false;
    }

    @CanIgnoreReturnValue
    public static InternetDomainName from(String str) {
        return new InternetDomainName((String) Preconditions.checkNotNull(str));
    }

    public static boolean g(List<String> list) {
        int size = list.size() - 1;
        if (!f(list.get(size), true)) {
            return false;
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (!f(list.get(i2), false)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValid(String str) {
        try {
            from(str);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public final InternetDomainName a(int i2) {
        Joiner joiner = g;
        ImmutableList<String> immutableList = this.b;
        return from(joiner.join(immutableList.subList(i2, immutableList.size())));
    }

    public final int b(Optional<PublicSuffixType> optional) {
        int size = this.b.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strJoin = g.join(this.b.subList(i2, size));
            if (i2 > 0 && c(optional, Optional.fromNullable(PublicSuffixPatterns.UNDER.get(strJoin)))) {
                return i2 - 1;
            }
            if (c(optional, Optional.fromNullable(PublicSuffixPatterns.EXACT.get(strJoin)))) {
                return i2;
            }
            if (PublicSuffixPatterns.EXCLUDED.containsKey(strJoin)) {
                return i2 + 1;
            }
        }
        return -1;
    }

    public InternetDomainName child(String str) {
        return from(((String) Preconditions.checkNotNull(str)) + "." + this.a);
    }

    public final int d() {
        int i2 = this.c;
        if (i2 != -2) {
            return i2;
        }
        int iB = b(Optional.absent());
        this.c = iB;
        return iB;
    }

    public final int e() {
        int i2 = this.d;
        if (i2 != -2) {
            return i2;
        }
        int iB = b(Optional.of(PublicSuffixType.REGISTRY));
        this.d = iB;
        return iB;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InternetDomainName) {
            return this.a.equals(((InternetDomainName) obj).a);
        }
        return false;
    }

    public boolean hasParent() {
        return this.b.size() > 1;
    }

    public boolean hasPublicSuffix() {
        return d() != -1;
    }

    public boolean hasRegistrySuffix() {
        return e() != -1;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean isPublicSuffix() {
        return d() == 0;
    }

    public boolean isRegistrySuffix() {
        return e() == 0;
    }

    public boolean isTopDomainUnderRegistrySuffix() {
        return e() == 1;
    }

    public boolean isTopPrivateDomain() {
        return d() == 1;
    }

    public boolean isUnderPublicSuffix() {
        return d() > 0;
    }

    public boolean isUnderRegistrySuffix() {
        return e() > 0;
    }

    public InternetDomainName parent() {
        Preconditions.checkState(hasParent(), "Domain '%s' has no parent", this.a);
        return a(1);
    }

    public ImmutableList<String> parts() {
        return this.b;
    }

    @CheckForNull
    public InternetDomainName publicSuffix() {
        if (hasPublicSuffix()) {
            return a(d());
        }
        return null;
    }

    @CheckForNull
    public InternetDomainName registrySuffix() {
        if (hasRegistrySuffix()) {
            return a(e());
        }
        return null;
    }

    public String toString() {
        return this.a;
    }

    public InternetDomainName topDomainUnderRegistrySuffix() {
        if (isTopDomainUnderRegistrySuffix()) {
            return this;
        }
        Preconditions.checkState(isUnderRegistrySuffix(), "Not under a registry suffix: %s", this.a);
        return a(e() - 1);
    }

    public InternetDomainName topPrivateDomain() {
        if (isTopPrivateDomain()) {
            return this;
        }
        Preconditions.checkState(isUnderPublicSuffix(), "Not under a public suffix: %s", this.a);
        return a(d() - 1);
    }
}
