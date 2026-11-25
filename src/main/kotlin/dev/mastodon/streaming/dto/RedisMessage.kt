package dev.mastodon.streaming.dto

import com.fasterxml.jackson.annotation.JsonIgnore
import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty
import io.quarkus.runtime.annotations.RegisterForReflection
import tools.jackson.databind.JsonNode

/**
 * An object with an `event` and `payload` property. Some events also include a
 * queued_at value, but this is being removed shortly.
 */
@RegisterForReflection
@JsonIgnoreProperties(ignoreUnknown = true)
data class RedisMessage(
    @JsonProperty("event") val event: String? = null,
    @JsonProperty("payload") val payload: JsonNode? = null,
    @JsonProperty("queued_at") val queuedAt: Long? = null,
) {
    /**
     * The payload as it is transmitted to clients, encoded once for all
     * listeners of the channel.
     */
    @get:JsonIgnore
    val encodedPayload: String by lazy { payload?.takeIf { it.isString }?.stringValue() ?: payload.toString() }
}
