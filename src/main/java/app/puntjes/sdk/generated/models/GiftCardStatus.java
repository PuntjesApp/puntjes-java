package app.puntjes.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Whether a gift card can still be used: cancelled wins over used up, used up over ended, otherwise open.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GiftCardStatus implements ValuedEnum {
    Open("open"),
    Used_up("used_up"),
    Ended("ended"),
    Cancelled("cancelled");
    public final String value;
    GiftCardStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GiftCardStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "open": return Open;
            case "used_up": return Used_up;
            case "ended": return Ended;
            case "cancelled": return Cancelled;
            default: return null;
        }
    }
}
