package com.chat.ai.infra;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.util.StringUtils;

@ConfigurationProperties(prefix = "chat.upstreams")
public class UpstreamProperties {

  private String ml = "http://localhost:8000";
  private String ollama = "http://localhost:11434";
  private String ai = "http://127.0.0.1:9000";
  private String aiServiceKey = "";

  public String getMl() {
    return ml;
  }

  public void setMl(String ml) {
    this.ml = ml;
  }

  public String getOllama() {
    return ollama;
  }

  public void setOllama(String ollama) {
    this.ollama = ollama;
  }

  public String getAi() {
    return ai;
  }

  public void setAi(String ai) {
    this.ai = ai;
  }

  public String getAiServiceKey() {
    return aiServiceKey;
  }

  public void setAiServiceKey(String aiServiceKey) {
    this.aiServiceKey = aiServiceKey;
  }

  /** True when AI base URL and service key are both set. */
  public boolean isAiConfigured() {
    return StringUtils.hasText(ai) && StringUtils.hasText(aiServiceKey);
  }
}
