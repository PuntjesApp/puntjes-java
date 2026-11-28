package app.puntjes.sdk.generated.giftcards;

import app.puntjes.sdk.generated.giftcards.load.LoadRequestBuilder;
import app.puntjes.sdk.generated.giftcards.lookup.LookupRequestBuilder;
import app.puntjes.sdk.generated.giftcards.redeem.RedeemRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /gift-cards
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GiftCardsRequestBuilder extends BaseRequestBuilder {
    /**
     * The load property
     * @return a {@link LoadRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LoadRequestBuilder load() {
        return new LoadRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The lookup property
     * @return a {@link LookupRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LookupRequestBuilder lookup() {
        return new LookupRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The redeem property
     * @return a {@link RedeemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RedeemRequestBuilder redeem() {
        return new RedeemRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link GiftCardsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public GiftCardsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/gift-cards", pathParameters);
    }
    /**
     * Instantiates a new {@link GiftCardsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public GiftCardsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/gift-cards", rawUrl);
    }
}
