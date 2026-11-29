package se.fk.rimfrost.framework.regel;

import java.io.Serializable;
import java.util.HashMap;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.Map;
import java.util.Objects;

@SuppressFBWarnings("EI_EXPOSE_REP")
public class RegelRequestMessagePayloadData implements Serializable
{
   private static final long serialVersionUID = 1L;

   @JsonProperty(required = true)
   @JsonSetter(nulls = Nulls.FAIL)
   private String handlaggningId;
   @JsonProperty(required = true)
   private String aktivitetId;
   @JsonProperty(required = true)
   private String handlaggningInstanceBaseUrl;
   @JsonProperty
   private String processvyUrl;
   @JsonAnySetter
   @JsonInclude(Include.NON_NULL)
   private HashMap<String, Object> additionalProperties;

   public RegelRequestMessagePayloadData()
   {
   }

   @JsonCreator
   public RegelRequestMessagePayloadData(@JsonProperty(value = "handlaggningId", required = true) String handlaggningId)
   {
      this.handlaggningId = Objects.requireNonNull(handlaggningId, "handlaggningId must not be null");
   }

   public String getHandlaggningId()
   {
      return this.handlaggningId;
   }

   public void setHandlaggningId(String handlaggningId)
   {
      this.handlaggningId = handlaggningId;
   }

   public String getAktivitetId()
   {
      return this.aktivitetId;
   }

   public void setAktivitetId(String aktivitetId)
   {
      this.aktivitetId = aktivitetId;
   }

   public String getHandlaggningInstanceBaseUrl()
   {
      return this.handlaggningInstanceBaseUrl;
   }

   public void setHandlaggningInstanceBaseUrl(String handlaggningInstanceBaseUrl)
   {
      this.handlaggningInstanceBaseUrl = handlaggningInstanceBaseUrl;
   }

   public String getProcessvyUrl()
   {
      return this.processvyUrl;
   }

   public void setProcessvyUrl(String processvyUrl)
   {
      this.processvyUrl = processvyUrl;
   }

   @JsonAnyGetter
   public HashMap<String, Object> getAdditionalProperties()
   {
      return this.additionalProperties;
   }

   public void setAdditionalProperties(HashMap<String, Object> additionalProperties)
   {
      this.additionalProperties = additionalProperties;
   }

   public boolean equals(Object o)
   {
      if (this == o)
      {
         return true;
      }
      else if (o != null && this.getClass() == o.getClass())
      {
         RegelRequestMessagePayloadData self = (RegelRequestMessagePayloadData) o;
         return Objects.equals(this.handlaggningId, self.handlaggningId) && Objects.equals(this.aktivitetId, self.aktivitetId)
               && Objects.equals(this.handlaggningInstanceBaseUrl, self.handlaggningInstanceBaseUrl)
               && Objects.equals(this.processvyUrl, self.processvyUrl)
               && Objects.equals(this.additionalProperties, self.additionalProperties);
      }
      else
      {
         return false;
      }
   }

   public int hashCode()
   {
      return Objects.hash(new Object[]
      {
            this.handlaggningId, this.aktivitetId, this.handlaggningInstanceBaseUrl, this.processvyUrl, this.additionalProperties
      });
   }

   public String toString()
   {
      return "class RegelRequestMessagePayloadData {\n    handlaggningId: " + this.toIndentedString(this.handlaggningId)
            + "\n    aktivitetId: " + this.toIndentedString(this.aktivitetId) + "\n    handlaggningInstanceBaseUrl: "
            + this.toIndentedString(this.handlaggningInstanceBaseUrl) + "\n    processvyUrl: "
            + this.toIndentedString(this.processvyUrl) + "\n    additionalProperties: "
            + this.toIndentedString(this.additionalProperties) + "\n}";
   }

   private String toIndentedString(Object o)
   {
      return o == null ? "null" : o.toString().replace("\n", "\n    ");
   }
}
