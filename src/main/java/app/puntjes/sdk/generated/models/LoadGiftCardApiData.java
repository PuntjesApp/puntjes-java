package app.puntjes.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LoadGiftCardApiData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount_cents property
     */
    private Integer amountCents;
    /**
     * The branch property
     */
    private String branch;
    /**
     * The code property
     */
    private String code;
    /**
     * The ends_on property
     */
    private String endsOn;
    /**
     * The idempotency_key property
     */
    private String idempotencyKey;
    /**
     * Instantiates a new {@link LoadGiftCardApiData} and sets the default values.
     */
    public LoadGiftCardApiData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LoadGiftCardApiData}
     */
    @jakarta.annotation.Nonnull
    public static LoadGiftCardApiData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LoadGiftCardApiData();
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
     * Gets the amount_cents property value. The amount_cents property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAmountCents() {
        return this.amountCents;
    }
    /**
     * Gets the branch property value. The branch property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBranch() {
        return this.branch;
    }
    /**
     * Gets the code property value. The code property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCode() {
        return this.code;
    }
    /**
     * Gets the ends_on property value. The ends_on property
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
        deserializerMap.put("amount_cents", (n) -> { this.setAmountCents(n.getIntegerValue()); });
        deserializerMap.put("branch", (n) -> { this.setBranch(n.getStringValue()); });
        deserializerMap.put("code", (n) -> { this.setCode(n.getStringValue()); });
        deserializerMap.put("ends_on", (n) -> { this.setEndsOn(n.getStringValue()); });
        deserializerMap.put("idempotency_key", (n) -> { this.setIdempotencyKey(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the idempotency_key property value. The idempotency_key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIdempotencyKey() {
        return this.idempotencyKey;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("amount_cents", this.getAmountCents());
        writer.writeStringValue("branch", this.getBranch());
        writer.writeStringValue("code", this.getCode());
        writer.writeStringValue("ends_on", this.getEndsOn());
        writer.writeStringValue("idempotency_key", this.getIdempotencyKey());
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
     * Sets the amount_cents property value. The amount_cents property
     * @param value Value to set for the amount_cents property.
     */
    public void setAmountCents(@jakarta.annotation.Nullable final Integer value) {
        this.amountCents = value;
    }
    /**
     * Sets the branch property value. The branch property
     * @param value Value to set for the branch property.
     */
    public void setBranch(@jakarta.annotation.Nullable final String value) {
        this.branch = value;
    }
    /**
     * Sets the code property value. The code property
     * @param value Value to set for the code property.
     */
    public void setCode(@jakarta.annotation.Nullable final String value) {
        this.code = value;
    }
    /**
     * Sets the ends_on property value. The ends_on property
     * @param value Value to set for the ends_on property.
     */
    public void setEndsOn(@jakarta.annotation.Nullable final String value) {
        this.endsOn = value;
    }
    /**
     * Sets the idempotency_key property value. The idempotency_key property
     * @param value Value to set for the idempotency_key property.
     */
    public void setIdempotencyKey(@jakarta.annotation.Nullable final String value) {
        this.idempotencyKey = value;
    }
}
