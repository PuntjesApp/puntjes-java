package app.puntjes.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Whether the shop knows at the sale what the gift card buys, which decides the VAT moment.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GiftCardVatKind implements ValuedEnum {
    Single_purpose("single_purpose"),
    Multi_purpose("multi_purpose");
    public final String value;
    GiftCardVatKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GiftCardVatKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "single_purpose": return Single_purpose;
            case "multi_purpose": return Multi_purpose;
            default: return null;
        }
    }
}
