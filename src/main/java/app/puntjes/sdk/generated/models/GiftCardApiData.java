package app.puntjes.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GiftCardApiData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * What the gift card still holds, in cents.
     */
    private Integer amountLeftCents;
    /**
     * The last 4 characters of the code, for the receipt.
     */
    private String codeLast4;
    /**
     * The last day the gift card works (YYYY-MM-DD, Brussels time).
     */
    private String endsOn;
    /**
     * Whether a gift card can still be used: cancelled wins over used up, used up over ended, otherwise open.
     */
    private GiftCardStatus status;
    /**
     * Whether the shop knows at the sale what the gift card buys, which decides the VAT moment.
     */
    private GiftCardVatKind vatKind;
    /**
     * Instantiates a new {@link GiftCardApiData} and sets the default values.
     */
    public GiftCardApiData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GiftCardApiData}
     */
    @jakarta.annotation.Nonnull
    public static GiftCardApiData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GiftCardApiData();
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        return this.additionalData;
    }
    /**
     * Gets the amount_left_cents property value. What the gift card still holds, in cents.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAmountLeftCents() {
        return this.amountLeftCents;
    }
    /**
     * Gets the code_last4 property value. The last 4 characters of the code, for the receipt.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCodeLast4() {
        return this.codeLast4;
    }
    /**
     * Gets the ends_on property value. The last day the gift card works (YYYY-MM-DD, Brussels time).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEndsOn() {
        return this.endsOn;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("amount_left_cents", (n) -> { this.setAmountLeftCents(n.getIntegerValue()); });
        deserializerMap.put("code_last4", (n) -> { this.setCodeLast4(n.getStringValue()); });
        deserializerMap.put("ends_on", (n) -> { this.setEndsOn(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(GiftCardStatus::forValue)); });
        deserializerMap.put("vat_kind", (n) -> { this.setVatKind(n.getEnumValue(GiftCardVatKind::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the status property value. Whether a gift card can still be used: cancelled wins over used up, used up over ended, otherwise open.
     * @return a {@link GiftCardStatus}
     */
    @jakarta.annotation.Nullable
    public GiftCardStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the vat_kind property value. Whether the shop knows at the sale what the gift card buys, which decides the VAT moment.
     * @return a {@link GiftCardVatKind}
     */
    @jakarta.annotation.Nullable
    public GiftCardVatKind getVatKind() {
        return this.vatKind;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("amount_left_cents", this.getAmountLeftCents());
        writer.writeStringValue("code_last4", this.getCodeLast4());
        writer.writeStringValue("ends_on", this.getEndsOn());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeEnumValue("vat_kind", this.getVatKind());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the amount_left_cents property value. What the gift card still holds, in cents.
     * @param value Value to set for the amount_left_cents property.
     */
    public void setAmountLeftCents(@jakarta.annotation.Nullable final Integer value) {
        this.amountLeftCents = value;
    }
    /**
     * Sets the code_last4 property value. The last 4 characters of the code, for the receipt.
     * @param value Value to set for the code_last4 property.
     */
    public void setCodeLast4(@jakarta.annotation.Nullable final String value) {
        this.codeLast4 = value;
    }
    /**
     * Sets the ends_on property value. The last day the gift card works (YYYY-MM-DD, Brussels time).
     * @param value Value to set for the ends_on property.
     */
    public void setEndsOn(@jakarta.annotation.Nullable final String value) {
        this.endsOn = value;
    }
    /**
     * Sets the status property value. Whether a gift card can still be used: cancelled wins over used up, used up over ended, otherwise open.
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final GiftCardStatus value) {
        this.status = value;
    }
    /**
     * Sets the vat_kind property value. Whether the shop knows at the sale what the gift card buys, which decides the VAT moment.
     * @param value Value to set for the vat_kind property.
     */
    public void setVatKind(@jakarta.annotation.Nullable final GiftCardVatKind value) {
        this.vatKind = value;
    }
}
